class Student{
	int age;
	String name;
	Student(){
		System.out.println("In Student Constructor :\n"+name+"\n"+age);
	}
}
class Demo{
	public static void main(String[]args){
		Student s1=new Student();
		Student s2=new Student();
	}
}