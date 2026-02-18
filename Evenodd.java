import java.util.Scanner;
class Evenodd{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
int n;
System.out.println("Enter a number:");
n=sc.nextInt();
if(n%2==0){
System.out.println("Even number");
}
else{
System.out.println("odd number");
}
}
}
