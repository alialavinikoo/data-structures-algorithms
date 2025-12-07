package ir.ac.kntu.binaryTree;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class BinaryTree {
    Node root;

    public BinaryTree(int item) {
        this.root = new Node(item);
    }

    public static void main(String[] args) {
        BinaryTree binaryTree = new BinaryTree(0);
        binaryTree.root.left = new Node(1);
        binaryTree.root.left.left = new Node(2);
        binaryTree.root.left.right = new Node(3);
        binaryTree.root.left.left = new Node(4);
        binaryTree.root.right = new Node(5);
        binaryTree.root.right.right = new Node(6);
    }

    public void bfs() {
        Queue<Node> queue = new LinkedList<>();
        List<Node> visited = new ArrayList<>();

        visited.add(root);
        queue.add(root);

        while (!queue.isEmpty()) {
            Node node = queue.poll();
            System.out.println(node.key);
            if (node.left != null) {
                queue.add(node.right);
            }
            if (node.right != null) {
                queue.add(node.left);
            }
        }
    }

    public void inOrderDfs() {
        inOrderDfsRec(root);
    }
    private void inOrderDfsRec(Node root) {
        if (root == null) {
            return;
        }
        inOrderDfsRec(root.left);
        System.out.println(root.key);
        inOrderDfsRec(root.right);
    }

    public void preOrderDfs() {
        preOrderDfsRec(root);
    }
    private void preOrderDfsRec(Node root) {
        if (root == null) {
            return;
        }
        System.out.println(root.key);
        preOrderDfsRec(root.left);
        preOrderDfsRec(root.right);
    }

    public void postOrderDfs() {
        postOrderDfsRec(root);
    }
    private void postOrderDfsRec(Node root) {
        if (root == null) {
            return;
        }
        postOrderDfsRec(root.left);
        postOrderDfsRec(root.right);
        System.out.println(root.key);
    }

    public void insert(int key) {
        if (root == null) {
            root = new Node(key);
        }

        Queue<Node> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            Node node = queue.poll();

            if (node.left == null) {
                node.left = new Node(key);
                return;
            }
            if (node.right == null) {
                node.right = new Node(key);
                return;
            }
            queue.add(root.left);
            queue.add(root.right);
        }
    }

    public boolean searchDfs(int key) {
        return searchDfsRec(root, key);
    }
    private boolean searchDfsRec(Node root, int key) {
        if (root == null) {
            return false;
        }

        if (root.key == key) {
            return true;
        }

        return searchDfsRec(root.right, key) || searchDfsRec(root.left, key);
    }

    public void delete(int key) {
        if (root == null) {
            return;
        }

        Queue<Node> queue = new LinkedList<>();
        queue.add(root);
        Node target = null;

        while (!queue.isEmpty()) {
            Node node = queue.poll();
            if (node.key == key) {
                target = node;
                break;
            }

            if (node.left != null) {
                queue.add(node.left);
            }
            if (node.right != null) {
                queue.add(node.right);
            }
        }

        if (target == null) {
            return;
        }

        Queue<Node> curQueue = new LinkedList<>();
        Queue<Node> parQueue = new LinkedList<>();
        Node lastNode = null;
        Node lastPar = null;
        curQueue.add(root);
        parQueue.add(null);

        while (!curQueue.isEmpty()) {
            lastPar = parQueue.poll();
            lastNode = curQueue.poll();

            if (lastNode.left != null) {
                curQueue.add(lastNode.left);
                parQueue.add(lastNode);
            }
            if (lastNode.right != null) {
                curQueue.add(lastNode.right);
                parQueue.add(lastNode);
            }
        }

        target.key = lastNode.key;

        if (lastPar != null) {
            if (lastPar.left == lastNode) {
                lastPar.left = null;
            } else {
                lastPar.right = null;
            }
        } else {
            root = null;
        }


    }



}
class Node {
    int key;
    Node left, right;

    public Node(int item) {
        key = item;
        left = right = null;
    }

}
