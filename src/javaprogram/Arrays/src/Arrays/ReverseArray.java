package Arrays;

import java.util.Scanner;

public class ReverseArray {
	 public static void main(String[] args) {
		 Scanner sc=new Scanner(System.in);
			int a=sc.nextInt();
			int[] arr=new int[a];
			int[] rev=new int[a];
			for(int i=0;i<a;i++)
			{
				arr[i]=sc.nextInt();
			}
			int j=0;
			for(int i=a-1;i>=0;i--)
			{
				rev[i]=arr[j];
				j+=1;
			}
			for(int i=0;i<a;i++)
			{
				System.out.print(arr[i]);
			}
			System.out.println();
			for(int i=0;i<a;i++)
			{
				System.out.print(rev[i]);
			}
			
	 }
}
