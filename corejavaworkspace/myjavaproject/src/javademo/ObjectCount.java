package javademo;


public class ObjectCount {
	static void staticmethod1() {
		System.out.println("method1 called");
	}
	static void staticmethod2() {
		System.out.println("method2 called");
	}
	
    void instancemethod1() {
    	System.out.println("method3 called");
    }
    void instancemethod2() {
    	System.out.println("method4 called");
    }
    public static void main (String[] args) {
    	staticmethod1();
    	staticmethod2();
    	ObjectCount obj = new ObjectCount();
    	obj.instancemethod1();
    	obj.instancemethod2(); 
    	
    }
}
