import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AVLTree tree = new AVLTree();
        boolean exit = false;

        while (!exit) {
            System.out.println("\n--- Menu AVL Tree---");
            System.out.println("1) Insert key");
            System.out.println("2) Search key");
            System.out.println("3) Delete key");
            System.out.println("4) Show in-order traversal");
            System.out.println("5) Show tree structure");
            System.out.println("6) Exit");
            System.out.print("Choose an option: ");

            int option = sc.nextInt();

            switch (option) {
                case 1:
                    System.out.print("Enter the key to insert: ");
                    int insertKey = sc.nextInt();
                    tree.insert(insertKey);
                    System.out.println("Key inserted.");
                    break;

                case 2:
                    System.out.print("Enter the key to search: ");
                    int searchKey = sc.nextInt();
                    NodeAVL result = tree.search(searchKey);
                    System.out.println(result != null ? "Key found." : "Key not found.");
                    break;

                case 3:
                    System.out.print("Enter the key to delete: ");
                    int deleteKey = sc.nextInt();
                    tree.delete(deleteKey);
                    System.out.println("Delete operation completed.");
                    break;

                case 4:
                    System.out.println("In-order traversal:");
                    tree.inOrder();
                    System.out.println();
                    break;

                case 5:
                    System.out.println("Tree structure:");
                    tree.displayTree();
                    break;

                case 6:
                    System.out.println("Exiting program");
                    exit = true;
                    break;

                default:
                    System.out.println("Invalid option.");
                    break;
            }
        }

        sc.close();
    }
}