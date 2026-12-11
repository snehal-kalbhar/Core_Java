class Demo{
	public static void main(String[]args){
		String s1="ABCD";
		String s2="ACBD";
		boolean is_rotate=false;
		for(int i=0; i<s1.length(); i++){
			is_rotate=false;
			for(int j=0; j<s2.length(); j++){
				if(s1.charAt(i)==s2.charAt(j)){
					if(i<s1.length()-1){
						if(j==s2.length()-1){
							if(s2.charAt(0)==s1.charAt(i+1)){
								is_rotate=true;
								break;
							}else{
								break;
							}
						}else{
							if(s2.charAt(j+1)==s1.charAt(i+1)){
								is_rotate=true;
								break;
							}else{
								break;
							}

						}
					}else{
						if(s1.charAt(0)==s2.charAt(j+1)){
							is_rotate=true;
							break;
						}else{
							break;
						}

					}
				}
			}
			if(!is_rotate){
				break;
			}
		}
		if(is_rotate){
			System.out.println("true");
		}else{
			System.out.println("false");

		}


	}
}