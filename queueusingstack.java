import java.util.*;
import java.util.Deque;
import java.util.LinkedList;

public class queueusingstack {
    static  Deque<Integer>st1=new LinkedList<>();
    static  Deque<Integer>st2=new LinkedList<>();

    void enqueue(int val){
        if (st2.isEmpty()) {
            st1.push(st2.pop());
        }
        st1.push(val);
    }
    static void dequeue(){
        while (!st1.isEmpty()) {
            st2.push(st1.pop());
        }
        st2.pop();
    }
    static int peek(){
        while (!st1.isEmpty()) {
            st2.push(st1.pop());
        }
        return st2.peek();
    }

    public static void main(String[] args) {
        
    }
}
