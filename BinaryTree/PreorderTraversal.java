
package BinaryTree;

import java.util.*;

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}

public class PreorderTraversal {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter root:");
        TreeNode root = new TreeNode(sc.nextInt());

        System.out.println("Enter left child:");
        root.left = new TreeNode(sc.nextInt());

        System.out.println("Enter right child:");
        root.right = new TreeNode(sc.nextInt());

        System.out.println("Enter left child of left node:");
        root.left.left = new TreeNode(sc.nextInt());

        System.out.println("Enter right child of left node:");
        root.left.right = new TreeNode(sc.nextInt());

        List<Integer> list = new ArrayList<>();

        preorder(root, list);

        System.out.println("Preorder Traversal: " + list);

        sc.close();
    }

    public static void preorder(TreeNode root, List<Integer> list) {

        if (root == null) {
            return;
        }

        // 1. Root
        list.add(root.val);

        // 2. Left
        preorder(root.left, list);

        // 3. Right
        preorder(root.right, list);
    }
}
