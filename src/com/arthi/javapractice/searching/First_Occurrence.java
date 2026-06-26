package com.arthi.javapractice.searching;

import java.util.Scanner;

public class First_Occurrence {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		int n=sc.nextInt();
		int target = sc.nextInt();
		System.out.println("Enter a sorted array");
		int[] arr = new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		int result = first_Occurrence(arr, target);

		if(result == -1)
		    System.out.println("Target Not Found");
		else
		    System.out.println("First Occurrence: " + result);
		
	}
     public static int first_Occurrence(int[] arr, int target) {
    	 int start =0;
    	 int end=arr.length-1;
    	 int ans=-1;
    	 while(start<=end) {
    		 int mid = start + (end-start)/2;
    		 
    		 if(arr[mid]==target) {
    			 ans=mid;
    			 end=mid-1;
    		 } 
    		 else if(arr[mid]<target) {
    			 start=mid+1;
    		 }
    		 else {
    			 end=mid-1;
    		 }
    	 }
    	 return ans;
     }
}
