package BinarySearch;

import java.util.Arrays;
import java.util.Scanner;

public class BinarySearch {

    public static int search(int[] arr, int a) {

        if (arr.length < 1) return -1;
        int h = arr.length - 1;
        int l = 0;
        while (l <=h) {
            int mid = (l + h) / 2;
            int m = arr[mid];
            if (m == a) return mid;
            else if (m < a) {
                l = mid+1;
            } else h = mid-1;

        }
        return -1;
    }
    public static int findFirst(int[] arr, int target) {
        int ans = -1;
        int l = 0, h = arr.length - 1;

        while (l <= h) {
            int mid = (l + h) / 2;

            if (arr[mid] == target) {
                ans = mid;        // possible answer
                h = mid - 1;      // but go left to find earlier one
            } else if (arr[mid] < target) {
                l = mid + 1;
            } else {
                h = mid - 1;
            }
        }

        return ans;
    }

    public static int findLast(int[] arr, int target) {
       int ans= -1;
       int l=0;
       int h= arr.length-1;
       while(l<=h){
           int mid= (l+h)/2;
           if (arr[mid]==target) {
               ans = mid;
               l = mid + 1;
           } else if (arr[mid] < target) l=mid+1;
           else h=mid-1;

           }


        return ans;
    }

    public static int[] searchRange(int[] arr, int target) {
        return new int[]{ findFirst(arr, target), findLast(arr, target) };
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
        Arrays.sort(arr);

        int check= search(arr, t);
        System.out.print("Sorted array:"+ Arrays.toString(arr));
        if(check==-1) System.out.println("\n Number not found or array too small");
        else System.out.println("the index is:"+ check);
    }
}
