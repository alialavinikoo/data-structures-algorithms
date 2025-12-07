
import java.util.Arrays;
import java.util.Comparator;


public class ClosestPair {

    public static double bruteForceClosest(Point[] points, int start, int end) {
        double min = Double.MAX_VALUE;
        for (int i = start; i < end; ++i) {
            for (int j = i + 1; j < end; ++j) {
                double dist = Point.distance(points[i], points[j]);
                if (dist < min) {
                    min = dist;
                }
            }
        }
        return min;
    }

    public static double closest(Point[] points, int n) {
        Point[] xSorted = Arrays.copyOf(points, n);

        Arrays.sort(xSorted, Comparator.comparingInt(p -> p.x));

        return closestRec(xSorted, 0, n);
    }

    public static double closestRec(Point[] xSorted, int start, int end) {

        if (end - start <= 3) {
            return bruteForceClosest(xSorted, start, end);
        }

        int mid = (end - start) / 2;

        double dLeft = closestRec(xSorted, start, mid);
        double dRight = closestRec(xSorted, mid, end);

        double d = Math.min(dLeft, dRight);

        Point[] strip = new Point[end];
        int j = 0;
        for (int i = 0; i < end; i++) {
            if (Math.abs(xSorted[i].x - xSorted[mid].x) < d) {
                strip[j] = xSorted[i];
                j++;
            }
        }
        return Math.min(d, stripClosest(strip, j, d));
    }

    private static double stripClosest(Point[] strip, int size, double d) {
        double min = d;

        Arrays.sort(strip,0, size, Comparator.comparingInt(p -> p.y));

        for (int i = 0; i < size; ++i) {
            for (int j = i + 1; j < size && (strip[j].y - strip[i].y) < min; ++j) {
                if (Point.distance(strip[i], strip[j]) < min) {
                    min = Point.distance(strip[i], strip[j]);
                }
            }
        }

        return min;
    }

    public static void main(String[] args) {
        // Create an array of Point objects
        Point[] points = {
                new Point(2, 3),
                new Point(12, 30),
                new Point(40, 50),
                new Point(5, 1),
                new Point(12, 10),
                new Point(3, 10)
        };

        // Calculate the closest distance between any two points
        double minDistance = closest(points, points.length);

        // Print the result
        System.out.println("smallest distance: " + minDistance);
    }

    public static class Point {
        public int x;
        public int y;

        public Point(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public static double distance(Point p1, Point p2) {
            return Math.sqrt(Math.pow(p1.x - p2.x, 2) + Math.pow(p1.y - p2.y, 2));
        }
    }
}
