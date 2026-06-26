package com.arthi.javapractice.patterns;
import java.util.*;
public class HollowTrianglePattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
         Scanner sc= new Scanner(System.in);
         int n=sc.nextInt();
         for(int i=1;i<n;i++) {
        	 for(int j=i;j<n;j++) {
        		 System.out.print(" ");
        	 }
        	 if(i==1) {
        	 System.out.print("*");
        	 }else {
        		 System.out.print("*");
        	 for(int j=1;j<=((i*2)-3);j++){
                 System.out.print(" ");
            	 }
            	 System.out.print("*");     
    	}
        	 System.out.println();
         }
         for(int j=1;j<=(n*2)-1;j++) {
        	 System.out.print("*");
         }
         }
         
}
