package com.DSA;

public class factorial {
	public static int fact(int n) {
		
		//base cond
		if(n<=1) {
			return 1;
		}
		return n*fact(n-1); //recursive logic
	}
		
		/*int res=1;
		for(int i=2; i<=n;i++) {
			res= res*i;
		}
		return res;*/
	
	public static void main(String[] args) {
		System.out.println(fact(5));
	}

}