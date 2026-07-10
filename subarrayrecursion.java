public class subarrayrecursion {
    static void subarray(int arr[],int start,int end){
        if(start==arr.length){
            return;
        }
        if(end==arr.length){
            subarray(arr,start+1,start+1);
            return;
        }
        for(int i=start;i<=end;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();

        subarray(arr,start,end+1);
    }
    public static void main(String[] args) {
        int[] arr={1,2};
        subarray(arr,0,0);
    }
}

