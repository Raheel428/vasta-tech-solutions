package sales;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Tests the Customer Class.
 */

class CustomerTest 
{
/**
 * Tests that a customer with no transactions has a total of zero.
 */
	@Test
	void testNoTransactions() 
	{
	    Customer customer = new Customer();
	    
	    assertEquals(0, customer.getTotal());
	}
/**
 * Tests that a customer with purchases only has the correct total.
 */
	@Test
	void testPurchasesOnly()
	{
		Customer customer = new Customer ();
		
		Product mouse = new Product("Wireless Mouse", 3499, 150);
		Service setup = new Service("Laptop Setup", 3999);
		
		Purchase mousePurchase = new Purchase(mouse, 2);
		Purchase setupPurchase = new Purchase(setup, 1);
		
		customer.transact(mousePurchase);
		customer.transact(setupPurchase);
		
		assertEquals(10997, customer.getTotal());
	}
	
	/**
	 * Tests that a customer with refunds only has the correct total.
	 */
	@Test
	void testRefundOnly() 
	{
		Customer customer = new Customer();
		
		Refund refund1 = new Refund(5000, "Faulty item");
		Refund refund2 = new Refund(2500, "Damaged item");
		
		customer.transact(refund1);
		customer.transact(refund2);
		
		assertEquals(-7500, customer.getTotal());
	}
	
	/**
	 * Tests that a customer with purchases and refunds has the correct total.
	 */
	@Test
	void testPurchasesAndRefunds() 
	{
		Customer customer = new Customer();
		
		Product keyboard = new Product("Mechanical Keyboard", 8999, 900);
		
		Purchase purchase = new Purchase(keyboard, 1);
		Refund refund = new Refund(3000, "Partial refund");
		
		customer.transact(purchase);
		customer.transact(refund);
		
		assertEquals(5999, customer.getTotal());
	}
}
