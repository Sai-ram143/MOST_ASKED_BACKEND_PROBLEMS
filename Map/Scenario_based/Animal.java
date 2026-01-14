package Scenario_based;

public class Animal
{
	
	public String species;

	public Animal(String species) {
		super();
		this.species = species;
	}

	public String getSpecies() {
		return species;
	}
	
	public void makeSound()
	{
		System.out.println(" generic animal sound");
	}
	
	public String toString()
	{
		return   "Animal = "+species;
	}
	
	public int reproduce()
	{
		System.out.println(" Generic reproduction method for all animals");
		return new Animal("unknown");
	}

}
