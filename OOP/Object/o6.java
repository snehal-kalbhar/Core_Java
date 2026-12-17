class Codex{
	int num=10;
	void fun(){
		System.out.println("In fun : "+num);
	}
}

class Demo{
	public static void main(String[]args){
		Codex c1=new Codex();
		c1.num=50;
		c1.fun();
		Codex c2=new Codex();
		c2.num=100;
		c2.fun();
	}
}