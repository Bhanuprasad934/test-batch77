
public class Object1 {
	static void method1() {
		Object1 bj= new Object1();
		bj.method2();
		System.out.println("method 1 started");
		
	}
	void method2() {
		method3();
		System.out.println("method 2 started");
	}
	static void method3() {
		Object1 bj= new Object1();
		bj.method4();
		System.out.println("method 3 started");
	}
	void method4() {
		
		System.out.println("method 4 starteed");
	}

	public static void main(String[] args) {
		System.out.println("method started");
		 method1();
	

	}

}
 