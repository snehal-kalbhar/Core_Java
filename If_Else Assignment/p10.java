import java.util.*;
class Demo{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Marks : ");
		int marks=sc.nextInt();
		if(marks>=92){
			System.out.println("Admission Confirmed, Scholarship Eligible");
		}else{
			System.out.println("Waiting List");
		}	
	}
}