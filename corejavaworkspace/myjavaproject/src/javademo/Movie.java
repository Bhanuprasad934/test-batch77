package javademo;

public class Movie {
	int movieId;
	String movieName;
	String heroName;
	int availableSeats;
	
	static String theaterName;
	static String managerName;
	
	void displayMovieDeatils() {
		System.out.println("movie id :" +movieId);
		System.out.println("movie name:" +movieName);
		System.out.println("hero name:" +heroName);
		System.out.println("available seats:" +availableSeats );
	}
	void bookSeat() {
		availableSeats = availableSeats -1;
	}
	
	void dispalyTheaterDeatils() {
		System.out.println("theater:" +theaterName);
		System.out.println("Manager :" +managerName);
	}
	
	void changeManager(String newName) {
		managerName= newName;
		
	}

	public static void main(String[] args) {
		Movie m1 = new Movie();
		Movie m2 = new Movie();
		
		m1.movieId= 101;
		m1.movieName= "toxic";
		m1.heroName = "yash";
		m1.availableSeats =500;
		
		m2.movieId= 102;
		m2.movieName= "sprit";
		m2.heroName = "prasbas";
		m2.availableSeats =600;
		
		Movie.theaterName ="Vin";
		Movie.managerName ="goat";
		
		m1.bookSeat();
		m2.bookSeat(); 
		
		m1.displayMovieDeatils();
		m2.displayMovieDeatils();
		
		m1.dispalyTheaterDeatils();
		
		m1.changeManager("bhanu");
		
		

	}

}
