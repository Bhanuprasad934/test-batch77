package javademo2;
import java.util.Scanner;
public class LoanManagement {
	String customerName;
	double loanAmount;
	float intrestRate;
	int loantenure;
    
	
	double calculateIntrest() {

		 double SI = loanAmount*intrestRate*loantenure/100;
		 System.out.println("simple intrest is:" +SI);
		 return SI;
		}
	
	void TotalAmount() {
		
		double intrest =calculateIntrest();
		double total = loanAmount+intrest;
		System.out.println("total amount:" +total);
		
	}
	
	double MonthlyEMI() {
		
		double intrest =calculateIntrest();
		double total = loanAmount +intrest;
		double months= loantenure *12;
		double emi = total/months; 
		System.out.println("emi to be payed:" +emi);
		System.out.println("********************");
		return emi;
		
        		
	}
	
	void displaySummary(){
		System.out.println("summary");
		System.out.println("customer name :" +customerName);
		System.out.println("Loan amount :" +loanAmount);
		System.out.println("------------------------------");
		
		TotalAmount();
		MonthlyEMI();
		
	}
	public static void main(String[] args) {
	
		LoanManagement L1 = new LoanManagement();
		LoanManagement L2 = new LoanManagement();
		
		L1.customerName= "BHanu";
		L1.loanAmount=100000;
		L1.intrestRate=8;
		L1.loantenure=2;
		L1.displaySummary();
		
		
		
		
		L2.customerName= "Raju";
		L2.loanAmount=2500000;
		L2.intrestRate=8;
		L2.loantenure=1;
		L2.displaySummary();
		


	}

}
