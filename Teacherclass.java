import java.util.Scanner;
class Person{
	String pname;
	String address;
	String gender;
	int age;
}
class Employee extends Person{
	int empid;
	String cname;
	String qual;
	int salary;
	
}
class Teacherclass extends Employee{
	String subject;
	String department;
	int tid;
	Teacherclass(int age,String pname,String address,String gender,int empid,String cname,String qual,int salary,String department,String sub,int tid){
		
		this.age=age;
		this.pname=pname;
		this.address=address;
		this.gender=gender;
			

		this.empid=empid;
		this.cname=cname;
		this.qual=qual;
		this.salary=salary;		

		this.department=department;
		this.subject=subject;
		this.tid=tid;
	}




		void display(){
		System.out.println("***********************");
		System.out.println("Teacher ID " + tid +" | Employee ID: "+ empid);
		System.out.println("Name " + pname +" ( "+ gender +", Age: "+ age +")");
		System.out.println("Address "+ address);
		System.out.println("College: "+ cname +" | Qualification: " + qual);
		System.out.println("Department: "+ department +" | Subject: " + subject);
		System.out.println("Salary "+ salary);
		
	}
	
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);

		System.out.println("Enter no of teacher: ");
		int n=sc.nextInt();
		sc.nextLine();

		Teacherclass tech[]=new Teacherclass[n];

		
		for(int i=0;i<n;i++)
		{
			System.out.println("Enter Teacher Details"+(i+1)+ "---");

			System.out.println("Name: ");
			String name=sc.nextLine();

			System.out.println("Age: ");
			int age=sc.nextInt();
			sc.nextLine();

			System.out.println("Address: ");
			String addr=sc.nextLine();

			System.out.println("Gender:");
			String gen=sc.nextLine();


			System.out.println("Employee ID: ");
			int eid=sc.nextInt();
			sc.nextLine();

			System.out.println("Company.College Name: ");
			String cname=sc.nextLine();
			

			System.out.println("Qalification: ");
			String qual=sc.nextLine();

			System.out.println("Salary:");
			int sal=sc.nextInt();
			sc.nextLine();
			
			System.out.println("Department: ");
			String dep=sc.nextLine();

			System.out.println("Subject: ");
			String sub=sc.nextLine();

			System.out.println("Teacher ID:");
			int tid=sc.nextInt();
			sc.nextLine();


			tech[i]=new Teacherclass(age,name,addr,gen,eid,cname,qual,sal,dep,sub,tid);
		}
		System.out.println("\n======Diplaying teacher details======");
		for(Teacherclass t: tech){
			t.display();
		}
	}
}
