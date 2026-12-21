class Student{
	int a=10;
	Student(int b){
		a=b;
		System.out.println(a);
	}
}
class Demo{
	public static void main(String[]args){
		Student s1=new Student(50);
	}
}