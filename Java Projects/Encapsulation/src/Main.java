import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
       Scanner a = new Scanner(System.in);
        Scanner b = new Scanner(System.in);
        System.out.println("Hello and welcome! \n Please enter the amount and current balance");
        try {

            double amount= a.nextDouble();
         double balance= b.nextDouble();
         BankAccount ins = new BankAccount(amount, balance);
        int choice =4;

         while (choice !=0){
             System.out.println("\nChoose what to do:\n 1. withdraw \n 2.Deposit \n 3.Balance check \n 0. to exit");
              choice= a.nextInt();
             switch (choice) {
                 case 1: ins.Withraw();
                 break;
                 case 2: ins.Deposit();
                 break;
                 case 3: ins.getBalance();
                 break;
                 case 0: break;
                 default: System.out.println("Please choose correct value");

             }
        }
    } catch (RuntimeException e) {
            System.out.println("Please enter integer data");
        }
}
    }