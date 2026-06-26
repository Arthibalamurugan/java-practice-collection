package com.arthi.javapractice.arrays;
import java.util.*;

public class ArrayDuplicate {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter size of a array");
		int n=sc.nextInt();
		int[] arr= new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		ArrayList<Integer> listarray=findDuplicates(arr);
		System.out.print(listarray);
		
	}
		
	public static ArrayList<Integer> findDuplicates(int[] arr) {
        ArrayList<Integer> list = new ArrayList<>();
        HashSet<Integer> added = new HashSet<>(); // ✅ to avoid adding same duplicate twice

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j] && !added.contains(arr[i])) {
                    list.add(arr[i]);
                    added.add(arr[i]); // ✅ mark as added
                }
            }
        }
        return list;
    }


	
}
