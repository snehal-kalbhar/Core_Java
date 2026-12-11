class Demo{
	public static void main(String[]args){
		int n=5;
		int count=1;
		for(int i=n; i>0; i--){
			for(int j=1; j<=n; j++){
				if(i==n || j==n){
					System.out.print(" ");
				}
				System.out.print(count+" ");
				if(j==n){
					count=count+(2*i)+1;
				}else if(i<n && i>1 && j==n-1){
					count-=13;
				}else if(i>1 && i<=(n/2)+1 && j==1){
					count+=9;
				}else if(i==(n/2)+1 && j==(n/2)+1){
					count-=(n);
				}else if(i==1 || (i==2 && j>=i)){
					count--;
				}else{
					count++;
				}
			}
			System.out.println();
		}
	}
}