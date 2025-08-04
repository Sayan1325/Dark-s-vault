package Stack;

import java.util.*;
import java.util.Stack;
import java.util.Deque;
import java.util.ArrayDeque;

public class StackMain {
    public static void main(String args[]) {

        Deque<String> shop = new ArrayDeque<>();
        shop.push("first");
        shop.push("second");
        shop.push("third");
        System.out.println(shop);
        System.out.println(shop.peek());
        shop.pop();
        System.out.println(shop.poll());
        System.out.println(shop);


    }
}