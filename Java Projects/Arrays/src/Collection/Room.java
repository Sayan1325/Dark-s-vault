package Collection;

public class Room {
    String size;
   private double revenue;
    public Room(String size, double revenue){
        this.revenue=revenue;
        this.size=size;
    }

    public double getRevenue() {
        return this.revenue;
    }
}
