package method;

import java.util.Scanner;

class bank{
	private double balance;
	public double getbalance()
	{
		return balance;
	}
	public void deposit(double amt)
	{
		if(amt>0)
		{
			balance+=amt;
			System.out.println("Deposited Amount :"+getbalance());
		}
		else
		{
			System.out.println("Invalid Amount");
		}
	}
	public void withdraw(int amt)
	{
		if(amt>balance)
		{
			System.out.println("No sufficient amount to withdraw");
		}
		else
		{
			balance-=amt;
			System.out.println("Amount Withdrawed :"+getbalance());
		}
	}
}
public class Encapsuation {
	
	public static void main(String[] args) {
		Scanner Sc=new Scanner(System.in);
		System.out.print("BANK-------\n1.Withdraw\n2.Deposit\n3.Checkbalance\n4.Exit..");
		bank usr=new bank();
		boolean loop=true;
		while(loop)
		{
			int c=Sc.nextInt();

			if(c==1)
			{
				System.out.print("Enter the amount :");
				int a=Sc.nextInt();
				usr.withdraw(a);
				
			}
			else if(c==2)
			{
				System.out.print("Enter the amount :");
				int a=Sc.nextInt();
				usr.deposit(a);
			}
			else if(c==3)
			{
				System.out.print(usr.getbalance());
			}
			else
			{
				loop=false;
			}
		}

	}

}
