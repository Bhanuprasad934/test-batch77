package javademo2;

import java.util.Scanner;

public class Bank {
	double balance = 100000;
	
	void balance() {
		System.out.println("balance:" +balance);
		
	}
	void deposit(double amount1) {
		balance = balance+amount1;
		balance();
		
		
	}
	void withdraw(double amount) {
		balance = balance-amount;
		balance();
		
		}
	void main() {
		Scanner sc = new Scanner(System.in);
		System.out.println("method started");
		balance();
		double amount1 = sc.nextDouble();
		deposit(amount1);
		balance();
		System.out.println("enter amount to deposit:" +amount1);
		double amount = sc.nextDouble();
		withdraw(amount);
		System.out.println("enetr amount to withdraw:" +amount);
	
	}
	
	}
