package com.arthi.javapractice.searching;
import java.util.Scanner;
public class Last_Occurrence {
     public static void main(String[]args) {
    	 Scanner sc = new Scanner(System.in);
    	 int n=sc.nextInt();
    	 int target=sc.nextInt();
    	 int[] arr = new int[n];
    	 
    	 for(int i=0;i<n;i++) {
    		arr[i]=sc.nextInt(); 
    	 }
    	 int result = last_Occurrence(arr,target);
    	  if(result==-1) {
    		  System.out.println("Targrt not found");
    	  }else {
    		  System.out.println("Last Occurrence:"+result);
    	  }
     }
     
     public static int last_Occurrence(int[] arr,int target) {
    	 int start =0;
    	 int end= arr.length-1;
    	 int ans=-1;
    	 while(start<=end) {
    		int mid=start+(end-start)/2;
    		if(arr[mid]==target) {
    			ans=mid;
    			start=mid+1;
    		}else if(arr[mid]>target) {
    			end=mid-1;
    		}else {
    			start=mid+1;
    		}
    	 }
    	 return ans;
     }
}
