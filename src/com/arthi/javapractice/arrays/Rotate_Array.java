package com.arthi.javapractice.arrays;

public class Rotate_Array {
	 public static void Rotate_right(int[]arr,int k) {
		 int n=arr.length;
		 k=k%n;
		 rotate(arr,0,n-k-1);
		 rotate(arr,n-k,n-1);
		 rotate(arr,0,n-1);
		 }
	 public static void Rotate_left(int[]arr,int k) {
		 int n=arr.length;
		 k=k%n;
		 rotate(arr,0,k-1);
		 rotate(arr,k,n-1);
		 rotate(arr,0,n-1);
		 
	 }
	
	private static void rotate(int[] arr,int start,int end) {
		while(start < end) {
			int temp = arr[start];
			arr[start]=arr[end];
			arr[end]=temp;
			start++;
			end--;	
		}
	}
   public static void main(String[]args) {
	   int[] arr= {1,2,3,4,5,6};
	  // Rotate_right(arr,2);
	   Rotate_left(arr,2);
	   for(int x:arr) {
			System.out.print(x);
		}
   }
}
