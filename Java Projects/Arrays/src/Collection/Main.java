package Collection;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.DoubleStream;

import static java.lang.Double.sum;

public class Main { 
    public static void main(String args[]) {

   Room a= new Room("5mtr",200);
    Room b= new Room("5mtr",200);
        Room c= new Room("5mtr",500);

        Collection<Room> data= new ArrayList<>(List.of(a,b,c));
//        Collection<Room> data= List.of(a,b,c);

    double r= revenue(data);
        System.out.println(r);
}

 public static double revenue(Collection<Room> room){

   return  room.stream()
            .mapToDouble(r-> r.getRevenue())
     .sum();

 }

}
