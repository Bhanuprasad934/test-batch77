import java.util.Scanner;

public class StGrade {

	public static void main(String[] args) {
		System.out.println("student percentage");
		Scanner sc =new Scanner (System.in);
		int Mark = sc.nextInt();
		if (Mark >=90) {
			
			
			System.out.println("grade A");
		}else if(Mark>=80) {
			System.out.println("garde B");
		}else if(Mark>=70) {
			System.out.println("grade C");
		}else if (Mark>=40) {
			System.out.println("grade D");
		}
		else {
			System.out.println("FAIL");
		}
	}

}
