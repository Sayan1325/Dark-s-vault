public class Salesman extends Employee {

    public Salesman(String name, double salary){
        super(name, salary);
    }
    public double ComissionRaise(double c){
        if((c>=0)&&(c<=0.3)) c=c+0.02;
        return c;
    }
}
