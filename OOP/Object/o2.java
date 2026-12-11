class Demo{
	public static void main(String[]args){
		Codex c=new Codex();
		c.num=20;
		System.out.println(c.num);
		c.fun();
		Codex c1=new Codex();
		System.out.println(c1.num);
	}
}

class Codex{
	int num=10;
	void fun(){
		System.out.println("In fun");
	}
	
}