//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome!\n");
        Employee a = new Employee("Sayan", 10000);
        Employee b= new Employee("Ritesh", 5000);
        System.out.println(b.getSalary());
        a.ComissionRate();
        System.out.println(a.getSalary());

        }
    }