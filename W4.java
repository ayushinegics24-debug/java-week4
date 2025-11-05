abstract class Shape {
    int a,b;
    abstract void printArea();
    
}
class rectangle extends Shape {
    rectangle(int x, int y){
        a=x;
        b=y;
    }
    void printArea(){
        System.out.println("Area of rectangle:" + (a*b));
    }
}
class triangle extends Shape{
    triangle(int x, int y){
        a=x;
        b=y;
    }
    void printArea(){
        System.out.println("Area of triangle:" + (0.5*a*b));
    }
}
class circle extends Shape{
    circle(int r){
        a=r;
    }
    void printArea(){
        System.out.println("Area of circle:" + (3.14*a*a));
    }
}
public class W4{
    public static void main (String[]args){
        rectangle r= new rectangle(5,10);
        triangle t = new triangle(5,7);
        circle c = new circle(8);
    r.printArea();
    t.printArea();
    c.printArea();
    }
}