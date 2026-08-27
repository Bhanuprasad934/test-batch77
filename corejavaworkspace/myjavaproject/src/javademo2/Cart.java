package javademo2;
import java.util.Scanner;

public class Cart {
	    double total = 0;

	    void showTotal() {
	        System.out.println("Cart Total: Rs." + total);
	    }

	    void addItem(double price) {
	        total = total + price;
	        System.out.println("Item added: Rs." + price);
	        showTotal();
	    }

	    void removeItem(double price) {
	        
	            total = total - price;
	            System.out.println("Item removed: Rs." + price);
	            showTotal();
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        Cart c = new Cart();

	        System.out.println("Shopping Started");
	        c.showTotal();

	        System.out.print("Enter price to ADD to cart: ");
	        double addPrice = sc.nextDouble();
	        c.addItem(addPrice);

	        System.out.print("Enter price to REMOVE from cart: ");
	        double removePrice = sc.nextDouble();
	        c.removeItem(removePrice);

	        sc.close();
	    }
	}


