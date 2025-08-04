import java.sql.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class TwoPointer {

    public static void reverseArray(int[] a) {

        int l=0;
        int R=a.length-1;
        while (l<R){
            int temp=   a[l];
            a[l]=a[R];
            a[R]= temp;
            l++;
            R--;
        }
        System.out.println(Arrays.toString(a));

    }


    public static void main(String args[]){

        Scanner ip= new Scanner(System.in);
        int[] a;
        int s=0;
        System.out.println("enter array size: ");
        s= ip.nextInt();
        a= new int[s];

        for (int i=0; i<s;i++) {
            System.out.print("enter the"+ i+1 +"number:");
            a[i] = ip.nextInt();
            System.out.println("");
        }
        reverseArray(a);
        }
        }



