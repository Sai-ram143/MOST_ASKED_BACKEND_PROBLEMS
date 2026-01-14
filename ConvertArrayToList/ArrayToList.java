package ConvertArrayToList;

import java.util.ArrayList;
import java.util.List;

public class ArrayToList 
{
	
	public static List<String> convertToList(String[] array)
	{
		
		  ArrayList<String>  li = new ArrayList<>(array.length);
		 
		  
		  if(array == null)
		  {
			  return null;
		  }
		  
		  //extended for
		  
		  for(String k : array)
		  {
			  li.add(k);
		  }
		  
		  return li;
		  
		  
		 
		  
		  
		  
	}
	


}
