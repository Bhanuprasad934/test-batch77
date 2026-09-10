import java.util.Scanner;
import java.time.*;

public class Todolist {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter time :");
        double Time =sc.nextDouble();
        
        if(Time >= 5 && Time <=6){
        	System.out.println("Moring"); 
        }else if(Time>=7 && Time<=8) {
        	System.out.println("Breakfast");
        }else if(Time >= 9 && Time <=11) {
        	System.out.println("study");
        }
	}

}
