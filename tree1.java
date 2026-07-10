import java.util.LinkedList;
import java.util.*;

public class tree1 {
    static class Node{
        int data;
        Node left;
        Node right;

        Node(int val){
            this.data=val;
            this.left=null;
            this.right=null;
        }
    }
    //preorder=nlr
    //inorder=lnr
    //postorder=lrn
    static Node buildTree(Integer[]arr){
        if (arr.length==0) {
            return null;
        }
        Queue<Node> que=new LinkedList<>();
        Node root=new Node(arr[0]);
        que.offer(root);
        int j=1;
        while(j!=arr.length&& !que.isEmpty()){
            Node curr=que.poll();
            if (arr[j]!=null) {
                curr.left=new Node(arr[j]);
                que.offer(curr.left);
            }
            if (arr[j+1]!=null) {
                curr.right=new Node(arr[j+1]);
                que.offer(curr.right);
            }
            j+=2;
        }
        return root;
    }

    static boolean issymmetric(Node root1,Node root2){
        if (root1==null && root2==null) {
            return true;
        }
        if (root1==null||root2==null) {
            return false;
        }

        if (root1.data!=root2.data) {
            return false;
        }

        return root1.data==root2.data && issymmetric(root1.left, root2.right)&&issymmetric(root1.right, root2.right);
    }
    static boolean isMirror(Node root1,Node root2){
        if (root1==null && root2==null) {
            return true;
        }
        if (root1==null||root2==null) {
            return false;
        }

        if (root1.data!=root2.data) {
            return false;
        }

        return root1.data==root2.data && isMirror(root1.left, root2.right)&&isMirror(root1.right, root2.left);
    }

    static int height(Node root){
        if (root==null) {
            return 0;
        }
        int left= height(root.left);
        int right= height(root.right);

        return Math.max(left, right)+1;
    }

    static int d=0;
    static int diameter(Node root ){
        if (root==null){
            return 0;
        }
        int leftdiameter=diameter(root.left);
        int rightdiameter=diameter(root.right);

        d=Math.max(d,leftdiameter+rightdiameter+1);
        return Math.max(leftdiameter, rightdiameter)+1;
        
    }

    static void preorder(Node root){
        if(root==null){
            return;
        }
        System.out.print(root.data+" ");
        preorder(root.left);
        preorder(root.right);
    }
    static void inorder(Node root){
        if(root==null){
            return;
        }
        inorder(root.left);
        System.out.print(root.data+" ");
        inorder(root.right);
    }
    static void postorder(Node root){
        if(root==null){
            return;
        }
        postorder(root.left);
        postorder(root.right);
        System.out.print(root.data+" ");
    }

    static void levelorder(Node root){
        if(root==null){
            return;
        }
        Queue<Node>que=new LinkedList<>();
        que.offer(root);
        while (!que.isEmpty()) {
            Node curr=que.poll();
            System.out.println(curr.data+" ");
            if(curr.left!=null){
                que.offer(curr.left);
            }
            if(curr.right!=null){
                que.offer(curr.right);
            }
        }
    }

    


    public static void main(String[] args) {
        

        // Node root=new Node(1);
        // root.left=new Node(2);
        // root.right=new Node(3);
        // root.left.left=new Node(4);
        // root.left.right=new Node(5);
        // root.right.left=new Node(6);

        Node root=buildTree(new Integer[]{1,2,null,3,4,5,null});

        diameter(root);
        System.out.println(d);

        // preorder(root);
        // System.out.println();
        // inorder(root);
        // System.out.println();
        // postorder(root);

        // levelorder(root);
        
    }
}
