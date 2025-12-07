
package org.example;

import java.io.*;
import java.util.*;


public class SpaceshipRescue2 {

    static class Trip {
        int base, colony;
        long arriveBase, arriveColony;
        Trip(int base, int colony, long arriveBase, long arriveColony) {
            this.base = base; this.colony = colony;
            this.arriveBase = arriveBase; this.arriveColony = arriveColony;
        }
    }

    static class Ship {
        int id;
        long freeTime;     // when ship is free
        int locationType;       // 0 = TEXAS, 1 = COLONY
        int locationIndex;      // colony index
        List<Trip> trips = new ArrayList<>();
        Ship(int id) { this.id = id; this.freeTime = 0; this.locationType = 0; this.locationIndex = -1; }
    }

    static int H, B, C;
    static int[] groups;
    static int[] cap;
    static long[] texasToBase;
    static long[][] baseToCol;     // [base][colony]
    static long[] jobLimit;

    static List<Integer> jobsBases;

    static long[] minBaseToCol;

    // dfs states
    static Ship[] ships;
    static int[] curCap;
    static long bestMakespan = Long.MAX_VALUE;
    static List<List<Trip>> bestSolution = null;

    // memoization -> stateKey -> smallest currentMaxTime seen for that state
    static HashMap<StateKey, Long> memo = new HashMap<>(1<<20);

    static long nodesVisited = 0;

    public static void main(String[] args) throws Exception {
        FastScanner scanner = new FastScanner(System.in);

        H = scanner.nextInt();
        B = scanner.nextInt();
        C = scanner.nextInt();

        groups = new int[B];
        for (int i = 0; i < B; i++) {
            groups[i] = scanner.nextInt();
        }

        cap = new int[C];
        for (int j = 0; j < C; j++) {
            cap[j] = scanner.nextInt();
        }

        texasToBase = new long[B];
        for (int i = 0; i < B; i++) {
            texasToBase[i] = scanner.nextLong();
        }

        jobLimit = new long[B];
        for (int i = 0; i < B; i++) {
            jobLimit[i] = scanner.nextLong();
        }

        baseToCol = new long[B][C];
        for (int i = 0; i < B; i++) {
            for (int j = 0; j < C; j++) {
                baseToCol[i][j] = scanner.nextLong();
            }
        }

        long totalGroups = 0, totalCap = 0;
        for (int g : groups) {
            totalGroups += g;
        }
        for (int k : cap) {
            totalCap += k;
        }
        if (totalGroups > totalCap) {
            System.out.println("Impossible: total groups (" + totalGroups + ") exceed total colony capacity (" + totalCap + ").");
            return;
        }

        jobsBases = new ArrayList<>();
        for (int b = 0; b < B; b++) {
            for (int t = 0; t < groups[b]; t++) {
                jobsBases.add(b);
            }
        }

        // min time from each base to nearest colony
        minBaseToCol = new long[B];
        for (int b = 0; b < B; b++) {
            long best = Long.MAX_VALUE;
            for (int c = 0; c < C; c++) best = Math.min(best, baseToCol[b][c]);
            minBaseToCol[b] = best;
        }

        // Initialize search state ONCE (we will mutate jobsBases by swapping)
        ships = new Ship[H];
        for (int i = 0; i < H; i++) {
            ships[i] = new Ship(i);
        }
        curCap = Arrays.copyOf(cap, C);

        long start = System.currentTimeMillis();

        // single DFS that explores all orders by swapping unique bases into place at each depth
        dfsAssign(0);

        long elapsed = System.currentTimeMillis() - start;

        if (bestSolution == null) {
            System.out.println("No solution found (unexpected).");
        } else {
            printSolution(bestMakespan, bestSolution);
            System.out.println("Visited nodes: " + nodesVisited + " | Time(ms): " + elapsed);
        }
    }

