package javademo;
import java.math.*;

public class Task {

    
	public static void main(String[] args) {
		String s = "naman";
		String rev = new StringBuilder(s).reverse().toString();
		 System.out.println(rev);
		
		if (s.equals(rev)){
			System.out.println("palindrome");
		}
		else {
			System.out.println("not a palindrome");
		}
		int a = 5;
		int b = 3;
		int temp =0;
		
		temp = a;
		a= b;
		b = temp;
		
		System.out.println("swap a:"+a );
		System.out.println("swap b:"+b);
		
		
		int num = 5;
		
		int fact =1;
		
		for (int i =1; i<= num;i++) {
			fact =fact * i;
			
		}
		System.out.println("given number:" +num);
		System.out.println("factorial:"+fact);
		
		
		

	}

}
