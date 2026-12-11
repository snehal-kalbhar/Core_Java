class Demo{
	public static void main(String[]args){
		System.out.println("In Demo Main");
		Codex c=new Codex();
		c.fun();
		Codex.gun();
		c.gun();			
	}
}

class Codex{
	void fun(){
		System.out.println("Fun");
	}
	static void gun(){
		System.out.println("In gun");
	}
}

