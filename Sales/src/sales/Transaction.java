package sales;
/**
 * Represents a transaction made by a customer, which can be either a purchase or a refund.
 *
 */
public abstract class Transaction 
{

	// Stores the value of the transaction in pennies
	protected int value;

  /**
    * Creates a transaction with the given value.
    * 
    * @param value the transaction value in pennies.
    */
	
	public Transaction(int value)
	{
		this.value = value;
	}

	/**
	 * Gets the value of the transaction.
	 * 
	 * @return the transaction value in pennies.
	 */
	public int getValue()
	{
		return value;
	}
}
