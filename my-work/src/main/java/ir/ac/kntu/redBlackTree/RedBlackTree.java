package ir.ac.kntu.redBlackTree;

import javax.swing.*;
import java.awt.*;

public class RedBlackTree {
    Node root;
    Node nil;

    public RedBlackTree() {
        nil = new Node(0, null, null);
        nil.color = Color.BLACK;
        root = nil;
    }

    public static void main(String[] args) {
        RedBlackTree tree = new RedBlackTree();
        tree.insert(55);
        tree.insert(69);
        tree.insert(43);
        tree.insert(70);
        Node node = tree.search(tree.root, 55);
        System.out.println(node);


        JFrame frame = new JFrame("Red-Black Tree Visualization");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1000, 800); // Increased frame size for larger trees
        frame.add(new RedBlackTreeVisualizer(tree));
        frame.setVisible(true);

    }

    static class RedBlackTreeVisualizer extends JPanel {
        private final RedBlackTree tree;
        private static final int NODE_DIAMETER = 40;
        private static final int LEVEL_SPACING = 60;
        private static final int HORIZONTAL_SPACING = 20;

        public RedBlackTreeVisualizer(RedBlackTree tree) {
            this.tree = tree;
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            setBackground(java.awt.Color.WHITE);

            if (tree.root != tree.nil) {
                drawTree(g, tree.root, getWidth() / 2, LEVEL_SPACING, getWidth() / 4);
            }
        }

        private void drawTree(Graphics g, Node node, int x, int y, int xOffset) {
            if (node == tree.nil) {
                return;
            }

            g.setColor(node.color == Color.RED ? java.awt.Color.RED : java.awt.Color.BLACK);
            g.fillOval(x - NODE_DIAMETER / 2, y - NODE_DIAMETER / 2, NODE_DIAMETER, NODE_DIAMETER);
            g.setColor(java.awt.Color.WHITE);
            g.drawString(String.valueOf(node.key), x - NODE_DIAMETER / 4, y + NODE_DIAMETER / 8);

            if (node.left != tree.nil) {
                g.setColor(java.awt.Color.BLACK);
                g.drawLine(x, y, x - xOffset, y + LEVEL_SPACING);
                drawTree(g, node.left, x - xOffset, y + LEVEL_SPACING, xOffset / 2);
            }

            if (node.right != tree.nil) {
                g.setColor(java.awt.Color.BLACK);
                g.drawLine(x, y, x + xOffset, y + LEVEL_SPACING);
                drawTree(g, node.right, x + xOffset, y + LEVEL_SPACING, xOffset / 2);
            }
        }
    }

    public void inOrderDfs() {
        inOrderDfsRec(root);
    }

    private void inOrderDfsRec(Node root) {
        if (root == nil) {
            return;
        }
        inOrderDfsRec(root.left);
        System.out.print(root.key + " ");
        inOrderDfsRec(root.right);
    }

    public void preOrderDfs() {
        preOrderDfsRec(root);
    }

    private void preOrderDfsRec(Node root) {
        if (root == nil) {
            return;
        }
        System.out.print(root.key + " ");
        preOrderDfsRec(root.left);
        preOrderDfsRec(root.right);
    }

    public void postOrderDfs() {
        postOrderDfsRec(root);
    }

    private void postOrderDfsRec(Node root) {
        if (root == nil) {
            return;
        }
        postOrderDfsRec(root.left);
        postOrderDfsRec(root.right);
        System.out.print(root.key + " ");
    }

    private Node search(Node root, int key) {
        if (root == nil || root.key == key) {
            return root;
        }
        if (key < root.key) {
            return search(root.left, key);
        }
        return search(root.right, key);
    }

    private Node rightRotate(Node y) {
        Node x = y.left;
        Node T = x.right;

        x.right = y;
        y.left = T;

        if (T != nil) {
            T.parent = y;
        }
        x.parent = y.parent;

        if (y.parent == null) {
            root = x;
        } else if (y == y.parent.left) {
            y.parent.left = x;
        } else {
            y.parent.right = x;
        }

        y.parent = x;
        return x;
    }

    private Node leftRotate(Node y) {
        Node x = y.right;
        Node T = x.left;

        x.left = y;
        y.right = T;

        if (T != nil) {
            T.parent = y;
        }
        x.parent = y.parent;

        if (y.parent == null) {
            root = x;
        } else if (y == y.parent.left) {
            y.parent.left = x;
        } else {
            y.parent.right = x;
        }

        y.parent = x;
        return x;
    }

    public void insert(int key) {
        Node newNode = search(root, key);
        if(newNode == nil) {
            newNode = new Node(key, null, nil);
            if (root == nil) {
                root = newNode;
                root.color = Color.BLACK;
                return;
            }
            Node newRoot = insertRec(root, newNode, null);
            fixInsert(newNode);
        }
    }

    private Node insertRec(Node root, Node newNode, Node parent) {
        if (root == nil) {
            root = newNode;
            newNode.parent = parent;
            return root;
        }

        if (newNode.key < root.key)
            root.left = insertRec(root.left, newNode, root);
        else if (newNode.key > root.key)
            root.right = insertRec(root.right, newNode, root);
        else
            return root;

        return root;
    }

    private void fixInsert(Node node) {
        while (node.parent.color == Color.RED) {
            Node grandParent = node.parent.parent;

            if (node.parent == grandParent.left) {
                Node uncle = grandParent.right;

                if (uncle.color == Color.RED) {
                    uncle.color = Color.BLACK;
                    node.parent.color = Color.BLACK;
                    grandParent.color = Color.RED;
                    node = grandParent;
                } else {
                    if (node == node.parent.right) {
                        node = node.parent;
                        leftRotate(node);
                    }
                    node.parent.color = Color.BLACK;
                    grandParent.color = Color.RED;
                    rightRotate(grandParent);
                }
            } else {
                Node uncle = grandParent.left;

                if (uncle.color == Color.RED) {
                    uncle.color = Color.BLACK;
                    node.parent.color = Color.BLACK;
                    grandParent.color = Color.RED;
                    node = grandParent;
                } else {
                    if (node == node.parent.left) {
                        node = node.parent;
                        rightRotate(node);
                    }
                    node.parent.color = Color.BLACK;
                    grandParent.color = Color.RED;
                    leftRotate(grandParent);
                }
            }

            if (node == root) {
                break;
            }
        }
        root.color = Color.BLACK;
    }

    private void transplant(Node oldNode, Node newNode) {
        if (oldNode.parent == null) {
            root = newNode;
        } else if (oldNode == oldNode.parent.left) {
            oldNode.parent.left = newNode;
        } else {
            oldNode.parent.right = newNode;
        }
        newNode.parent = oldNode.parent;
    }

    public void delete(int key) {
        Node node = search(root, key);
        if (node == nil) {
            System.out.println("Key not found in the tree");
            return;
        }
        deleteNode(node);
    }

    private void deleteNode(Node node) {
        Node oldNode = node;
        Node nodeToFix;
        Color delColor = oldNode.color;

        if (oldNode.left == nil) {
            nodeToFix = oldNode.right;
            transplant(oldNode, nodeToFix);
        } else if (oldNode.right == nil) {
            nodeToFix = oldNode.left;
            transplant(oldNode, nodeToFix);
        } else {
            Node successor = minValue(oldNode.right);
            delColor = successor.color;
            nodeToFix = successor.right;

            if (successor.parent != oldNode) {
                transplant(successor, successor.right);
                successor.right = oldNode.right;
                successor.right.parent = successor;
            }

            transplant(oldNode, successor);
            successor.left = oldNode.left;
            successor.left.parent = successor;
            successor.color = oldNode.color;
        }


        if (nodeToFix != nil) {
            nodeToFix.parent = oldNode.parent;
        }

        if (delColor == Color.BLACK) {
            fixDelete(nodeToFix);
        }
    }

    private void fixDelete(Node doubleBlack) {
        while (doubleBlack != root && doubleBlack.color == Color.BLACK) {
            if (doubleBlack.parent == null) {
                break;
            }

            if (doubleBlack == doubleBlack.parent.left) {
                Node sibling = doubleBlack.parent.right;

                if (sibling.color == Color.RED) {
                    sibling.color = Color.BLACK;
                    doubleBlack.parent.color = Color.RED;
                    leftRotate(doubleBlack.parent);
                    sibling = doubleBlack.parent.right;
                }

                if (sibling.left.color == Color.BLACK && sibling.right.color == Color.BLACK) {
                    sibling.color = Color.RED;
                    doubleBlack = doubleBlack.parent;
                } else {
                    if (sibling.right.color == Color.BLACK) {
                        sibling.left.color = Color.BLACK;
                        sibling.color = Color.RED;
                        rightRotate(sibling);
                        sibling = doubleBlack.parent.right;
                    }

                    sibling.color = doubleBlack.parent.color;
                    doubleBlack.parent.color = Color.BLACK;
                    sibling.right.color = Color.BLACK;
                    leftRotate(doubleBlack.parent);
                    doubleBlack = root;
                }
            } else {
                Node sibling = doubleBlack.parent.left;

                if (sibling.color == Color.RED) {
                    sibling.color = Color.BLACK;
                    doubleBlack.parent.color = Color.RED;
                    rightRotate(doubleBlack.parent);
                    sibling = doubleBlack.parent.left;
                }

                if (sibling.right.color == Color.BLACK && sibling.left.color == Color.BLACK) {
                    sibling.color = Color.RED;
                    doubleBlack = doubleBlack.parent;
                } else {
                    if (sibling.left.color == Color.BLACK) {
                        sibling.right.color = Color.BLACK;
                        sibling.color = Color.RED;
                        leftRotate(sibling);
                        sibling = doubleBlack.parent.left;
                    }

                    sibling.color = doubleBlack.parent.color;
                    doubleBlack.parent.color = Color.BLACK;
                    sibling.left.color = Color.BLACK;
                    rightRotate(doubleBlack.parent);
                    doubleBlack = root;
                }
            }
        }
        doubleBlack.color = Color.BLACK;
    }

    public Node minValue(Node root) {
        while (root.left != nil) {
            root = root.left;
        }
        return root;
    }
}

class Node {
    int key;
    Node left, right, parent;
    Color color;


    public Node(int item, Node parent, Node nil) {
        key = item;
        left = right = nil;
        this.parent = parent;
        color = Color.RED;
    }

}

enum Color {
    RED, BLACK
}

