package com.arthi.javapractice.searching;
import java.util.*;
public class Lower_Bound {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
	     int n=sc.nextInt();
	     int target = sc.nextInt();
	     int[]arr= new int[n];
	     for(int i=0;i<n;i++) {
	    	 arr[i]=sc.nextInt();
	     }
       int result = lower_bound(arr,target);
       System.out.println(result);
	}
	
	public static int lower_bound(int[] arr, int target) {
		int start=0;
		int end=arr.length-1;
		int ans=arr.length;
		
		while(start<=end) {
		  int mid= start+(end-start)/2;
		  if(arr[mid]>=target) {
			  ans = mid;
			  end = mid-1;
		  }else {
			  start = mid+1;
		  }
		}
		return ans;
	}

}
