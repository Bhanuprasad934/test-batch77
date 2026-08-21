package javademo; 
class Dem{
protected void finalize() {
	   System.out.println("objected deleted");
}
}

public class Demos {
           
           public static void main (String[] args) {
        	   Dem d1 = new Dem();
        	   Dem d2 = new Dem();
        	   d1 = null;
        	   d2= null;
        	   System.gc();
        	   Runtime.getRuntime().gc();
        	   System.out.println("object deleted");
        			 
           }
}
