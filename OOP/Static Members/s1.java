class Codex{
	int a=10;
	static void display(){
		System.out.println(this.a);
	}
        void data(){
		System.out.println(a);
	}

}



class Demo{
	public static void main(String[]args){
	Codex c1=new Codex();
	c1.display();
	c1.data();		
	}
}