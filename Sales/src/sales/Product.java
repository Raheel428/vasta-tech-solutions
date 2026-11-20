package sales;
/**
 * Represents a product that can be purchased.
 */
public class Product implements Saleable 
{
	// Stores the name of the product
	private String name;
	
	// Stores the price of the product in pennies
	private int price;
	
	// Stores the weight of the product in grams
	private int weight;
	
	/**
	 * Creates a product with name, price and weight. 
	 * 
	 * @param name the name of the product
	 * @param price the product price in pennies
	 * @param weight the product weight in grams
	 */
	public Product (String name, int price, int weight)
	{
		this.name = name;
		this.price = price;
		this.weight = weight;
	}
	
	/**
	 * Gets the name of the product.
	 * 
	 * @return the product name.
	 */
	public String getName() 
	{
		return name;
	}
	
	
	/**
	 * Gets the price of the product.
	 * 
	 * @return the price in pennies
	 */
	@Override 
	public int getPrice()
	{
		return price;
	}
	
	
	/**
	 * Gets the weight of the product.
	 * 
	 * @return the weight in grams
	 */
	public int getWeight()
	{
		return weight;
	}
	
	/**
	 * Calculates the delivery charge based on the product's weight.
	 * 
	 * @return the delivery charge in pennies
	 */
	public int calculateDelivery()
	{
		if (weight < 100) 
		{
			return 0;
		}
		else if (weight < 1000) 
		{
			return (int) (weight * 0.20);
		}
		else 
		{
			int firstPart = (int) (1000 * 0.20);
			int remainingWeight = weight - 1000;
			int secondPart = (int) (remainingWeight * 0.10);
			
			return firstPart + secondPart;
		}
	}

}
