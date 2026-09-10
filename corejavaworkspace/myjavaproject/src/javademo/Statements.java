package javademo;

import java.util.Scanner;

public class Statements {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter temp :");
	    int temp = sc.nextInt();
	    if (temp < 10) {
	    	System.out.println("cool");
	    }else if(temp <20) {
	    	System.out.println("cold");
	    }else if(temp <30) {
	    	System.out.println("warm");
	    }else if(temp <40) {
	    	System.out.println("hot");
	    }
	    else {
	    	System.out.println("incorrrect");
	    }
	}

}
