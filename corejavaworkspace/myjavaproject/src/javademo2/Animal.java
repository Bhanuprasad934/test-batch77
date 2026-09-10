package javademo2;

public class Animal {
	
		int id;
		String breed;
		
		Animal() {
			System.out.println("animal default constructor called");
		}
		
		Animal(int id, String breed) {
			this.id = id;
			this.breed = breed;
			System.out.println("animal parameterized constructor called");
		}
		
		void displayinfo() {
			System.out.println("info is displayed");
			System.out.println("dog id : " + id);
			System.out.println("dog breed :" + breed);
		}
	}

	class Dog extends Animal {
		Dog(){
			super(); // calls Animal default constructor
			System.out.println("Dog no arg ");
		}
		
		Dog(int id , String breed){
			super(id, breed); 
			System.out.println("Dog parameterised");
		}
		
		public static void main(String[] args) {
			System.out.println("dog class main ");
			Dog d1 = new Dog(1, "German Shepherd");
			d1.displayinfo();
		}
	}