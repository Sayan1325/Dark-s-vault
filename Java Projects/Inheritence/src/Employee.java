import javax.xml.namespace.QName;

public class Employee {
    private String name;
    protected double salary;

    public Employee(String name, double salary){
        this.salary= salary;
        this.name=name;


    }

    public double getSalary(){
       return salary;
    }

    public String getName() {
        return name;
    }

}
