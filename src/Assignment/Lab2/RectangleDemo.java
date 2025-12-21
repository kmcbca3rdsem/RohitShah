package Assignment.Lab2;

class Rectangle{
    double length;
    double width;

    double area() {
        return length*width;
    }

    double perimeter(){
        return 2*(length+width);
    }

    void display(){
        System.out.println("Area: "+area());
        System.out.println("Perimeter: "+perimeter());
    }
}

public class RectangleDemo{
    public static void main(String[] args){
        Rectangle r1 = new Rectangle();

        r1.length = 10;
        r1.width = 5;
        r1.display();
    }
}
