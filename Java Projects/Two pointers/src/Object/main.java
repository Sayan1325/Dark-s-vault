package Object;


import java.util.*;

public class main {

    public static void main(String args[]) {
        Scanner b = new Scanner(System.in);
        System.out.print("enter no of books:");
        ArrayList<Book> a = new ArrayList<>();
        int l = b.nextInt();
        b.nextLine();

        for (int i = 0; i < l; i++) {
            System.out.print("\n enter author: ");
            String au = b.nextLine();
            System.out.print("\n enter title: ");
            String t = b.nextLine();
            System.out.print("\n enter price: ");
            int p = b.nextInt();
            b.nextLine();
            a.add(new Book(au, t, p));

        }
        int c = 1;
        while (c != 0) {
//            System.out.println("Please choose from the given options:");
            System.out.println("1. Add Data\n2.Sort by price\n3. Remove by title\n4.Show total\n5. Seacrch by title\n 0.exit");
            c=b.nextInt();
            b.nextLine();
            switch (c) {

                case 1:
                    System.out.println("Enter the details:");
                    System.out.print("\n enter author: ");
                    String au = b.nextLine();
                    System.out.print("\n enter title: ");
                    String t = b.nextLine();
                    System.out.print("\n enter price: ");
                    int p = b.nextInt();
                    b.nextLine();
                    a.add(new Book(au, t, p));
                    break;
                case 2:
                    System.out.println("Sorting by price");
                    Collections.sort(a, (b1, b2) -> Integer.compare(b2.price, b1.price));
                    System.out.print("Sorted: ");

                    for (Book n : a) {
                        System.out.println(n);
                    }
                    break;
                case 3:

                    System.out.print("Type Title name to remove:");
                    String remove = b.nextLine();
                    a.removeIf(b1 -> b1.title.equalsIgnoreCase(remove));

                    break;
                case 5:
                    System.out.print("Type title name:");
                    String titl = b.nextLine();
                    int count=0;
                    for (Book n : a) {
                        if (n.title.equals(titl)) {

                            System.out.println(n);
                            ++count;
                        }
                    }if( count==0) System.out.println("Book not found");
                    break;
                case 4:
                    int total = 0;
                    for (Book tot : a) {
                        total += tot.price;
                    }
                    System.out.println("Total price of books= Rs" + total);
                    break;
                case 0:
                    System.out.println("Exiting the case");
                    break;
                default:
                    System.out.println("Please choose from the given options:");
                    break;
            }
        }


    }
}



