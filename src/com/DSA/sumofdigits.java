package com.DSA;

public class sumofdigits {
	public static int sumofdigits(int n) {
		if(n==0) {
			return n;   //base cond                              
		}
		return n%10+sumofdigits(n/10);  //recursive logic
	}
	public static void main(String[] args) {
		System.out.println(sumofdigits(12));
	}

}

/* debudding:
  value         last digit(%)     remain(/)      sum
  1234           4                 123            4
  123            3                  12            4+3=7
  12             2                   1            4+3+7=9
  1              1                   0            4+3+7+1=10 */
