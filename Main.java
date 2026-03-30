import java.util.Scanner;

interface Shapes{
	int areaRect(int a,int b);
	int areaCir(int r);

	int periRect(int a,int b);
	int periCir(int r);
}
class Rectangle implements Shapes{

	public int areaRect(int a,int b){
		return a*b;
	}
	
	public int periRect(int a,int b){
		return 2*(a+b);
	}

	public int areaCir(int r){
		return 0;
	}
	
	public int periCir(int r){
		return 0;
	}
}

class Circle implements Shapes{

	public int areaRect(int a,int b){
		return 0;
	}
	
	public int periRect(int a,int b){
		return 0;
	}

	public int areaCir(int r){
		return (int)(3.14 * r *r);
	}
	
	public int periCir(int r){
		return (int)(2 * 3.14 * r);
	}
}
public class Main{
	public static void main(String[] args){
	
		Scanner sc = new Scanner(System.in);
		Rectangle rect = new Rectangle();
		Circle cir = new Circle();

		int choice;
		int l=0;
		int b=0;
		int r=0;

		do{
			System.out.println("\n----MENU----");
			System.out.println("1.Rectangle Area");
			System.out.println("2.Rectangle Perimeter");
			System.out.println("3.Circle Area");
			System.out.println("4.Circle Perimeter");
			System.out.println("5.Exit");
			System.out.print("Enter your choice: ");

			choice = sc.nextInt();

			switch(choice) {
			
				case 1:
					if(l == 0 && b == 0){
						System.out.println("Enter length: ");
						l = sc.nextInt();
						System.out.println("Enter breadth: ");
						b = sc.nextInt();
						System.out.println("Area = " + rect.areaRect(l,b));
					}
					else{
						System.out.println("Area = " + rect.areaRect(l,b));
					}
					break;
		
				case 2:
					if(l == 0 && b == 0){
						System.out.println("Enter length: ");
						l = sc.nextInt();
						System.out.println("Enter breadth: ");
						b = sc.nextInt();
						System.out.println("Perimeter = " + rect.periRect(l,b));
					}
					else{
						System.out.println("Perimeter = " + rect.periRect(l,b));
					}
					break;

				case 3:
					if(r==0){
						System.out.println("Enter radius: ");
						r = sc.nextInt();
						System.out.println("Area = " + cir.areaCir(r));
					}
					else{
						System.out.println("Area = " + cir.areaCir(r));
					}
					break;

				case 4:
					if(r==0){
						System.out.println("Enter radius: ");
						r = sc.nextInt();
						System.out.println("Perimeter = " + cir.periCir(r));
					}
					else{
						System.out.println("Perimeter = " + cir.periCir(r));
					}
					break;

				case 5:
					System.out.println("Program Ended");
					break;
			
				default:
					System.out.println("Invalid Choice");
			}
		}while(choice != 5);
	}
}

					
