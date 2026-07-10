import java.util.*;

public class stockspan {                        // monotonic stack
    public static void main(String[] args) {
        int[] arr = {50, 80, 60, 70, 60, 100, 90};
        int n = arr.length;
        int[] ans = new int[n];
      
        Deque<Integer> st = new ArrayDeque<>();
        st.push(arr[0]);
        ans[0]=1;
        for (int i = 1; i < n; i++) {
            Deque<Integer> temp=new ArrayDeque<>();
            int c=1;
            int curr=arr[i];
            
            while (!st.isEmpty()) {
               if (curr>=st.peek()) {
                    c+=st.size();
                    st.push(curr);
                    break;
                }
                temp.push(st.pop());
            }
            ans[i]=c;
            while(!temp.isEmpty()){
                st.push(temp.pop());
            }
        }
        for(int i=0;i<n;i++){
            System.out.print(ans[i]+" ");
        }
       
    }
}