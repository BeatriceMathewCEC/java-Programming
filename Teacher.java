import java.util.Scanner;
class Employee{
	int id;
	String name;
	int salary;
}
class Teacher extends Employee{
	
	String department;
	String subject;
	
	Teacher(int id,String name,int salary,String dept,String sub){
		this.id=id;
		this.name=name;
		this.salary=salary;
		department=dept;
		subject=sub;
	}

	int display(int id){
		System.out.println("***********************");
		System.out.println("Teacher ID "+id+" Details");
		System.out.println("Teacher name "+name+" Ass.prof from "+department);
		System.out.println("Subject "+subject);
		System.out.println("Salary "+salary);
		return 0;
	}
	
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter no of teacher: ");
		int n=sc.nextInt();
		sc.nextLine();
		Teacher tech[]=new Teacher[n];
		System.out.println("****Enter Teacher Details*****");
		for(int i=0;i<n;i++)
		{
			System.out.println("Teacher "+(i+1)+"Detailes: Name,Salary,Department,Subject Respectively");
			String name=sc.nextLine();
			int salary=sc.nextInt();
			sc.nextLine();
			String dep=sc.nextLine();
			String sub=sc.nextLine();

			tech[i]=new Teacher(i+1,name,salary,dep,sub);
		}
	System.out.println("TEACHER DETAILS....");
	for(int i=0;i<n;i++){
		tech[i].display(i+1);
	}
}
}

