import java.util.*;
class SalaryBonus{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Salary : ");
		int salary=sc.nextInt();
		System.out.print("Enter Experience : ");
		int exp=sc.nextInt();
		if(salary>=40000 && exp>3){
			System.out.println("Bonus Approved");
		}else{
			System.out.println("Bonus Not Approved");	
		}
	}
}