class Demo{
	public static void main(String[]args){
		String s="abc 123 xy hii java";
		s=s.toLowerCase();
		String[] arr=s.split(" ");
		for(int i=0; i<arr.length; i++){
			if(arr[i].charAt(0)>=97 && arr[i].charAt(0)<=122){
				System.out.print(arr[i]+" ");
			}
		}
	}
}
		