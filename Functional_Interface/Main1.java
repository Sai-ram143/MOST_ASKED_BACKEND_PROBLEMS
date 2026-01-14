package Functional_Interface;


public class Main1 

{

	public static void main(String[] args) 
	
	{

		      // cube of a number 
  
		Function<Integer,Integer> ob =  x -> ( x*x*x);
		
		System.out.println("cube of x : "+ob.apply(3));
		
		
		Function <String,Boolean>  ob1 = str -> str.startsWith("A");
		
		System.out.println("string starts with A : " +ob1.apply("Aravind"));
		
		
		Function <String,Integer> ob2 = str -> str.length();
		
		System.out.println("length of the string : " + ob2.apply("Sairam"));
		
	}

}
