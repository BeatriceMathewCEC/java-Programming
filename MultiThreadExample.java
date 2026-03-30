import java.util.Scanner;
class Fibonacci implements Runnable{
private int n;
public Fibonacci(int n){
this.n=n;
}
	public void run(){
		int a=0, b=1;
		System.out.println("Fibonacci Series:");
		for(int i=0;i<n;i++){
			System.out.println(a + " ");
			int next= a+ b;
			a=b;
			b=next;
			 try {
                Thread.sleep(100); 
            } catch (InterruptedException e) {
                System.out.println(e);
            }
}
		 System.out.println();
	}
}
class Evennumber implements Runnable{
	private int start,end;
	public Evennumber(int start,int end){
		this.start=start;
		this.end=end;
	}
	public void run()
	{
		System.out.println("Even Numbers:");
		for(int i=start;i<=end;i++){
			if(i%2==0)
			{
				System.out.println(i+ " ");
			}
			try {
                Thread.sleep(100); 
            } catch (InterruptedException e) {
                System.out.println(e);
            }
}
		 System.out.println();
	}
}


public class MultiThreadExample {
    public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter number of fibonacci terms: ");
	int n=sc.nextInt();
	System.out.println("Enter the start of range: ");
	int start=sc.nextInt();
	System.out.println("Enter the end of range: ");
	int end=sc.nextInt();

	Fibonacci fib = new Fibonacci(n);
	Evennumber even = new Evennumber(start,end);

        Thread t1 = new Thread(fib);
        Thread t2 = new Thread(even); 

        t1.start(); 
        t2.start(); 


	sc.close();
    }
}
	
