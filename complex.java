import java.util.Scanner;
class complex{
	public static void main(String args[])
	{
	Scanner sc=new Scanner(System.in);
	int r1,i1,r2,i2;
	int r,i;

	System.out.println("Enter real part of first complex number:");
	r1=sc.nextInt();

	System.out.println("Enter imaginary part of first complex number:");
	i1=sc.nextInt();

	System.out.println("Enter real part of second complex number:");
	r2=sc.nextInt();

	System.out.println("Enter imaginary part of second complex number:");
	i2=sc.nextInt();

	r=r1+r2;
	i=i1+i2;
	System.out.println("Sum ="+r+"+"+i+"i");
	}
}
