import java.util.Scanner;

class MyException extends Exception{
	MyException(String message){
		super(message);
}
}
public class averageexception{
	public static void main(String[] args){
		Scanner sc =new Scanner(System.in);
		System.out.print("Enter how many numbers: ");
		int n = sc.nextInt();
		int sum=0;
		
		try{
			for(int i=1;i<=n;i++){
				System.out.print("Enter number "+i+":");
				int num=sc.nextInt();
				if(num<0){
					throw new MyException("Negative number not allowed: "+num);
				}
				sum += num;
			}
			double average =(double) sum/n;
			System.out.println("Average: "+average);
			}
			catch(MyException e){
				System.out.println("Exception caught: "+e.getMessage());
			}
		}
	} 
