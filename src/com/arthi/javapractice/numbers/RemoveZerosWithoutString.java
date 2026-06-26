package com.arthi.javapractice.numbers;

public class RemoveZerosWithoutString {
	public static void main(String[]args) {
		int n =1020;
		int result=0;
		while(n!=0) {
			int digit=n%10;
			if(digit!=0) {
				result =result*10+digit;
			}
			n=n/10;
		}
		int finalres=0;
		while(result!=0) {
			finalres=finalres*10+(result%10);
			result=result/10;
		}
		System.out.println(finalres);
	}

}
