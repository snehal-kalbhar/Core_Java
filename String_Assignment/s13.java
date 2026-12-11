class Demo{
	public static void main(String[]args){
		String s="programming";
		s=s.toLowerCase();
		int freq[]=new int[26];
		for(int i=0; i<s.length(); i++){
			int ch=s.charAt(i)-97;
			freq[ch]++;
		}
		for(int i=0; i<freq.length; i++){
			if(freq[i]>1){
				char ch=(char)(i+97);
				System.out.println(ch+":"+freq[i]);
			}
		}
	}
}
	