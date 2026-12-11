import java.util.*;
class Movie_Booking{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Age : ");
		int age=sc.nextInt();
		System.out.print("Enter availability :");
		boolean availability=sc.nextBoolean();
		if(age>=18 && availability){
			System.out.println("Booking Confirmed");
		}else{
			System.out.println("Not Allowed");
		}
	}
}