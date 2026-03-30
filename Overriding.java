import java.util.Scanner;

class Shape{
	 
	void calculateArea(){
		System.out.println("Area depends on the shape type,");
	}
}

class Rectangle extends Shape {
	double length;
	double width;

	Rectangle(double length,double width){
		this.length=length;
		this.width=width;
	}
	void calculateArea(){
		System.out.println("Rectangle Area: "+(length * width));
	}
}
class Square extends Shape{
	
	double side;

	Square(double side)
	{
		this.side=side;
	}
	void calculateArea(){
		System.out.println("Square Area: "+ (side*side));
	}
}
class Circle extends Shape{
	double radius;

	
	Circle(double radius){
		this.radius=radius;
	}
	void calculateArea(){
		System.out.println("Circle Area: "+ (3.14*radius*radius));
	}
}
public class Overriding{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("----ENTER DIMENSIONS----");
	
		System.out.println("Enter length of rectangle:");
		double length=sc.nextDouble();
		System.out.println("Enter width of rectangle:");
		double width=sc.nextDouble();


		System.out.println("Enter side of square:");
		double side=sc.nextDouble();

		System.out.println("Enter radius of circle:");
		double radius=sc.nextDouble();


		Shape shape1=new Rectangle(length,width);
		Shape shape2=new Square(side);
		Shape shape3=new Circle(radius);
  	
		System.out.println("\n----Calculate areas--");
		shape1.calculateArea();
		shape2.calculateArea();
		shape3.calculateArea();

		System.out.println();

		Shape genericShape = new Shape();
		genericShape.calculateArea();
	}
}

		
