class Demo{
	public static void main(String[]args){
		String s="swiss";
		s=s.toLowerCase();
		int freq[]=new int[26];
		for(int i=0; i<s.length(); i++){
			int ch= s.charAt(i)-97;
			freq[ch]++;
		}
		char ch=s.charAt(0);
		int index=s.length()-1;
		for(int i=0; i<freq.length; i++){
			if(freq[i]==1 && s.indexOf((char)(i+97))<index){
				index=s.indexOf((char)(i+97));
				ch=(char)(i+97);	
			}
		}
		System.out.println("First non-repeated character of "+s+" : "+ch);	
	}
}


		
		