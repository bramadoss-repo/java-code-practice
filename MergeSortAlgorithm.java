public class MergeSortAlgorithm {
    public static void main(String[] args) {
        int[] array = {38, 27, 43, 3, 9, 82, 10};
        System.out.println("Original Array: ");
        printArray(array);

        mergeSort(array, array.length);
        System.out.println("Sorted Array: ");
        printArray(array);
    }

    private static void mergeSort(int[]  arr , int n)
    {
        if(n < 2)
            return;

       int mid = n/2;
       int[] left = new int[mid];
       int[] right = new int[n-mid];

       for(int i =0; i< mid; i++)
       {
           left[i] = arr[i];
       }
        for(int i =mid; i< n; i++)
        {
            right[i-mid] = arr[i];
        }

        mergeSort(left , mid);
        mergeSort(right, n-mid);
        merge(arr,left, right,mid, n-mid);

    }

    private static void merge(int[] arr , int[] larr, int[] rarr, int l ,int r)
    {
        int i=0,j=0,k=0;

        while( i < l && j < r)
        {
            if(larr[i] <= rarr[j])
            {
                arr[k++] = larr[i++];
            }else {
                arr[k++] = rarr[j++];
            }
        }

        while( i < l)
        {
        arr[k++] = larr[i++];
        }
        while (j < r) {
            arr[k++] = rarr[j++];
        }

    }

    private static void printArray(int[] array) {
        for (int value : array) {
            System.out.print(value + " ");
        }
        System.out.println();
    }
}
