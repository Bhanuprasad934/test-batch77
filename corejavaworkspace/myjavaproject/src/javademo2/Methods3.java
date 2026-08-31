package javademo2;
import java.util.Scanner;

public class Methods3 {
    double areaofsquare(double side) {
    	return side*side;
    	
    }
    
    int araeofrectangle(int length, int breadth) {
		return breadth*length;
    	
    }
    
	 void main() {
		Scanner sc = new Scanner(System.in);
		
		 
		System.out.println("enter side");
		double side = sc.nextDouble();
		
		 double area=areaofsquare(side);
		 System.out.println("square:" +area);
		 
		 
		 //rectangle
		 System.out.println("enter length and breadth:");
		 int length = sc.nextInt();
		 int breadth = sc.nextInt();
		  
		 int arearect= araeofrectangle(length,breadth);
		 System.out.println("arae of rectangle:" +arearect);
		 sc.close();
		}

}
