class Parent{
	int a=10;
	void gun(){
		System.out.println(a+" : In Parent Class");
	}
}
class Child extends Parent{
	int a=100;
	void fun(){
		a=50;
		System.out.println(a);
	}
	void display(){
		gun();
	}
}

class Demo{
	public static void main(String[]args){
		Child c1=new Child();
		c1.fun();
		c1.gun();
		c1.display();
		
	}
}