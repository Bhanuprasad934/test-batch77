package javademo2;

public class Constructors {
	int no;
	String Name;
	
	Constructors(){
		System.out.println("non arg constructor ");
		no =100;
		Name ="vin";
	}
	
	Constructors(int no, String Name){
		System.out.println("paramterized constructor");
		
		this. no = no;
		this. Name = Name;
		
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		Constructors c = new Constructors(); 
		c.stdinfo();
		Constructors c1 = new Constructors(101,"bhanu"); 
		c1.stdinfo();
		
		
	}
		
	void stdinfo() { 
		
		
		System.out.println("no :" +no);
		System.out.println("deatils:"+Name); 
	}
	

}
