class Demo{
	public static void main(String[]args){
		String s="Java DSA Course";
		String sp="";
		for(int i=0; i<s.length(); i++){
			if(s.charAt(i)!=' '){
				sp=sp+s.charAt(i);
			}
		}
		System.out.println(sp);
	}
}