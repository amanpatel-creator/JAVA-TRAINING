public class linearsearchkey {
    public static void main(String[] args) {
        int arr[]={10,1,5,7,2,5,6,3};
        int key=7;
      

        for(int i=0;i<arr.length;i++){
            if (arr[i]==key) {
                System.out.println("found at position:- "+(i+1));
                return ;
            }
        }
        System.out.println("key not found");
    }
}
