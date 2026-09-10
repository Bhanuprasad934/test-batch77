package javademo2;

public class Bike {
	String name;
	int id;
	String loc;
	
	Bike(){
		System.out.println("no arg called");
	}
	
	Bike(String name,int id , String loc){
		System.out.println("parameterized constrructor");
		this.name=name;
		this.id=id;
		this.loc=loc;
	}
	

	public static void main(String[] args) {
		System.out.println("main method");
        Bike b1 =new  Bike();
        Bike b2 = new Bike("yezdi",350,"hyd");
        b2.displayinfo();
	}
    
	void displayinfo() {
		System.out.println("bike name : "+name);
		System.out.println("bike id : "+id);
		System.out.println("bike type : "+loc);
	}
}
