class Demo{
	public static void main(String[]args){
		String s="Snehal";
		s.charAt(0)=s.charAt(4);
		String s1=new String("Manu");
		System.out.println("* Characters of "+s);
		for(int i=0; i<s.length(); i++){
			System.out.println(s.charAt(i));
		}
			
		System.out.println("* Characters of "+s1);
		for(int i=0; i<s1.length(); i++){
			System.out.println(s1.charAt(i));
		}
	}
}