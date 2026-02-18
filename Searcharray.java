import java.util.*;
class Searcharray{
	public static void main(String[] args){
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the limit:");
	int n=sc.nextInt();
	int arr[]=new int[n];
	System.out.println("Array elements:");
	for(int i=0;i<n;i++){
		arr[i]=sc.nextInt();
	}
	System.out.println("Enter the key element:");
	int key=sc.nextInt();
	int pos=0,flag=0;
	for(int i=0;i<n;i++){
		if(key==arr[i])
		{
			pos=i+1;
			System.out.println("Element found at position "+pos);
			flag=1;
			break;
		}
	}
		if(flag==0){
		System.out.println("Element not found");
		}
	
}
}
		
