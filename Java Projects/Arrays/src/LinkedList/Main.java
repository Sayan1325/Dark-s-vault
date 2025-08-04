package LinkedList;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class Main {
     public static void main(String args[]) {

         LinkedList<String> shop = new LinkedList<>();
         shop.add("dhaniya");
         shop.add("gajor");
         shop.add("doodh");
         System.out.println(shop);
         shop.add(1,"mangu");
         System.out.println(shop);
         shop.removeLast();
//         shop.reversed();
        List<String> sync= Collections.synchronizedList(shop);
         System.out.println(shop);

     }
 }