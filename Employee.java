import java.util.*;
class Employ{
	int eno;
	String ename;
	double salary;
	
	Employ(int c,String n,double s){
		eno=c;
		ename=n;
		salary=s;
	}
}
	
class Employee{
	public static void main(String[] args){
	Scanner sc=new Scanner(System.in);

	System.out.println("Number of employees:");
        int total = sc.nextInt();

        Employ[] emp = new Employ[total];

        for (int i = 0; i < total; i++) {
            System.out.println("Enter employee number:");
            int c = sc.nextInt();

            System.out.println("Enter employee name:");
            String name = sc.next();

            System.out.println("Enter salary:");
            double s = sc.nextDouble();

            emp[i] = new Employ(c, name, s);
        }

	 
	System.out.println("Enter the key employee number to search:");
        int key = sc.nextInt();
        
       boolean found = false;

        
        for (int i = 0; i < total; i++) {
            if (key == emp[i].eno) {
                System.out.println("Employee found at position: " + (i + 1));
                System.out.println("Employee name: " + emp[i].ename);
                System.out.println("Employee salary: " + emp[i].salary);
                found = true;
                break; 
            }
        }

    
        if (!found) {
            System.out.println("Element not found");
        }
}
}
				
