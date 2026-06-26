package com.arthi.javapractice.strings;

public class CountVowels {
	public static void count(String str) {
		int vowels = 0;
		str = str.toLowerCase();
		char[] ch = str.toCharArray();
		for(int i=0;i<ch.length;i++) {
			if(ch[i]=='a'||ch[i]=='e'||ch[i]=='i'||ch[i]=='o'||ch[i]=='u') {
				vowels++;
			}
		}
		System.out.print(vowels);
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "malayalam";
		count(str);
		

	}

}
