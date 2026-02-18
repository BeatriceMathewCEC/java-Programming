import java.util.*;
class leapyear{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
int start,end;
System.out.println("Enter starting year:");
start=sc.nextInt();
System.out.println("Enter ending year:");
end=sc.nextInt();
System.out.println("Print Leap Years:");
for(int year=start;year<=end;year++)
{
if((year%400==0)||(year%4==0)&&(year%100!=0))
{
System.out.println(year);
}
}
}
} 
