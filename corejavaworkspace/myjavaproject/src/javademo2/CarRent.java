package javademo2;

public class CarRent {
     
	String Companyname ="janata carage" ;
	int rent = 1500;
	int insurence = 500;

	
	
	void comanyname() {
		System.out.println("welcome to car rentals " +Companyname);
	}
	
	void perday() {
		int day =2; ;
		rent =rent*day;
		System.out.println("charde for total days:" +rent);
	}
	
	void baserent() {
		System.out.println("rent :" +rent);
	}
	void insurence() {
		System.out.println("insurence is "+insurence);
	}
	void total() {
		rent = rent+insurence;
		System.out.println("total rent :" +rent);
	}
	
	public static void main(String[] args) {
		CarRent c1= new CarRent();
		
		c1.comanyname();
		c1.baserent();
		c1.perday();
		c1.insurence();
		c1.total();
		

	}

}
