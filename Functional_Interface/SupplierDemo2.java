package Functional_Interface;


import java.util.Scanner;
import java.util.function.Supplier;

record Player(int id, String name)
{
	
}

public class SupplierDemo2 {

	public static void main(String[] args) 
	{
		Supplier<Player> s1 =() ->		
		{
		  Scanner sc = new Scanner(System.in);
		  System.out.print("Enter Player id :");
		  int id = sc.nextInt();  //123 \n
		  System.out.print("Enter Player Name :");
		  String name = sc.nextLine(); //Buffer Problem
		  name = sc.nextLine();
		  return new Player(id,name);	  
		 
		};
		
		System.out.println(s1.get());
	}

}