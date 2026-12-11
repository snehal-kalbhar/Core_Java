class Demo{
	public static void main(String[]args){
		int n=8;
		int star=0;
		int next_star=0;
		for(int i=0; i<2*n; i++){
			if(i<n){
				star=i;
				next_star=(2*n)-1-i;
			}else{
				star=(2*n)-2-i;
				next_star=i+1;
			}
			for(int j=0; j<(2*n); j++){
				if(j<=star || j>=next_star){
					System.out.print("*");
				}else{
					System.out.print(" ");
				}
			}
			System.out.println();
        	}
	}
}

