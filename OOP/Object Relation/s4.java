class Company{
	String name;
	String loc;
	Company(String name, String loc){
		this.name=name;
		this.loc=loc;
	}
}
class Employee{
	String name;
	int age;
	Company comp;
	Employee(String name, int age, Company comp){
		this.name=name;
		this.age=age;
		this.comp=comp;	
	}
	void display(){
		System.out.println(name+" : " +comp.name+"\n"+comp.loc);
	}
}
class Demo{
	public static void main(String[]args){
		Company c1=new Company("TCS","Pune");
		Employee e1=new Employee("Sakshi",22,c1);
		e1.display();
	}	
}