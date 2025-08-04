import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Stack {
    public static void main(String args[]) {

        String[] test = new String[]{"mon","tue","wed"};
        System.out.println(Arrays.toString(test));
        for (String i : test) System.out.println("Day="+ i);
        for(int i=0;i<test.length;i++ ) {test[i]=test[i].toUpperCase() ;System.out.println(test[i]);}
        int[] arr={78,5,1,0,8,10};
        Sort a= new Sort();
        BinarySearch s= new BinarySearch();
         a.MergeSorting(arr);
        int in= s.search(arr,1);
        System.out.println(in);

//        for(int i:arr)System.out.println(i);
        System.out.println(Arrays.toString(arr));
        }
    }
