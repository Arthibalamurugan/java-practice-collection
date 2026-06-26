package com.arthi.javapractice.arrays;

public class Reverse_without_temp {
	public static void reverse(int [] arr) {
		int size=arr.length;
		for(int i=0;i<size/2;i++) {
				arr[i]=arr[i]^arr[size-1-i];
				arr[size-1-i]=arr[i]^arr[size-1-i];
				arr[i]=arr[i]^arr[size-1-i];
			
		}
	}
 public static void main(String[]args) {
	 int [] arr= {1,2,3,4,5};
	 reverse(arr);
	 for(int x:arr) {
		 System.out.print(x);
	 }
 }
}
