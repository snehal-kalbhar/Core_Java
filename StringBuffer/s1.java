class Demo{
	public static void main(String[]args){
		StringBuffer sb=new StringBuffer(1);
		StringBuffer sb1=new StringBuffer(1);
		System.out.println(sb + "  " + System.identityHashCode(sb));
		System.out.println(sb1 + "  " + System.identityHashCode(sb1));
		boolean result=sb.equals(sb1);
		System.out.println(result);
		System.out.println(sb==(sb1));
		StringBuffer a=new StringBuffer(System.identityHashCode(sb));
		StringBuffer a1=new StringBuffer(System.identityHashCode(sb1));
		System.out.println(a.equals(a1));

		sb=sb.append(" KATE");
		sb1=sb1.append(" kate");
		result=sb.equals(sb1);
		System.out.println(sb + "  " + System.identityHashCode(sb));
		System.out.println(sb1 + "  " + System.identityHashCode(sb1));
		System.out.println(result);
		System.out.println(sb==(sb1));
		
		
	}
}