public class quicksort {
    public static void main(String[] args) {
        int[] a={3,3,3,3};
        qs(a,0,a.length-1);
        for(int i=0;i<a.length;i++){
            System.out.print(a[i]+" ");
        }
    }
    public static void swap(int[] arr, int i,int j ){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }
    public static int func(int[] arr, int low,int high) {
        int pivot = arr[low];
        int i = low;
        int j = high;
        while (i < j) {
            while (arr[i] <= pivot && i < high) {
                i++;
            }
            while (arr[j] > pivot && j > low)
                j--;
            if (i < j)
                swap(arr, i, j);
        }
            swap(arr, low, j);
            return j;
    }

    public static void qs(int[] arr, int low,int high) {
        int pIndex = 0;
        if (low >= high)
            return;
        pIndex = func(arr, low, high);
        qs(arr, low, pIndex - 1);
        qs(arr, pIndex + 1, high);

    }
}
