class Demo{
	public static void main(String[]args){
		String s="Mrunali";
		String s1="Mrunali";
		String s2="Manu";
		String s3=new String("Mrunali");
		String s4=new String("Mrunali");
		String s5=new String("manu");
		boolean bool=s.equals(s3);
		System.out.println(s.equals(s1));
		System.out.println(s.equals(s2));
		System.out.println(s3.equals(s4));
		System.out.println(s3.equals(s5));
		System.out.println(s.equals(s5));
		System.out.println(bool);

	}
}
		