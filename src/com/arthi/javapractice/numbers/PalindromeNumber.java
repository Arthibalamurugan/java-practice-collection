package com.arthi.javapractice.numbers;
import java.util.*;
public class PalindromeNumber {
     public static void main(String[]args) {
    	 Scanner scan = new Scanner(System.in);
    	 int num = scan.nextInt();
    	 int og=num;
    	 int rev=0;
    	 while(num!=0) {
    		 int digit=num%10;
    		 rev=rev*10+digit;
    		 num=num/10;
    	 }
    	 if(og==rev) {
    		 System.out.println("Palindrome");
    	 }else {
    		 System.out.println("not Palindrome");
    	 }
     }
}
