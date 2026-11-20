package sales;
/**
 * Represents a refund made to a customer.
 */
public class Refund extends Transaction 
{
	// Stores the reason for the refund
	private String reason;
	
	/**
	 * Creates a refund with a value and a reason.
	 * 
	 * @param value the refund value in pennies.
	 * @param reason the reason for the refund.
	 */
	public Refund( int value, String reason)
	{
		super(-Math.abs(value));
		
		this.reason = reason;
	}
	
	/**
	 * Gets the reason for the refund.
	 * 
	 * @return the refund reason.
	 */
	public String getReason() 
	{
		return reason;
	}

}
