package com.arthi.javapractice.sorting;
import java.util.*;
public class Bubble_Sort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] arr = {3,4,1,2,5};
		int n = arr.length;
		for(int i=0;i<n;i++) {
			for(int j=0;j<n-i-1;j++) {
				if(arr[j]>arr[j+1]) {
					int temp = arr[j];
					arr[j] = arr[j+1];
					arr[j+1] = temp;
				}
			}
		}
		System.out.println(Arrays.toString(arr));

	}

}
