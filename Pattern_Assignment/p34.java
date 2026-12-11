class Demo{
	public static void main(String[]args){
		int n=5, star=0;
		for(int i=1; i<=n; i++){
			if(i%2==1){
		         	star=1;
			}else{
			        star=2;
			}
			for(int j=1; j<=star; j++){
				System.out.print("*");
			}
			System.out.println();				
		}
	}
}