package javademo2;

public class task3 {
	String customerName;
	double loanAmount;
	float intrestRate;
	int loantenure;
	
	double calculateInterst(double loanAmount,float intrestRate) {
		double SI = loanAmount*intrestRate*loantenure/100;
		return SI;
	}
    
	double Totalamount(double SI) {
		double total = loanAmount + SI;
		return total;
	}
	
	double emi(int loantenure,double total) {
	double	months = loantenure*12;
    return total/ months;
	}
	
	void summary(double SI, double total, double emi) {
		System.out.println("******summary**********");
		System.out.println("name of customer :" +customerName);
		System.out.println("loanAmount :" +loanAmount);
		System.out.println("intrest rete is " +intrestRate);
		System.out.println("simple intrest is " +SI);
		System.out.println("total amount to be paid :" +total);
		System.out.println("emi is "+emi);
		System.out.println("------");
		}
	

	public static void main(String[] args) {
		task3 c1 = new task3();
		
		
		c1.customerName="Bhanu";
		c1.loanAmount=100000;
		c1.intrestRate=7;
		c1.loantenure=2;
		double SI=c1.calculateInterst(c1.loanAmount, c1.intrestRate);
		double total =c1.Totalamount(c1.Totalamount(SI));
		double emi =c1.emi(c1.loantenure,total);
		c1.summary(SI, total, emi);
		
		task3 c2 = new task3();
		c2.customerName="vin";
		c2.loanAmount=500000;
		c2.intrestRate=7;
		c2.loantenure=2;
		double SI1=c2.calculateInterst(c2.loanAmount, c2.intrestRate);
		double total1 =c2.Totalamount(c2.Totalamount(SI1));
		double emi1 =c1.emi(c2.loantenure,total1);
		c2.summary(SI1, total1, emi1);

	}

}