    static void dfsAssign(int jobIndex) {
        nodesVisited++;

        // All jobs done
        if (jobIndex == jobsBases.size()) {
            long makespan = 0;
            for (Ship s : ships) {
                makespan = Math.max(makespan, s.freeTime);
            }
            if (makespan < bestMakespan) {
                bestMakespan = makespan;
                bestSolution = copyCurrentSolution(ships);
                System.out.println("New best = " + bestMakespan + " at nodes=" + nodesVisited);
            }
            return;
        }

        // pruning: current max ship time
        long curMax = 0;
        for (Ship s : ships) {
            curMax = Math.max(curMax, s.freeTime);
        }

        // optimistic lower bound: sum of minimal base->col times for remaining jobs
        long optimisticSum = 0;
        for (int i = jobIndex; i < jobsBases.size(); i++) {
            optimisticSum += minBaseToCol[jobsBases.get(i)];
        }
        long lbShips = (optimisticSum + H - 1) / H;

        long lowerBound = Math.max(curMax, lbShips);
        if (lowerBound >= bestMakespan) {
            return; // safe prune
        }

        // memoization
        StateKey key = buildStateKey(jobIndex, curCap, ships);
        Long seenCurMax = memo.get(key);
        if (seenCurMax != null && curMax >= seenCurMax) {
            return; // already saw this state with better or equal current max time
        }
        // update memo
        memo.put(key, curMax);

        Set<Integer> seenBases = new HashSet<>();
        for (int i = jobIndex; i < jobsBases.size(); i++) {
            int base = jobsBases.get(i);
            if (!seenBases.add(base)) {
                continue; // skip duplicate base at this depth
            }

            // swap chosen base into current jobIndex position
            Collections.swap(jobsBases, jobIndex, i);

            // For this job try every ship and every colony with remaining capacity
            for (int shipId = 0; shipId < H; shipId++) {
                Ship ship = ships[shipId];

                for (int col = 0; col < C; col++) {
                    if (curCap[col] <= 0) {
                        continue; // check capacity
                    }

                    long timeToBase = (ship.locationType == 0) ? texasToBase[base]
                            : baseToCol[base][ship.locationIndex]; // in texas or colony
                    long arriveBase = ship.freeTime + timeToBase;
                    long arriveCol  = arriveBase + baseToCol[base][col];

                    if (jobLimit[base] != -1 && arriveBase > jobLimit[base]) {
                        continue;
                    }

                    // pruning if this arrival already reaches best, no improve in future
                    if (arriveCol >= bestMakespan) {
                        continue;
                    }

                    // saving
                    long prevFree = ship.freeTime;
                    int prevLocType = ship.locationType;
                    int prevLocIdx  = ship.locationIndex;

                    ship.trips.add(new Trip(base, col, arriveBase, arriveCol));
                    ship.freeTime = arriveCol;
                    ship.locationType = 1;
                    ship.locationIndex = col;
                    curCap[col]--;

                    dfsAssign(jobIndex + 1);

                    // backtracking
                    curCap[col]++;
                    ship.trips.remove(ship.trips.size() - 1);
                    ship.freeTime = prevFree;
                    ship.locationType = prevLocType;
                    ship.locationIndex = prevLocIdx;
                }
            }

            // swap back to restore order for other choices
            Collections.swap(jobsBases, jobIndex, i);
        }
    }

    static class StateKey {
        final int jobIndex;
        final int[] cap;
        final long[] shipTimes;
        final int[] shipLocType;
        final int[] shipLocIdx;
        final int hash;

        StateKey(int jobIndex, int[] cap, long[] shipTimes, int[] shipLocType, int[] shipLocIdx) {
            this.jobIndex = jobIndex;
            this.cap = cap;
            this.shipTimes = shipTimes;
            this.shipLocType = shipLocType;
            this.shipLocIdx = shipLocIdx;
            this.hash = computeHash();
        }

        private int computeHash() {
            int h = jobIndex * 31 + Arrays.hashCode(cap);
            h = h * 31 + Arrays.hashCode(shipTimes);
            h = h * 31 + Arrays.hashCode(shipLocType);
            h = h * 31 + Arrays.hashCode(shipLocIdx);
            return h;
        }

        @Override public int hashCode() { return hash; }

