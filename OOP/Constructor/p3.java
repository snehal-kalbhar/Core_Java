class Student{
	int age;
	String name;
	Student(int a, String n){
		age=a;
		name=n;
		System.out.println("Name : "+ name);
		System.out.println("Age : "+ age);
	}
}
class Demo{
	public static void main(String[]args){
		Student s1=new Student(20,"A");
		Student s2=new Student(20,"B");
	}
}