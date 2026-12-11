class Demo{
	public static void main(String[]args){
		String s="Manu";
		String s1="Manu";
		String s2="Mrunali";
		String s3=new String("Snehal");
		String s4=new String("Snehal");
		System.out.println(System.identityHashCode(s)+":"+s);
		System.out.println(System.identityHashCode(s1)+":"+s1);
		System.out.println(System.identityHashCode(s2)+":"+s2);
		System.out.println(System.identityHashCode(s3)+":"+s3);
		System.out.println(System.identityHashCode(s4)+":"+s4);
	}
}
		