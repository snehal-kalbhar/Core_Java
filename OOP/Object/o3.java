class Demo{
	public static void main(String[]args){
		Student s1=new Student();
		s1.name="Sai";
		s1.age=45;
		s1.clg="KBP";
		s1.display();
		Student s2=new Student();
		s2.age=20;
		s2.name="Sanku";
		s2.prn=182;
		s2.display();
	
	}
}

class Student{
	String name;
	int age;
	int prn;
	String clg;
	void display(){
		System.out.println("Name :"+name);
		System.out.println("Age :"+age);
		System.out.println("PRN :"+prn);
		System.out.println("College: "+clg);
	}
}