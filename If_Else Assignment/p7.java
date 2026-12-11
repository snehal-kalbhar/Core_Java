import java.util.*;

class Discount{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Amount : ");
		int amount=sc.nextInt();
		if(amount<=7000){
			System.out.println("10% Discount");
		}else{
			System.out.println("20% Discount");
		}
	}
}