import java.util.ArrayList;
import java.util.List;

public class AVLTree{
    private NodeAVL root;

    public AVLTree() {
        this.root = null;
    }

    // Standard BST search
    public NodeAVL search(int key) {
        return searchRec(root, key);
    }

    private NodeAVL searchRec(NodeAVL node, int key) {
        if (node == null) return null;
        if (key == node.key) return node;
        if (key < node.key) return searchRec(node.left, key);
        else return searchRec(node.right, key);
    }

    // Insert with AVL rebalancing
    public void insert(int key) {
        root = insertRec(root, key);
    }

    private NodeAVL insertRec(NodeAVL node, int key) {
        if (node == null) return new NodeAVL(key);

        if (key < node.key) node.left = insertRec(node.left, key);
        else if (key > node.key) node.right = insertRec(node.right, key);
        else return node;

        node.height = 1 + Math.max(NodeAVL.height(node.left), NodeAVL.height(node.right));

        int balance = node.balanceFactor();

        if (balance > 1 && key < node.left.key) {
            return node.rotateRight(node);
        }

        if (balance < -1 && key > node.right.key) {
            return node.rotateLeft(node);
        }

        if (balance > 1 && key > node.left.key) {
            return node.rotateLeftRight(node);
        }

        if (balance < -1 && key < node.right.key) {
            return node.rotateRightLeft(node);
        }

        return node;
    }

    // Delete with AVL rebalancing
    public void delete(int key) {
        root = deleteRec(root, key);
    }

    private NodeAVL deleteRec(NodeAVL node, int key) {
        if (node == null) return null;

        if (key < node.key) node.left = deleteRec(node.left, key);
        else if (key > node.key) node.right = deleteRec(node.right, key);
        else {
            if (node.left == null || node.right == null) {
                NodeAVL temp = (node.left != null) ? node.left : node.right;
                if (temp == null) {
                    node = null;
                } else {
                    node = temp;
                }
            } else {
                NodeAVL temp = minValueNode(node.right);
                node.key = temp.key;
                node.right = deleteRec(node.right, temp.key);
            }
        }

        if (node == null) return null;

        node.height = 1 + Math.max(NodeAVL.height(node.left), NodeAVL.height(node.right));

        int balance = node.balanceFactor();

        if (balance > 1 && node.left.balanceFactor() >= 0) {
            return node.rotateRight(node);
        }

        if (balance > 1 && node.left.balanceFactor() < 0) {
            return node.rotateLeftRight(node);
        }

        if (balance < -1 && node.right.balanceFactor() <= 0) {
            return node.rotateLeft(node);
        }

        if (balance < -1 && node.right.balanceFactor() > 0) {
            return node.rotateRightLeft(node);
        }

        return node;
    }

    private NodeAVL minValueNode(NodeAVL node) {
        NodeAVL current = node;
        while (current.left != null) current = current.left;
        return current;
    }

    // In-order traversal
    public List<Integer> inOrder() {
        List<Integer> res = new ArrayList<>();
        inOrderRec(root, res);
        return res;
    }

    private void inOrderRec(NodeAVL node, List<Integer> res) {
        if (node == null) return;
        inOrderRec(node.left, res);
        res.add(node.key);
        inOrderRec(node.right, res);
    }

    // Display structure (con ayuda del charlie para que se vea más bonito)
    public void displayTree() {
        displayTreeRec(root, "", true);
    }

    private void displayTreeRec(NodeAVL node, String prefix, boolean isLast) {
        if (node == null) {
            System.out.println(prefix + (isLast ? "└── " : "├── ") + "-null-");
            return;
        }
        System.out.println(prefix + (isLast ? "└── " : "├── ") + node.key + " (h=" + node.height + ", b=" + node.balanceFactor() + ")");
        String newPrefix = prefix + (isLast ? "    " : "│   ");
        if (node.left != null || node.right != null) {
            displayTreeRec(node.left, newPrefix, false);
            displayTreeRec(node.right, newPrefix, true);
        }
    }
}
