package javademo;

public class Cricketer {
	static int countryId;
	static String countryName;
	
	int jersyname;
	String cricketername;

	public static void main(String[] args) {
		System.out.println("hello");
		countryId = 20;
		countryName = "india";
		
		Cricketer msd = new Cricketer();
		msd.jersyname= 7;
		msd.cricketername="Maahi";
				System.out.println("countryID:" +countryId);
		        System.out.println("country:" +countryName);
		        System.out.println("jname:" +msd.jersyname);
		        System.out.println("name:"+msd.cricketername);
		        System.out.println(countryId);
		Cricketer vk = new Cricketer();
		vk.cricketername="virat kohli";
		vk.jersyname=18;
		        System.out.println("Name:" +vk.cricketername);
		        System.out.println("countryname:"+countryId);
	}

}
  