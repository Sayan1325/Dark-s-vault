package Queue;

import java.util.ArrayDeque;

import java.util.Queue;

public class Main {
    public static void main(String args[]) {

        Queue<String> shop = new ArrayDeque<>();
        shop.offer("one");
        shop.offer("two");
        shop.offer("three");
        System.out.println(shop);
        System.out.println(shop.peek());
shop.poll();
        System.out.println(shop);

    }
}
