package com.techmasters.placement;

public class Factotialofnumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=5; // 120
		int factorial = 1;
		for(int i=1; i<=n;i++) {
			factorial=factorial*i; // 2*3 => 6 
		}
		System.out.println("factorial of : " + n + " is " + factorial);
	}

}
