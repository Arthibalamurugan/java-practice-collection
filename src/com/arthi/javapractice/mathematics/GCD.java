package com.arthi.javapractice.mathematics;

public class GCD {
       public static void main(String[] args) {
    	   int n =24;
    	   int m =100;
    	   int ans = 0;
    	   
    	   if(n%m==0||m%n==0) {
    		   ans = Math.min(m, n);
    	   }
    	   
    	   int min = Math.min(n, m);
    	   for(int i=1;i<min;i++) {
    		   if(n%i==0 && m%i==0){
    			   ans = i;
    		   }
    	   }
    	   System.out.println(ans);
       }
}
