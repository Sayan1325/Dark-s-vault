public class Developer extends Employee {

    public Developer(String name, double salary) {
        super(name, salary);
    }

    public double increment() {
        this.salary*= 0.5;
        return this.getSalary();
    }
}