
public class BankAccount {
    private double Balance = 0;
    private double Amount = 0;

    public BankAccount(double Amount, double Balance) {

        this.Amount = Amount;
        this.Balance = Math.max(Balance, 0);


    }

    public void Withraw() {

        if ((this.Amount <= this.Balance) && (this.Amount!=0)) {
            System.out.println("The amount: Rs" + this.Amount + " has been withdrawn");
            this.Balance -= this.Amount;
        }else System.out.println("The amount entered is 0");
    }

    public void Deposit() {

        if (this.Amount > 0) {
            System.out.println("The amount: Rs" + this.Amount + " has been deposited ");
            this.Balance += this.Amount;
        } else System.out.println("The amount entered is 0");

    }

    public void  getBalance(){

        System.out.println("Your balance is: Rs"+ this.Balance +"\n");
    }
}
