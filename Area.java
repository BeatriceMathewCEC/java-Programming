import java.util.Scanner;
class Area{
	void area(int s){
		int result=s*s;
		System.out.println("Area of a square is :"+result);
	}
	void area(int l,int b){
		int result=l*b;
		System.out.println("Area of a Rectangle is :"+result);
	}
	void area(double r){
		double result=3.14*r*r;
		System.out.println("Area of a Circle is :"+result);
	}

	public static void main(String[] args){

 		Scanner sc=new Scanner(System.in);

		System.out.println("Enter Square side: ");
		int side=sc.nextInt();

		System.out.println("Enter Rectangle length and breadth: ");
		int len=sc.nextInt();
		int brh=sc.nextInt();

		System.out.println("Enter Circle radius: ");
		double radius=sc.nextDouble();
		
		Area obj=new Area();
		obj.area(side);
		obj.area(len,brh);
		obj.area(radius);
	}
}

			 

