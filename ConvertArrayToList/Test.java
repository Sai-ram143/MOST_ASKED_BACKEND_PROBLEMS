package ConvertArrayToList;

import java.util.List;

public class Test {

	public static void main(String[] args)
	{
		    String[] array = {"A","B","c","D"};
    
		    ArrayToList ob = new ArrayToList(); // BLC class
		    
		    List<String> Li =  ob.convertToList(array);
		    
		    System.out.println("List of values:"+Li);
	}

}
