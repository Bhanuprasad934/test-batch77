package javademo;

public  class example {
    static String lname ;
    
     void dispalyex () {
    	 System.out.println("hello" +lname);
     }
     
     void dispal() {
    	   lname = "jvm";
     }
    
	public static void main(String[] args) {
		example e1 = new example();
		 lname= "vin";
		 
		e1.dispalyex(); 
		e1.dispal();
		e1.dispalyex();
	}

}
