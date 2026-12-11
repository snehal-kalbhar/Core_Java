class Demo{
	public static void main(String[]args){
		String s="JaVa";
		int count=0;
		for(int i=0; i<s.length(); i++){
			if(s.charAt(i)>=65 && s.charAt(i)<=90){
				count++;
			}
		}
		System.out.println("UpperCase of "+s+":"+count);
		String s1=new String("JAVa");
		count=0;
		for(int i=0; i<s1.length(); i++){
			if(s1.charAt(i)>=65 && s1.charAt(i)<=90){
				count++;
			}
		}
		System.out.println("UpperCase of "+s1+":"+count);
	}
}