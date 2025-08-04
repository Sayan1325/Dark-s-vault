package TreeSet;


import java.util.Arrays;
import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

public class Main {
        public static void main(String args[]) {

            Set<Integer> tree= new TreeSet<>();
            tree.add(10);
            tree.add(4);
            int c= Math.max(4,5);
            tree.add(40);
            tree.add(400);
            System.out.println(tree);

            TreeSet<String> a= new TreeSet<>(Comparator.comparing(String::length));
            a.add("bear");
            a.add("hjwefgfwe");
            a.add("zebraa");
            System.out.println(a);
            a.remove("bear");
            System.out.println(a);
            int[] arr= {40,2,5,1,93};
            Isort ow = new Isort();
            ow.InsertionSort(arr);
            System.out.println(Arrays.toString(arr));



        }
    }