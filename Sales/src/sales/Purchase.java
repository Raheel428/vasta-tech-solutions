package sales;

/**
 * Represents a purchase made by a customer.
 */

public class Purchase extends Transaction 
{
	// Stores the item being purchased
	private Saleable item;
	
	// Stores the quantity being purchased
	private int quantity;
	
	
	/**
	 * Creates a purchase for a saleable item and quantity.
	 * 
	 * @param item the product or service being purchased.
	 * @param quantity the number of items purchased.
	 */
	public Purchase(Saleable item, int quantity) 
	{
		super(item.getPrice() * quantity);
		
		this.item = item;
		this.quantity = quantity;
	}
	
	
	/**
	 * Gets the item that was purchased.
	 * 
	 * @return the purchased item.
	 */
	public Saleable getItem() 
	{
		return item;
	}
	
	
	/**
	 * Gets the quantity purchased.
	 * 
	 * @return the quantity purchased.
	 */
	public int getQuantity() 
	{
		return quantity;
	}

}
