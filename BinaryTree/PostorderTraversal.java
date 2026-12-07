
package BinaryTree;
import java.util.*;

class TreeNode{
  int val;
  TreeNode left;
  TreeNode right;
  TreeNode(int val){
    this.val=val;
    this.left=null;
    this.right=null;
  }
}
class PostorderTraversal{
  public static void main(String [] args){
    Scanner sc=new Scanner(System.in);

    System.out.println("Enter the  root node value");
    TreeNode root = new TreeNode(sc.nextInt());

    System.out.println("Enter the left node value");
    root.left=new TreeNode(sc.nextInt());

    System.out.println("Enter the right node value");
    root.right=new TreeNode(sc.nextInt());

    System.out.println("Postorder Traversal of the binary tree is:");

    List<Integer> list=new ArrayList<>();
    postorderTraversal(root,list);
    System.out.println("Postorder traversal is :" + list);




  }

  public static void postorderTraversal(TreeNode root,List<Integer> list){
    if(root==null){
      return;
    }
    postorderTraversal(root.left,list);
    postorderTraversal(root.right,list);
    list.add(root.val);
   
  

  }
}


