package com.arthi.javapractice.arrays;

public class Reverse_array {
   public static void main(String[]args) {
	   System.out.println("enter number of element");
	   int[] arr= {1,2,3,4,5};
	   int size=arr.length;
	   int temp;
	   for(int i=0;i<size/2;i++) {
           	temp=arr[i];
           	arr[i]=arr[size-1-i];
           	arr[size-1-i]=temp;
	   }
	  for(int x:arr) {
	   System.out.print(x);
	  }
   }
}
