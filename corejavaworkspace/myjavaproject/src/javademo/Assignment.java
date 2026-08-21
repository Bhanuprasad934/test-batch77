package javademo;

public class Assignment {

	   
	    void printName() {
	        System.out.println("method started " );
	    }

	    // 2nd Instance Method
	    void printRollNo() {
	        System.out.println("java" );
	    }

	    // 3rd Instance Method
	    void printBranch() {
	        System.out.println("vcube  ");
	    }

	    // 4th Instance Method
	    void printCGPA() {
	        System.out.println("method ended ");
	    }

	    // Static block runs automatically when class is loaded
	    // We create object here, not in main or at class level
	    static {
	        new Assignment().printName();
	        new Assignment().printRollNo();
	        new Assignment().printBranch();
	        new Assignment().printCGPA();
	    }

	    // Main method - empty, no object created here
	    public static void main(String[] args) {
	        // Nothing to do here
	    }
	
}
