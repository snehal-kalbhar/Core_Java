import java.util.*;
class Demo{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Balance : ");
		int balance=sc.nextInt();
		System.out.print("Enter Amount : ");
		int amount=sc.nextInt();
		if((balance-amount)>=(balance/2)){
			System.out.println("Transaction Successful");
		}else{
			System.out.println("Transaction Failed");	
		}
	}
}