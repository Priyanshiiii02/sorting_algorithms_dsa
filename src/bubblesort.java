public class bubblesort {
    public static void main(String[] args) {
        int[] arr={2,3,1,5,8,4,9};
        bubble(arr);
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]);
        }

    }
    static void swap(int[] arr,int i,int j ){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }
    static void bubble(int[] arr){
        for(int i=0;i<arr.length-1;i++){
            for(int j=0;j<arr.length-1-i;j++){
                if (arr[j]>arr[j+1]){
                    swap(arr,j,j+1);
                }
            }
        }
    }
}
