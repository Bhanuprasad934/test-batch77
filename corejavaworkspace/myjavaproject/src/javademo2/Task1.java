package javademo2;

public class Task1 {
	static String BankName ;
	int AccountNo ; //= 1234313;
	double balance;
	void deposit(double amount) {
		System.out.println("Deposit amount :" +amount);
		
		 balance = balance+ amount;
		 System.out.println("balance :"+balance);
		 
	}
	
	void withdraw(double amount) {
		System.out.println("withdraw amount: " +amount);
		balance = balance  - amount;
		System.out.println("balance: "+balance);
		System.out.println("----------------");
	}
	
	void checkBalance() {
		System.out.println("Balance enqiry: 10500");
	}
     public static void main(String[] args) {
    	 System.out.println("Main method started");
    	 Task1 atm = new Task1();
    	 Task1 atm2 = new Task1();
    	 BankName ="SBI";
    	 
    	 System.out.println("bank name:" +BankName);
    	 
    	 atm.checkBalance();
    	 atm.balance =10000;
    	 atm.AccountNo =23234;
    	 atm.deposit(500);
    	 atm.withdraw(600);
    	 ;
    	 Task1.BankName ="SBI";
    	 
    	 System.out.println("atm2");
    	  
    	 atm2.checkBalance();
    	 atm2.balance = 200000;
    	 atm2.AccountNo =432323;
    	 atm2.deposit(1000);
    	 atm2.withdraw(1200);
    	 
    	 System.out.println("method ended");

	}

}
