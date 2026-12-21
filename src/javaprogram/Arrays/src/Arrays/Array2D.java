package Arrays;
import java.util.Scanner;
public class Array2D {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter no of Rows: ");
		int row=sc.nextInt();
		System.out.print("Enter no of Colonums: ");
		int col=sc.nextInt();
		int[][] arr=new int[row][col];
		int[][] arr1=new int[row][col];
		for(int i=0;i<row;i++)
		{
			for(int j=0;j<col;j++)
			{
				arr[i][j]=sc.nextInt();
			}
		}
		for(int i=0;i<row;i++)
		{
			for(int j=0;j<col;j++)
			{
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
		for(int i=0;i<row;i++)
		{
			for(int j=0;j<col;j++)
			{
				arr1[i][j]=sc.nextInt();
			}
		}
		for(int i=0;i<row;i++)
		{
			for(int j=0;j<col;j++)
			{
				System.out.print(arr1[i][j]+" ");
			}
			System.out.println();
		}
		System.out.println("\nAddition \n");
		for(int i=0;i<row;i++) {
			for(int j=0;j<col;j++)
			{
				arr1[i][j]=arr1[i][j]+arr[i][j];
			}
		}
		for(int i=0;i<row;i++)
		{
			for(int j=0;j<col;j++)
			{
				System.out.print(arr1[i][j]+" ");
			}
			System.out.println();
		}
		
	}

}
