class Demo{
	public static void main(String[]args){
		String  s="xyz01ab34y5";
		int count=0;
		for(int i=0; i<s.length(); i++){
			if(s.charAt(i)>='0' && s.charAt(i)<='9'){
				count++;
			}
		}
		System.out.println(count);
	}
}