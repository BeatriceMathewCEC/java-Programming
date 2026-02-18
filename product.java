class product{
	int pcode;
	String pname;
	double price;
	product(int c,String n,double p)
	{
		pcode=c;
		pname=n;
		price=p;
	}
	public static void main(String args[])
	{
		product p1=new product(101,"Pen",10);
		product p2=new product(102,"Book",50);
		product p3=new product(103,"Pencil",5);
		if(p1.price < p2.price && p1.price < p3.price)
		{
		System.out.println("Product with lowest price:");
		System.out.println(p1.pcode+" "+p1.pname+" "+p1.price);
		}
		else if(p2.price < p3.price)
		{
		System.out.println("Product with lowest price:");
		System.out.println(p2.pcode+" "+p2.pname+" "+p2.price);
		}
		else
		{
		System.out.println("Product with lowest price:");
		System.out.println(p3.pcode+" "+p3.pname+" "+p3.price);
		}
	}
}
