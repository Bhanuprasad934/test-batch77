package javademo;

public class Cpconstr {
	String Name;
	int age ;
	
	Cpconstr(String Name,int age ){
		this.Name=Name;
		this.age=age;
	}
	 Cpconstr(Cpconstr c1) {
       this.Name=c1.Name;
       this.age=c1.age;
	}
	void dispaly() {
		System.out.println("name :" +Name+ ",age :" +age);
	}

	public static void main(String[] args) {
		System.out.println("hai");
		Cpconstr c1 =new Cpconstr("bhanu", 22);
		Cpconstr c2 =new Cpconstr(c1);
		c1.dispaly();
		c2.dispaly();
		

	}

}
