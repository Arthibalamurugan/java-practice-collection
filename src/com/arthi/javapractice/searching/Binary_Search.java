package com.arthi.javapractice.searching;
import java.util.*;

public class Binary_Search {
     public static void main(String[] args) {
    	 Scanner sc = new Scanner(System.in);
    	 int n = sc.nextInt();
    	 int target = sc.nextInt();
    	 int[] arr = new int[n];
    	 for(int i=0;i<n;i++) {
    		 arr[i] = sc.nextInt();
    	 }
    	 Arrays.sort(arr);
    	 System.out.println(Arrays.toString(arr));
    	 int start = 0 ,end=arr.length-1;
    	 while(start<=end) {
    		 int mid = start+(end-start)/2;
    		 if(arr[mid]==target) {
    			 System.out.println("Target Found:"+mid);
    			 return;
    		 }
    		 else if(arr[mid]<target) {
    			 start = mid+1; 
    		 }
    		 else {
    			 end = mid-1;
    		 }
    	 }
    	 System.out.println("Target Not found");
     }
     
}
