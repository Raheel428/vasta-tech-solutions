package sales;

import java.util.ArrayList;
import java.util.List;
/**
 * Represents a customer and stores their transactions. 
 */
public class Customer {

	// Stores the customer's purchases and refunds
	private List<Transaction> transactions;

	/**
	 * Creates a customer with an empty transaction list.
	 */
	public Customer()
	{
		transactions = new ArrayList<Transaction>();
		
	}

	/**
	 * Adds a purchase or refund to the customer's transaction list.
	 *  
	 * @param transaction the transaction to add.
	 */
	
	public void transact(Transaction transaction)
	{
		transactions.add(transaction);
	}
	
	/**
	 * Calculates the total value of all transactions. 
	 * 
	 * @return the total value in pennies.
	 */
	
	public int getTotal()
	{
		int total = 0;
		
		// Go through every transaction in the list
		for (Transaction transaction : transactions)
		{
			total += transaction.getValue();
		}
		return total;
	}
	
	/**
	 *  Gets the customer's list of transactions. 
	 *  
	 * @return the list of transactions.
	 */
	
	public List<Transaction> getTransactions()
	{
		return transactions;
	}
}