        @Override public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof StateKey sk)) {
                return false;
            }
            return jobIndex == sk.jobIndex
                    && Arrays.equals(cap, sk.cap)
                    && Arrays.equals(shipTimes, sk.shipTimes)
                    && Arrays.equals(shipLocType, sk.shipLocType)
                    && Arrays.equals(shipLocIdx, sk.shipLocIdx);
        }
    }

    static StateKey buildStateKey(int jobIndex, int[] curCap, Ship[] ships) {
        // sorting ships by (freeTime, locationType, locationIndex)
        int n = ships.length;
        long[] freeTime = new long[n];
        int[] locType = new int[n];
        int[] locIdx = new int[n];
        for (int i = 0; i < n; i++) {
            freeTime[i]  = ships[i].freeTime;
            locType[i] = ships[i].locationType;
            locIdx[i] = ships[i].locationIndex;
        }
        // sort by (freeTime, locType, locIdx)
        Integer[] idx = new Integer[n];
        for (int i = 0; i < n; i++) {
            idx[i] = i;
        }
        Arrays.sort(idx, (a,b)->{
            if (freeTime[a]!= freeTime[b]) return Long.compare(freeTime[a], freeTime[b]);
            if (locType[a]!= locType[b]) return Integer.compare(locType[a], locType[b]);
            return Integer.compare(locIdx[a], locIdx[b]);
        });
        long[] sortedFreeTime = new long[n];
        int[] sortedLocType = new int[n];
        int[] sortedLocIdx = new int[n];
        for (int i = 0; i < n; i++) {
            int k = idx[i];
            sortedFreeTime[i]  = freeTime[k];
            sortedLocType[i] = locType[k];
            sortedLocIdx[i] = locIdx[k];
        }
        return new StateKey(jobIndex, Arrays.copyOf(curCap, curCap.length), sortedFreeTime, sortedLocType, sortedLocIdx);
    }

    static List<List<Trip>> copyCurrentSolution(Ship[] sc) {
        List<List<Trip>> res = new ArrayList<>();
        for (Ship s : sc) {
            List<Trip> lst = new ArrayList<>();
            for (Trip t : s.trips) {
                lst.add(new Trip(t.base, t.colony, t.arriveBase, t.arriveColony));
            }
            res.add(lst);
        }
        return res;
    }

    static void printSolution(long finalMakespan, List<List<Trip>> solution) {
        StringBuilder sb = new StringBuilder();
        sb.append("Total completion time: ").append(finalMakespan).append("\n\n");

        for (int i = 0; i < H; i++) {
            List<Trip> trips = (i < solution.size() ? solution.get(i) : Collections.emptyList());
            sb.append("Ship ").append(i).append(":\n");

            if (trips.isEmpty()) {
                sb.append("  (unused)\n\n");
                continue;
            }

            long curTime = 0;
            int curLocType = 0, curLoc = -1; // 0 = Texas, 1 = Colony

            for (int t = 0; t < trips.size(); t++) {
                Trip tr = trips.get(t);
                long timeToBase = (curLocType == 0) ? texasToBase[tr.base] : baseToCol[tr.base][curLoc];
                long arriveBase = curTime + timeToBase;
                long arriveCol  = arriveBase + baseToCol[tr.base][tr.colony];

                sb.append(String.format("  Trip %d: %s → Base %d → Colony %d | Departure: %d | Arrival: %d\n",
                        t + 1,
                        (curLocType == 0 ? "Texas" : "Colony " + curLoc),
                        tr.base,
                        tr.colony,
                        curTime,
                        arriveCol));

                curTime = arriveCol;
                curLocType = 1;
                curLoc = tr.colony;
            }
            sb.append("\n");
        }

        System.out.println(sb.toString());
    }

    static class FastScanner {
        BufferedInputStream in;
        byte[] buffer = new byte[1<<16];
        int ptr = 0, len = 0;
        FastScanner(InputStream is) { in = new BufferedInputStream(is); }
        private int read() throws IOException {
            if (ptr >= len) {
                len = in.read(buffer); ptr = 0;
                if (len <= 0) return -1;
            }
            return buffer[ptr++];
        }
        long nextLong() throws IOException {
            int c;
            while ((c = read()) <= ' ') { if (c == -1) return Long.MIN_VALUE; }
            int sign = 1;
            if (c == '-') { sign = -1; c = read(); }
            long val = 0;
            while (c > ' ') { val = val * 10 + (c - '0'); c = read(); }
            return val * sign;
        }
        int nextInt() throws IOException { return (int) nextLong(); }
    }
}
