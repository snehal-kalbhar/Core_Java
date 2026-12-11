import java.util.*;
class Demo{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number :");
		int a=sc.nextInt();
		System.out.println("Enter String :");
		String name=sc.next();
		System.out.println(name);
		System.out.println("Enter character :");
		char ch=sc.next().charAt(0);
		System.out.println(ch);
		System.out.println("Enter float value :");
		float num=sc.nextFloat();
		System.out.println(num);
		System.out.println("Enter double value :");
		double value=sc.nextDouble();
		System.out.println(value);
	}
}