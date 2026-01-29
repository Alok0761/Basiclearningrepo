package Automationprojects;

public class learningjava {

	public static void main(String[] args)
	{
		System.out.println("Hello Alok");
		parent();
		grandparent("Basanti", " mishra", 78);
		raju();
		chetna();
	}
	public static void parent()
	{
		System.out.println("Hello father");

	}
	public static void grandparent(String name, String surname, int age)
	{
		System.out.println(" Name of my dadi :"+name+"my dadi surname :"+surname);
		System.out.println(23);
	}
	public static int raju()
	{
		return 78;

	}
	public static String chetna()
	{
		
		return "Alok";

	}
	

}
