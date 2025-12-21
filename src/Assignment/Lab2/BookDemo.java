package Assignment.Lab2;

class Book{
    String title;
    String author;
    double price;

    void applyDiscount(double percent){
        price=price-(price*percent/100);
    }

    void display(){
        System.out.println("Title: "+title);
        System.out.println("Author: "+author);
        System.out.println("Price: "+price);
    }
}

public class BookDemo{
    public static void main(String[] args){
        Book b1=new Book();

        b1.title="Rohit Shah Biography";
        b1.author="Rohit Shah";
        b1.price=50000;

        b1.applyDiscount(10);
        b1.display();
    }
}
