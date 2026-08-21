package javademo;

public class Methodseg {
	static void company1() {
		System.out.println("infosys");
			}
	void productname() {
		Methodseg name = new Methodseg();
		name.productname();
		System.out.println("product");
	}
	void productprice() {
		Methodseg price = new Methodseg();
		price.productprice();
		System.out.println("price");
		
	}
	public static void main(String[] args) {
		System.out.println("details");
		company1();
	

	}

}
