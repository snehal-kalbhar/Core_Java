class Demo{
	public static void main(String[]args){
		String s="Java is Programming Language";
		String[] arr=s.split(" ");
		int max=arr[0].length();
		int index=0;
		for(int i=0; i<arr.length; i++){
			if(arr[i].length()>max){
				max=arr[i].length();	
				index=i;
			}
		}
		System.out.println("Largest World:"+arr[index]+"  Size:"+max);
	}
}