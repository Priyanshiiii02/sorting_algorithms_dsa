import java.util.ArrayList;

public class mergesort {
    public static void main(String[] args) {
        int[] arr = {5, 6, 3, 7, 8, 2, 9, 2, 9};
        merge(arr, 0, arr.length - 1);
        //ArrayList<Integer> sorted=mergearr(arr,0,mid,arr.length-1);
        for (int i = 0; i<arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
    }
    public static void mergearr(int[]arr,int left,int mid,int right){
        ArrayList<Integer> list=new ArrayList<> ();
        int low=left;
        int high=mid+1;
        while(low<=mid && high<=right){
            if(arr[low]<=arr[high]){
                list.add(arr[low]);
                low++;
            }
            else {
                list.add(arr[high]);
                high++;
            }
        }
        while(low<=high){
            list.add(arr[low]);
            low++;
        }
        while(high<=right){
            list.add(arr[high]);
            high++;
        }
        for(int i=0;i<list.size();i++){
            arr[i]=list.get(i-left);
        }
    }
    public static void merge(int[] arr,int left,int right)
    {
        if(left>=right)
            return;
        int mid=(left+right)/2;
        merge(arr,left,mid);
        merge(arr,mid+1,right);
        mergearr(arr,left,mid,right);
    }
}
