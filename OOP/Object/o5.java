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
	}
}