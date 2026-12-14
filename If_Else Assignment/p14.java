import java.util.*;
class Demo{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Number Of Units To Calculate Electricity Bill : ");
		int unit=sc.nextInt();
		if(unit<=150){
			System.out.println(unit*7);
		}else{
			System.out.println(unit*10);
		}
	}
}