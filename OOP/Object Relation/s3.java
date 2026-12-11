class Company{
	String name;
	String location;
	Company(String name, String location){
		this.name=name;
		this.location=location;
	}
}
class Employee{
	String name;
	int age;
	Employee(String name, int age){
		this.name=name;
		this.age=age;
	}
	void display(Company comp){
		System.out.println(name+" : "+comp.name+"\n"+comp.location);
	}
}
class Demo{
	public static void main(String[]args){
		Company c1=new Company("TCS","Banglore");
		Employee e1=new Employee("Snehal",22);
		e1.display(c1);
	}
}