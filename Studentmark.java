import java.util.Scanner;
class Studentmark{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
System.out.print("Enter number of subjects:");
int n=sc.nextInt();
int mark[]=new int[n];
int total=0;
for(int i=0;i<n;i++){
System.out.println("Enter marks of subject"+(i+1)+":");
mark[i]=sc.nextInt();
total+=mark[i];
}
double percentage=(double)total/n;
System.out.println("Total marks="+total);
System.out.println("Percentage="+percentage+"%");
sc.close();
}
}
