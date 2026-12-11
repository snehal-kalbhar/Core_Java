class Demo{
	public static void main(String[]args){
		int n=5;
		int left=n;
		int right=n;
		for(int i=1; i<=n; i++){
			int count=0;
			for(int j=1; j<=right; j++){
				if(j<left){
					System.out.print(" ");
				}else if((i+j)%2==0){
					if(j<=n){
						System.out.print(++count);

					}else{
						System.out.print(--count);
					}
				}else{
					System.out.print(" ");
				}
				if(i%2==0 && j==n){
					count++;
				}
			}
			System.out.println("");
			left--;
			right++;
		}
	}
}