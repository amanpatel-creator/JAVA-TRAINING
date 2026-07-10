import java.util.*;;
public class nextgreatest {
    public static void main(String[] args) {
        int[]arr={2,1,5,9,7,10};
        int n=arr.length;
        int[]ans=new int[arr.length];
        ans[n-1]=-1;
        Deque<Integer> st=new ArrayDeque<>();
        st.push(arr[n-1]);

        for(int i=n-2;i>=0;i--){
            int data=arr[i];
            Deque<Integer> temp=new ArrayDeque<>();
            while (!st.isEmpty()) {
                if (st.peek()>data) {
                    ans[i]=st.peek();
                    st.push(data);
                    while (!temp.isEmpty()) {
                        st.push(temp.pop());
                    }
                    break;
                }else{
                    temp.push(st.pop());
                }                
            }
            if (st.isEmpty()) {
               ans[i]=-1; 
            }
            while (!temp.isEmpty()) {
                st.push(temp.pop());
            }
        }
        for(int i=0;i<n;i++){
          System.out.print(ans[i]+" ");
        }
        
    }
}