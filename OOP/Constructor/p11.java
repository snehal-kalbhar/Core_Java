class Student{
	int rollNo;
	String name;
	Student(int rollNo){
		rollNo=rollNo;
	}
	void display(){
		System.out.println(rollNo+" : "+name );
	}
}
class Demo{
	public static void main(String[]args){
		Student s1=new Student(1);
		s1.display();
	}
}