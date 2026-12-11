class Demo{
	public static void main(String[]args){
		int a[] = {10,20,30,40};
		int target=50;
		int count=0;
		for(int i=0; i<a.length; i++){
			if(a[i]==target){
				System.out.println("Found");
				break;
			}else{
				count++;
			}
		}
		if(count==a.length){
			System.out.println("Not Found");
		}
	}
}
