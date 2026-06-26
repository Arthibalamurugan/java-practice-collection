package com.arthi.javapractice.arrays;

public class Max_min {
	public static void element(int [] arr) {
		int min=arr[0];
		int max=arr[0];
		for(int i=1;i<arr.length;i++) {
			if(arr[i]<min){
				min=arr[i];
			}
			if(arr[i]>max) {
				max=arr[i];
			}
		}
		System.out.println(min);
		System.out.println(max);
	}
   public static void main(String[]args) {
	   int[] arr= {3,5,10,2,14,11};
	   element(arr);
   }
}
