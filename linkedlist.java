public class linkedlist {
    static class Node{
        int data;
        Node next;

        Node(int val){
            this.data=val;
            this.next=null;
        }
    }

    static Node addAtHead(Node head,int val){      // starting head me value add krna 
        Node newNode =new Node(val);
        if(head==null){
            head=newNode;
            return head;
        }
        newNode.next=head;   // new head bana rahe he 
        head=newNode;
        return head;
    }
    static Node addAtTail(Node head,int val){     // tail bana rahe mtlb last me add kr rahe he value 
        Node newNode=new Node(val);
        if(head==null){
            head=newNode;
            return head;
        }
        Node temp=head;
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next=newNode;
        return head;
        
    }
    static Node addAtPos(Node head,int val,int pos){        // specific position me add krna kisi value ko 
        Node newNode=new Node(val);
        if(head==null || pos==1){
            addAtHead(head, val);
            return head;
        }
        Node temp=head;
        for(int i=1;i<=pos-2;i++){
            temp=temp.next;
        }
        newNode.next=temp.next;
        temp.next=newNode;
        return head;
    }

    static Node dltAtHead(Node head){        // delete krna starting me se head data ko
        if(head==null){
            return head;
        }
        head =head.next;
        return head ;
    }
    static Node dltAtTail(Node head){        // delete krna last me se data ko
        if(head==null){
            return head;
        }
        Node temp=head;
        while(temp.next.next!=null){
            temp=temp.next;
        }
        temp.next=null;
        return head;
    }
    static Node dltwithData(Node head,int key){         // specific data ko delete krna he 
        if(head==null){
            return head;
        }
        if(head.data==key){
            return dltAtHead(head);
        }
        Node temp=head;
        while(temp.next!=null && temp.next.data!= key){
            temp=temp.next;
        }
        if(temp.next!=null){
            temp.next=temp.next.next;
        }
        return head;
    }
    // static Node deltAtPos(Node head,int val ,int pos){      // specific posigtion ko delete krna 
    //     if (head==null || pos==1){
    //         return head;
    //     }
    //     Node temp=head;
    //     for(int i=1;i<=pos-2;i++){
    //         temp=temp.next;
    //     }
        
    // }

    static Node update(Node head,int key,int newval){       // update krne ke liye 
        if(head==null){
            return head;
        }
        Node temp=head;
        while(temp!=null && temp.data!=key){
            temp=temp.next;
        }
        if(temp!=null){
            temp.data=newval;
        }
        return head;
    }
    static int searchwithkey(Node head,int key){        // search krna kisi bhi data ko 
        if (head==null){
            return -1;
        }
        int pos=1;
        if (head.data==key){
            return pos;
        }
        Node temp=head;
        while(temp!=null && temp.data!=key){
            temp=temp.next;
            pos++;
        }
        if(temp!=null){
            return pos;
        }
        return -1;
    }
    static Node reverse(Node head){         // reverse krna
        if (head==null){
            return head;
        }
        Node prev=null;
        Node curr=head;
        Node fast ;
        while(curr!=null){
            fast=curr.next;
            curr.next=prev;
            prev=curr;
            curr=fast;
        }
        return prev;
    }
    static Node findMiddleNode(Node head){          // find middle node
        if(head==null){
            return head;
        }
        Node slow=head;
        Node fast=head;
        while (fast.next!=null && fast.next.next!=null) {
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow;
    }
    static boolean isPalindrome(Node head){         // palindrome check 
        if(head==null){
            return true;
        }
        Node middle=findMiddleNode(head);
        Node head2=reverse(middle.next);
        
        Node temp1=head;
        Node temp2=head2;
        while(temp1!=null && temp2!=null){
            if (temp1.data!=temp2.data){
                return false;
            }
            temp1=temp1.next;
            temp2=temp2.next;
        }
        return true;
    }
    static boolean hasCycle(Node head){        // boolean of the cycle check
        if( head==null){
            return false;
        }
        Node turtle=head;
        Node hare=head;
        while (hare!=null && hare.next!=null) {
            turtle=turtle.next;
            hare= hare.next.next;
            if (turtle==hare){
                return true;
            }
        }
        return false;

    }
    static Node startofCycle(Node head){            // start se cycle
        if(head==null){
            return null;
        
        }
        Node turtle=head;
        Node hare=head;
        while (hare!=null&& hare.next!=null) {
            turtle=turtle.next;
            hare=hare.next.next;
            if(turtle==hare){
                turtle=head;
                while (turtle!=hare) {
                    turtle=turtle.next;
                    hare=hare.next;
                }
                return turtle;
            }
        }
        return null;
    }
    static Node merge(Node head1,Node head2){    // merge krna
        if(head1==null) {
            return head2;
        }
        if(head2==null){
            return head1;
        }

        Node temp=head1;
        while (temp.next!=null) {
            temp=temp.next;
        }
        temp.next =head2;
        return head1;
    }
    static Node addtwoList(Node head1,Node head2){              //two list add
        if(head1==null) {
            return head2;
        }
        if(head2==null){
            return head1;
        }
        Node head3= null;
        Node rev1=reverse(head1);
        Node rev2=reverse(head2);
        int c=0;
        while (rev1!=null && rev2!=null) {
            int sum= rev1.data + rev2.data + c;
            head3= addAtHead(head3, sum%10);
            c=sum/10;
            rev1=rev1.next;
            rev2=rev2.next;
        }
        while (rev1!=null) {
            int sum=rev1.data+c;
            head3= addAtHead(head3, sum%10);
            c=sum/10;
            rev1=rev1.next;
        }
        while (rev2!=null) {
            int sum=rev2.data+c;
            head3= addAtHead(head3, sum%10);
            c=sum/10;
            rev2=rev2.next;
        }
        if(c!=0){
            head3=addAtHead(head3, c);
        }
        return head3;

    }
    



    static void printList(Node head){           // list print karane ke liye call
        if(head==null){
            return;
        }
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+"->");
            temp=temp.next;
        }
        System.out.println("null");
    }
    


    //middle node
    //reverse
    //merge
    //add two linked llist
    // palindrome
    //sorting 
    //cycle detection
    //startof the cycyle
    // flaton linked list
    public static void main(String[] args) {
        // Node head=addAtHead(null, 5);
        Node head=addAtHead(null, 5);
        head=addAtTail(head, 7);
        head=addAtTail(head, 8);
        head=addAtTail(head, 6);
       
        Node head2=addAtHead(null, 5);
        head2=addAtTail(head, 7);
        head2=addAtTail(head, 9);
       
        Node head3=addtwoList(head, head2);
        printList(head3);

        // head=addAtTail(head, 20);
        // head=addAtTail(head, 30);
        // head=addAtTail(head, 40);
        // head=addAtTail(head, 30);
        // head=addAtTail(head, 20);
        // head=addAtTail(head, 10);
        // head=addAtTail(head, 50);
        // head=addAtHead(head, 5);
        // head=addAtPos(head, 35, 5);
        // head=addAtPos(head, 15  , 3);
        
        // head=dltAtTail(head);
        // head=dltAtHead(head);
        // head=dltwithData(head, 30);
        // head=update(head, 36, 25);

        // int pos= searchwithkey(head, 20);
        // System.out.println(pos);

        // printList(head);
        // head=reverse(head);
        // printList(head);
        // Node middle =findMiddleNode(head);
        // System.out.println(middle.data);
        // System.out.println(isPalindrome(head));

        
    }
    
}
