class Demo{
	public static void main(String[]args){
		String s="education";
		s=s.toLowerCase();
		int count=0;
		for(int i=0; i<s.length(); i++){
			int ch=s.charAt(i);
			if(ch>=97 && ch<=122){
				if(ch != 'a' && ch!='e' && ch!='i' && ch!='o' && ch!='u'){
					count++;
				}
			}
		}
		System.out.println("Number of Consonants : "+count);
	}
}