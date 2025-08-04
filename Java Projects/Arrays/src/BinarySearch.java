import java.util.*;

public class BinarySearch {

    public static int search(int[] arr, int n) {
       int low= 0;

       int high=arr.length-1;

        while (low <=high ) {
            int mid = (low+ high )/ 2;
            int m= arr[mid];
           if (m==n) return mid;
           if (m>n)  {
               high= mid-1;
           }else low= mid+1;

        }
        return -1;
    }
}