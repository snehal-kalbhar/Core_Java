class Demo{
	public static void main(String[]args){
		String s="aaabbccc";
		int freq[]=new int[26];
		for(int i=0; i<s.length(); i++){
			int ch=s.charAt(i);
			freq[ch-97]++;
		}
		String s2="";
		for(int i=0; i<freq.length; i++){
                 if(freq[i]>0){
                   char c=(char)(97+i);
                    s2=s2+c+freq[i];
                   }
			
		}
		System.out.println(s2);
	}
}