package javademo;

import java.util.Scanner;

public class BMI {

	public static void main(String[] args) {
		System.out.println("BMI Calculator");
		System.out.println("enter weight");
		Scanner sc =new Scanner(System.in);
		
		int weight = sc.nextInt();
		System.out.println("enter heigt");
		double height = sc.nextDouble();
		double Bmi = weight/((height*height));
		System.out.println("yur Bmi :" +Bmi);
		if (Bmi <= 18.5) {
			System.out.println("under weight");
		}else if (Bmi <= 24.9) {
			System.out.println("Normal");
		}else if (Bmi <= 30) {
			System.out.println("over weight");
		}else {
			System.out.println("obese");
		}
		

	}

}
