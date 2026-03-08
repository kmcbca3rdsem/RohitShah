package Assignment.Lab2;

class Book{
    String title;
    String author;
    double price;
    double discount;
    double priceAfterDis;

    void applyDiscount(){
        priceAfterDis=price-(price*discount/100);
    }

    void display(){
        System.out.println("Title: "+title);
        System.out.println("Author: "+author);
        System.out.println("Price: "+price);
        System.out.println("Price After Discount("+discount+"%): "+priceAfterDis);
    }
}

public class BookDemo{
    public static void main(String[] args){
        Book b1=new Book();

        b1.title="Rohit Shah Biography";
        b1.author="Rohit Shah";
        b1.price=50000;
        b1.discount=10;

        b1.applyDiscount();
        b1.display();
    }
}
