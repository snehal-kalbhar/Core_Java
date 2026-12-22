class Student{
	int rollNo;
	String name;
	Student(int n, String s){
		rollNo=n;
		name=s;
		System.out.println(rollNo+" : "+name );
	}
}
class Demo{
	public static void main(String[]args){
		Student s1=new Student(1,"A");
		Student s2=new Student(2,"B");
	}
}