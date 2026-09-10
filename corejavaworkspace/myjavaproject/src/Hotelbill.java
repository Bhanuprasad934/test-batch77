import java.util.Scanner;

public class Hotelbill {
    String roomtype;
    int days;
    int price;
    int cost;
    int foodcharges;
    int finalbill;
    
    Hotelbill(){
    	
    	System.out.println("no arg");
    }
    Hotelbill(String roomtype){
    	this("null",0);
    	
    }
    Hotelbill(String roomtype,int days){
    	this("null",0,0);
    	
    }
    Hotelbill(String roomtype,int days,int cost){
    	this("unknown",0,0,0);
    	this.cost=this.days*this.price;
    }
    Hotelbill(String roomtype,int days,int cost,int foodcharges){
    	this.foodcharges=foodcharges;
    	this.finalbill=this.cost+this.foodcharges;
    }
    
    void disaply() {
    	System.out.println("*****Hotel Bill*******");
    	System.out.println("Enter room type :" +roomtype);
    	System.out.println("Enter no of dats :" +days);
    	System.out.println("enter price :" +price);
    	System.out.println("cost : " +cost);
    	System.out.println("total :"+finalbill);
    	
    }
    
    
    
	public static void main(String[] args) {
		System.out.println("************");
		Hotelbill a =new Hotelbill();
		Scanner sc = new Scanner(System.in);
		
		System.out.println("enter room type : ");
		a.roomtype=sc.nextLine();
		System.out.println("enter days :" );
		a.days=sc.nextInt();
		System.out.println("enter price :");
		a.price=sc.nextInt();
		System.out.println("food price " );
		a.foodcharges=sc.nextInt();
		a.cost=a.days*a.price;
		a.finalbill=a.cost+a.foodcharges;
		
		a.disaply();
		
			}

}
