package com.techmasters.placement;

public class Fibinacciseries {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// set the series 
		int seq=10;
		int first=0,second=1;
		System.out.println("Fibonacci series upto "+ seq + "terms");
		for(int i=0; i<=seq;i++) {
			System.out.print(first + " ");	
			// 3+5 == 8 next;
			// first = 3
			// second = 5
			int next=first+second;// 0+1
			first=second;
			second=next;
		}
	}
}