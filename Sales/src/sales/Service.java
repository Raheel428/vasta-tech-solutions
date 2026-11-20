package sales;

/**
 * Represents a service offered by Vasta Tech Solutions.
 */

public class Service implements Saleable
{
	// Stores the name of the service 
	private String name;
	
	// Stores the price of the service in pennies.
	private int price;
	
	/**
	 * Creates a service with a name and price.
	 * 
	 * @param name the name of the service.
	 * @param price the price of the service in pennies.
	 */
	public Service(String name, int price)
	{
		this.name = name;
		this.price = price;
	}
	
	/**
	 * Gets the name of the service.
	 * 
	 * @return the service name.
	 */
	public String getName() 
	{
		return name;
		
	}
	
	
	/**
	 * Gets the price of the service.
	 * 
	 * @return the price in pennies.
	 */
	@Override
	public int getPrice() 
	{
		return price;
	}

}
