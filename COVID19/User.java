package COVID19;

public class User extends VaccineElegibility
{
	private String name;
	
	private VaccineElegibility elgibility;
	
	private DoseBookingClass doseBooking;
	
	

	public User(int age, boolean healthCondition, String name, VaccineElegibility elgibility,
			DoseBookingClass doseBooking)
	{
		super(age, healthCondition);
		this.name = name;
		this.elgibility = elgibility;
		this.doseBooking = doseBooking;
	}
	
	
	public boolean isElgible()
	{
		return true;
	}

	public void bookDose()
	{
		try
		{
		  if(isElgible())
		  {
			  System.out.println("Dose booked successfully for "+name);
		  }
		}
		
		catch(Exception e)
		{
			System.out.println("you are not eligible for the vaccine " +name);
		}
		 
		boolean booked= doseBooking.isDoseBooked();
	}
}
