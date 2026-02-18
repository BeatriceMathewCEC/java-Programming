import java.util.Scanner;
class Symmetric{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
		System.out.println("Enter number of rows:");
		int r=sc.nextInt();
		System.out.println("Enter number of columns:");
		int c=sc.nextInt();
		if(c!=r)
		{
		System.out.println("Row and Column must be same");
		return;
		}
		int[][] a=new int[r][c];
		int[][] b=new int[r][c];
		int[][] transpose=new int[r][c];
		int flag=1;
		System.out.println("Enter elements of matrix:");
		for(int i=0;i<r;i++){
			for(int j=0;j<c;j++){
				a[i][j]=sc.nextInt();
			}
		}
		System.out.println("The matrix is:");
		for(int i=0;i<r;i++){
			for(int j=0;j<c;j++){
				System.out.print(a[i][j]+" ");
			}
		System.out.println();
		}
		
		for(int i=0;i<r;i++){
			for(int j=0;j<c;j++){
				transpose[i][j]=a[j][i];
			}
			System.out.println();
		}
		System.out.println("Transpose of a matrix:");
		for(int i=0;i<r;i++){
			for(int j=0;j<c;j++){
				System.out.print(transpose[i][j]+" ");
			}
		System.out.println();
		}

		for(int i=0;i<r;i++){
			for(int j=0;j<c;j++){
				if(a[i][j] != transpose[i][j]){
				flag=0;
				break;
				}
			}
		}
		if(flag==0)
		{
			System.out.println("Not Symmetric");
		}
		else{
			System.out.println("It is a Symmetric");
		}
	}
}

		
