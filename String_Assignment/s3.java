class Demo{
	public static void main(String[]args){
		String s2="Education";
		int count=0;
		String s=s2.toLowerCase();
		for(int i=0; i<s.length(); i++){
			if(s.charAt(i)=='a' || s.charAt(i)=='e' || s.charAt(i)=='i' || s.charAt(i)=='o' || s.charAt(i)=='u'){
				count++;
			}
		}
		System.out.println("Vowels of "+s2+":"+count);
		String s3=new String("rhythm");
		count=0;
		String s1=s3.toLowerCase();
		for(int i=0; i<s1.length(); i++){
			if(s1.charAt(i)=='a' || s1.charAt(i)=='e' || s1.charAt(i)=='i' || s1.charAt(i)=='o' || s1.charAt(i)=='u'){
				count++;
			}
		}
		System.out.println("Vowels of " + s3+":"+count);
	}
}
