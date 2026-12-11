import java.util.*;
class Demo{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size of array:");
		int size=sc.nextInt();
		int a[]=new int[size];
		System.out.print("Enter Array Elements:");
		for(int i=0; i<a.length; i++){
			a[i]=sc.nextInt();
		}
		int i=0;
		while(i<a.length){
			System.out.print(a[i]+" ");
			i++;
		}
	}
}