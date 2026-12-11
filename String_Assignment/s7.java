class Demo{
	public static void main(String[]args){
		String s="JaVa";
		String tog="";
		for(int i=0; i<s.length(); i++){
			int ch=	s.charAt(i);
			if(ch>=65 && ch<=90){
				tog=tog+(char)(ch+32);
			}
			if(s.charAt(i)>=97 && s.charAt(i)<='z'){
				tog=tog+(char)(ch-32);
			}
		}
		System.out.println(tog);
	}
}

