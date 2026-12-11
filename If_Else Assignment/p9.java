import java.util.*;
class LoanApproval{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Salary : ");
		int salary=sc.nextInt();
		System.out.print("Enter Score : ");
		int score=sc.nextInt();
		if(salary>=45000 && score==800){
			System.out.println("Loan Approved");
		}else{
			System.out.println("Loan Not Approved");
		}
	}
}