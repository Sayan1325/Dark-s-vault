package FindLas;

import java.util.Arrays;
import java.util.Scanner;

public class Findfirst{

    public static int search(int[] arr, int tar) {

        int l = 0;
        int r = arr.length - 1;
        while (l <= r) {
            int mid = (l + r) / 2;
            if (arr[mid] == tar) return mid;
            if (arr[l] <= arr[r]) {
                if (arr[l] <= tar && tar < arr[mid]) {
                    r = mid - 1;
                } else {
                    l = mid + 1;
                }
            } else {
                if (arr[mid] < tar && tar <= arr[r]) {
                    l = mid + 1;
                } else r = mid - 1;
            }
        }
        return -1;

    }
    public static void main(String args[]){

            Scanner a= new Scanner(System.in);
            System.out.println("enter the length of array:");
            int[] arr= new int[a.nextInt()];
            System.out.println("enter the numbers of the array");
            for (int i=0; i <arr.length; i++){
                arr[i]= a.nextInt();
            }
            System.out.println("Target number to search:");
            int t = a.nextInt();


            int check= search(arr, t);
            System.out.print("Sorted array:"+ Arrays.toString(arr));
            if(check==-1) System.out.println("\n Number not found or array too small");
            else System.out.println("the index is:"+ check);

    }
}