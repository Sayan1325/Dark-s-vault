package Object;

public class Book {
    String author;
    String title;
    int price;

    public Book(String author, String title, int price){
      this.author= author;
      this.title= title;
      this.price= price;

    }
    @Override
    public String toString() {

        return "Book:"+title+", Author: "+author+", price: "+price;
    }
}
