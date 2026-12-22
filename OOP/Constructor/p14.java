class Student{
	int rollNo;
	String name;
	Student(int rollNo,String name){
		this.rollNo=rollNo;
		this.name=name;
		System.out.println(this);
	}
	void display(){
		System.out.println(rollNo+" : "+name );
	}
}
class Demo{
	public static void main(String[]args){
		Student s1=new Student(1,"A");
		s1.display();
	}
}