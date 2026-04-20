package arrayPractice;

import java.util.Scanner;

public class JavaPractice {

	public static void main(String[] args) {
    
		char ch;
		System.out.println("enter the character");
		Scanner r=new Scanner(System.in);
		ch=r.next().charAt(0);
		
		if(ch=='a'|| ch=='A'||ch=='i'||ch=='I'||ch=='e'||ch=='E'||ch=='o'||ch=='O'||ch=='u'||ch=='U') {
			System.out.println("Vowel");
		}
		else {
			System.out.println("Consonant");
		}
	}

}
