import java.util.*;
class Demo{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Size of Array:");
		int n=sc.nextInt();
		int arr[]=new int[n];
		System.out.println("Array elements:");
		for(int i=0; i<arr.length; i++){
			arr[i]=sc.nextInt();
		}
		System.out.print("Last Element:"+arr[arr.length-1]);
	}
}
