package com.arthi.javapractice.patterns;
import java.util.*;
public class HalfDiamondPattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       Scanner sc=new Scanner(System.in);
       int n=sc.nextInt();
       int half=n/2;
       for(int i=1;i<=half;i++) {
    	   for(int j=i;j<=half;j++) {
    		   System.out.print("*");
    	   }
    	   for(int k=1;k<=(i*2)-2;k++) {
    		   System.out.print(" ");
    	   }
    	   for(int j=i;j<=half;j++) {
    		   System.out.print("*");
    	   }
    	   System.out.println();
       }
       for(int i=half;i>=1;i--) {
    	   for(int j=i;j<=half;j++) {
    		   System.out.print("*");
    	   }
    	   for(int k=1;k<=(i*2)-2;k++) {
    		   System.out.print(" ");
    	   }
    	   for(int j=i;j<=half;j++) {
    		   System.out.print("*");
    	   }
    	   System.out.println();
       }
	}

}
