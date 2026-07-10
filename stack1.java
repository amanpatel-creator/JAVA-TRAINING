import java.util.*;

public class stack1 {
    static class Node{
        int data;
        Node next;
        Node(int val){
            this.data=val;
            this.next=null;
        }
    } 
    static Node top=null;

    static void push(int val){
        Node newNode= new Node(val);
        if(top==null){
            top=newNode;
            return;
        }
        newNode.next=top;
        top=newNode;
    }

    static int pop(){
        if(top==null){
            return -1;
        }
        int val=top.data;
        top=top.next;
        return val;
    }

    static int peek(){
        if(top==null){
            return -1;
        }
        return top.data;
    }

    static void display(){
        if(top==null){
            return;
        }
        Node temp=top;
        while(temp!=null){
            System.out.println(temp.data);
            temp=temp.next;
        }
    }

    static boolean isEmpty(){
        if(top==null){
            return true;
        }
        return false;
    }

    static void reverse(){
        if(top==null){
            return ;
        }
        Node top2=null;
        Node temp=top;
        while(temp!=null){
            int val=pop();
            Node newNode=new Node(val);
            newNode.next=top2;
            top2=newNode;
            temp=temp.next;
        }
        top=top2;
    }

    static boolean contains(int key){
        if(top==null){
            return false;
        }
        Node temp= top;
        while (temp!=null) {
            if (temp.data==key) {
                return true;
            }
            temp=temp.next;
        }
        return false;
    }

    static Node merge(Node s1,Node s2){
        if(s1==null) {
            return s2;
        }
        
        if(s2==null){
            return s1;
        }

      //  Stack<Integer> st =new Stack<>();
        Deque<Integer> st=new LinkedList<>();
        while(s2!=null){
            st.push(s2.data);
            s2=s2.next;
        }
        while(!st.isEmpty()){
            int val=st.pop();
            Node newNode =new Node(val);
            newNode.next=s1;
            s1=newNode;
        }
        return s1;
    }

    static void middle(Node top){
        if (top==null) {
            return ;
        }
        Node slow=top;
        Node fast=top;
        while (fast.next!=null && fast.next.next!=null) {
            slow=slow.next;
            fast=fast.next.next;
        }
        if(fast.next!=null){
            double average=(slow.data+slow.next.data)/2.0;
            System.out.println(average);
            return;
        }
        System.out.println(slow.data);
    }




       

    public static void main(String[] args) {
        push(10);
        push(20);
        push(30);
        push(40);
        push(50);
        push(60);

        // display();

        // System.out.println();
        // System.out.println(pop());

        // System.out.println();
        // display();

        // reverse();
        // System.out.println();
        // display();

        System.out.println();
        middle(top);
    }
}
// contains
// merge two stacks
// add two stacks
// find the next greatest element in a array of size input{2,1,5,9,7,10}
//5 5 9 10 10 -1