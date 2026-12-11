class Company{
	String name;
	String loc;
	Company(String name, String loc){
	this.name=name;
	this.loc=loc;
	System.out.println("In Company");
	}
}
class Employee{
	String name;
	int age;
	Employee(String name, int age){
		this.name=name;
		this.age=age;
		System.out.println("In Emp");
	}
	void display(){
		Company c1=new Company("TCS","Banglore");
		System.out.println(name+" : "+c1.name);
		System.out.println("Location : "+c1.loc);
		System.out.println("In Display");

	}
}
class Demo{
	public static void main(String[]args){
		Employee e1=new Employee("Sakshi",20);
		e1.display();
		e1.display();

	}
}