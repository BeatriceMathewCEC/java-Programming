import java.util.Scanner;

public class exception{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int arr[] = new int[5];
		try{
			System.out.println("Enter 5 elements:");
			for(int i=0;i<5;i++){
				arr[i]=sc.nextInt();
			}
			System.out.println("Enter index to access: ");
			int index=sc.nextInt();
			System.out.println("Element ="+arr[index]);
		}
		catch(ArrayIndexOutOfBoundsException e){
			System.out.println("Error:Array index of bounds!");
		}
		try{
			
			System.out.print("First number:");
			int a = sc.nextInt();	

			System.out.print("Second number:");
			int b = sc.nextInt();

			int result = a/b;
			System.out.println("Result ="+result);
		}
		catch(ArithmeticException e){
			System.out.println("Error:Cannot divide by zero!");
		}
		System.out.println("Program continues...");
	}
}
