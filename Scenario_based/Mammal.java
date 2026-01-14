package Scenario_based;

public class Mammal  extends Animal
{
	
	public boolean hasFur;

	public Mammal(String species, boolean hasFur) {
		super(species);
		this.hasFur = hasFur;
	}
	
	@Override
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
		System.out.println(" Mammals give birth to live young");
		return new Mammal();
	}

	public void nurseYoung()
	{
		System.out.print("Mammals nursing their young");
	}
	
	
	

}
