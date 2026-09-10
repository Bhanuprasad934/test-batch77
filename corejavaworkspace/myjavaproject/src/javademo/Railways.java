package javademo;

import java.util.Scanner;

public class Railways {
	String PName;
    int age;
    String source;
    String destination;
    Railways(){
    	System.out.println("no arg");
    }
    
    Railways(String PName,int age,String source,String destination){
    	System.out.println("parameter");
    	this.PName=PName;
    	this.age=age;
    	this.source=source;
    	this.destination=destination;
    }
    class Ticket extends Railways{
    	int NoOfTickets;
    	int price=500;
    	int total;
    	Ticket(){
    		System.out.println("no arg");	
    	}
    	Ticket(String PName,int age,String source,String destination,int NoOfTickets){
    		super(PName,age, source, destination);
    		this.NoOfTickets=NoOfTickets;
    		
    		
    	}
    	Ticket (String PName,String source,String destination,int NoOfTickets){
    		this(PName,NoOfTickets, source,destination, NoOfTickets);
    	}
    	void ticketdetails() {
    		total =NoOfTickets*price;
    		System.out.println("price " +price);
    		System.out.println("total :" +total);
    	}
    }
    void display() {
    	System.out.println("passanger name :" +PName);
    	System.out.println("age :" +age);
    	System.out.println("source :" +source);
    	System.out.println("destination :" +destination);
    	System.out.println("price :" ); 
    	
    }
    
    
	public static void main(String[] args) {
		System.out.println("welcom to indian Railways");
		Scanner sc = new Scanner(System.in);
		System.out.println("passanger name :");
		String PName = sc.nextLine();
		System.out.println("age :");
		int age = sc.nextInt();
		System.out.println("source :");
		String source = sc.nextLine();
		System.out.println("destination :");
		String destination = sc.nextLine();
		
		Railways p1 = new Railways();
		Railways p2 =new Railways();
		
		p2.display();
		
		
		
		}

	

}
