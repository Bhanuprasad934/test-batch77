package javademo;
import java.math.*;

public class Datatypes {
	

	
    public static void main(String[] args) {
    	BigInteger a= new BigInteger("9999999999");
    	BigInteger b= new BigInteger("2222222");
    	
    	BigDecimal c = new BigDecimal("19999999.455");
    	BigDecimal d= new BigDecimal("1545354.234");
    	BigInteger x = a.add(b);
    	System.out.println(x);
    	
    	BigDecimal y = c.add(d); 
    	System.out.println(y);
		

	}

}
