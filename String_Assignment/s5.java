class Demo{
	public static void main(String[]args){
		String s="Java";
		String s1="";
		for(int i=s.length()-1; i>=0; i--){
			s1=s1+s.charAt(i);
		}
		System.out.println("Reverse of "+s+":"+s1);
		String s2=new String("Code");
		s1="";
		for(int i=s2.length()-1; i>=0; i--){
			s1=s1+s2.charAt(i);
		}
		System.out.println("Reverse of "+s2+":"+s1);

	}
}