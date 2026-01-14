package Scenario_based;

public class Bird extends Animal
{
  public boolean canFly;

public Bird(String species, boolean canFly) {
	super(species);
	this.canFly = canFly;
}
  
 public void makeSound()
  {
	 
	System.out.println("");
	
  }
 
public String toString()

{
	return string;
}

public int reproduce()

{
	System.out.println(" Birds lay eggs as a means of reproduction");
	return new Bird();
}

  public void buildNest()
  {
	  System.out.println("birds building nests for their eggs");
  }
  
}
