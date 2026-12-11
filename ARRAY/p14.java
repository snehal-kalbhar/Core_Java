class Demo{
	public static void main(String[]args){
		int a[] = {10,20,30,40};
		int target=50;
		boolean isFound=false;
		for(int i=0; i<a.length; i++){
			if(target==a[i]){
				isFound=true;
				break;	
			}
		}
		if(isFound){
			System.out.println("Found");
		}else{
			System.out.println("Not Found");
		}
	}
}
