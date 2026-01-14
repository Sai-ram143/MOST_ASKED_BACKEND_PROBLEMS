package Set;

import java.util.Iterator;
import java.util.NavigableSet;
import java.util.SortedSet;
import java.util.TreeSet;

public class SortedSet_NavigableSetDemo {

	public static void main(String[] args) 
	{
		
		// Sorted set
		
		SortedSet<Integer> set = new TreeSet<>();
		
		for(int i= 1; i<=5; i++)
		{
			set.add(i);
		}
		
		System.out.println(set);
		
		// Navigable set
		
		
NavigableSet<Integer> t2 = new TreeSet<>();

for(int i= 1; i<=5; i++)
{
	t2.add(i);
}




System.out.println("Descending Iterator");

Iterator it = t2.descendingIterator();
	

	it.forEachRemaining(x -> System.out.println(x));
	}

}
