package Set;

import java.util.HashMap;


record Employee(int id, String name)
{
	
}

public class HashMapDemo 
{

	public static void main(String[] args) 
	{
	
		HashMap<String,Integer> hm = new HashMap();
		
              hm.put("A",1);
              hm.put("A",2);
              hm.put("A",3);
              
              //Here hashcode same and content also same so replaced
              System.out.println("keys"+hm);    // Keys{A=3}
              
              
              HashMap hm2 = new HashMap();
              hm.put("A",1);
              hm.put("A",2);
              hm.put("A",3);
              hm2.put(new String("A"), 4);
              hm2.put(65,5);
              
              /*Here Hashcode is same but contents are different 
              so not replaced*/
              
              System.out.println("keys"+hm2); 
              
              
              
              
              
              Employee e1 = new Employee (101,"A");
              Employee e2 = new Employee (101,"B");
              Employee e3 = new Employee (101,"A");
              
              System.out.println(e1.hashCode());
              System.out.println(e2.hashCode());
              System.out.println(e3.hashCode());
              
              HashMap<Employee, String> hm3 = new HashMap<>();
           
              hm3.put(e1,"Ameerpet");
              hm3.put(e2,"sr nagar");
              hm3.put(e3,"panjagutta");
              
              System.out.println(hm3);
              
              
              /* Hence if two object hashCodes are same there may be the objects are 
             equal or not equal.
             
             But if the contents are same of two objects then the hashcodes are also same.
             
              */
	}

}
