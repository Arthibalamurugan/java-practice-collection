package com.arthi.javapractice.searching;
import java.util.*;

public class Count_Occurrences {
      public static void main(String[]args) {
    	  Scanner sc = new Scanner(System.in);
    	  int n = sc.nextInt();
    	  int target = sc.nextInt();
    	  int[] arr = new int[n];
    	  for(int i=0;i<n;i++) {
    		  arr[i]=sc.nextInt();
    	  }
    	  int first = First_Occurrence.first_Occurrence(arr, target);
    	  int last = Last_Occurrence.last_Occurrence(arr,target);
    	  
    	  
    	  if (first == -1) {
    		    System.out.println(target + " count = 0");
    		} else {
    		    int count = last - first + 1;
    		    System.out.println(target + " count = " + count);
    		}
    	  
      }
}
