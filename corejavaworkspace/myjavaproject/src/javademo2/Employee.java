package javademo2;

public class Employee {
	int id;
	String name;
	int sal;
	
	Employee(int id,String name,int sal){
		
		this.id =id;
		this.name=name;
		this.sal=sal;
		System.out.println("3 arg cons");
	}
	
	Employee(int id,String name){
		 this (id,name,300);
		 System.out.println("2 arg");
	}
	Employee(int id){
	    this (id,"bha");
		System.out.println("1 arg cons");
	}
	void display() {
		System.out.println("id:" +id+ ",name:" +name+ ",sal:" +sal);
	}

	public static void main(String[] args) {
		System.out.println("Start");
		Employee e1 = new Employee(101,"bhanu",500);
		e1.display();
		
		Employee e2 = new Employee(102,"vin");
		e2.display();
		
		Employee e3 = new Employee(103);
		e3.display();

	}

}
