class Demo{
	public static void main(String[]args){
		int n=5;
		int space=0;
		int loop=0;
		for(int i=0; i<(2*n)-1; i++){
			if(i<n){
				space=n-1-i;
				loop=n+i;
			}else{
				space=i-n+1;
				loop--;
			}
			for(int j=0; j<loop; j++){
				if(j<space){
					System.out.print(" ");
				}else if(j==space || j==loop-1){
					System.out.print("*");
				}else{
					System.out.print(" ");
				}
			}
			System.out.println();
		}
	}
}