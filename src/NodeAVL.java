public class NodeAVL {
    public int key;
    public int height;
    public NodeAVL left;
    public NodeAVL right;

    public NodeAVL(int key) {
        this.key = key;
        this.height = 1;
        this.left = null;
        this.right = null;
    }


    public static int height(NodeAVL n) {
        return (n == null) ? 0 : n.height;
    }

    public int balanceFactor() {
        return height(this.left) - height(this.right);
    }


    // Left rotation
    public NodeAVL rotateLeft(NodeAVL x) {
        if (x == null || x.right == null) return x;
        NodeAVL y = x.right;
        NodeAVL T2 = y.left;


        y.left = x;
        x.right = T2;


        x.height = 1 + Math.max(height(x.left), height(x.right));
        y.height = 1 + Math.max(height(y.left), height(y.right));


        return y;
    }


    // Right rotation
    public NodeAVL rotateRight(NodeAVL y) {
        if (y == null || y.left == null) return y;
        NodeAVL x = y.left;
        NodeAVL T2 = x.right;


        x.right = y;
        y.left = T2;


        y.height = 1 + Math.max(height(y.left), height(y.right));
        x.height = 1 + Math.max(height(x.left), height(x.right));


        return x;
    }


    // Left-Right rotation
    public NodeAVL rotateLeftRight(NodeAVL node) {
        if (node == null) return node;
        if (node.left != null) {
            node.left = node.left.rotateLeft(node.left);
        }
        return node.rotateRight(node);
    }


    // Right-Left rotation
    public NodeAVL rotateRightLeft(NodeAVL node) {
        if (node == null) return node;
        if (node.right != null) {
            node.right = node.right.rotateRight(node.right);
        }
        return node.rotateLeft(node);
    }
}