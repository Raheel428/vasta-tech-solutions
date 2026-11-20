package sales;

/**
 *  Runs the Vasta Tech Solutions sales system.
 */

public class Main 
{

	public static void main(String[] args) 
	{
		// Create products sold by Vasta Tech Solutions
		
		Product gamingLaptop = new Product ("Gaming Laptop", 89999, 2200);
		Product officeLaptop = new Product ("Office Laptop", 64999, 1800);
		Product gamingPC = new Product ("Gaming PC", 129999, 8500);
		Product mechanicalKeyboard = new Product ("Mechanical Keyboard" , 8999,900);
		Product wirelessMouse = new Product ("Wireless Mouse", 3499, 150);
		Product gamingMonitor = new Product ("27-inch Gaming Monitor", 27999, 4800);
		Product externalSSD = new Product ("1TB External SSD", 12999, 180);
		Product usbCDockingStation = new Product("USB-C Docking Station", 7999, 400);
		Product hdWebcam = new Product("HD Webcam", 6999, 250);
		Product wirelessPrinter = new Product ("Wireless Printer", 18999, 6200);
		
		//Services offered by Vasta Tech Solutions
		
		Service laptopSetup = new Service("Laptop Setup", 3999);
		Service softwareInstallation = new Service ("Software Installation", 2499);
		Service virusRemoval = new Service ("Virus Removal" , 5999);
		Service dataTransfer = new Service ("Data Transfer", 3499);
		Service pcHealthCheck = new Service ("PC Health Check", 2999);
		Service remoteSupport = new Service("Remote Technical Support", 4499);
		Service hardwareInstallation = new Service("Hardware Installation", 4999);
		Service customGamingPCBuild = new Service("Custom Gaming PC Build", 9999);
		Service operatingSystemInstallation = new Service("Operating System Installation", 5999);
		Service annualDeviceMaintenance = new Service("Annual Device Maintenance", 7999);
		
		//Create a customer 
		
		Customer customer = new Customer();
		

		
		//Create purchase 
		
		Purchase laptopPurchase = new Purchase(gamingLaptop, 1);
		Purchase keyboardPurchase = new Purchase(mechanicalKeyboard, 1);
		Purchase mousePurchase = new Purchase(wirelessMouse, 2);
		Purchase setupPurchase = new Purchase(laptopSetup, 1);
		Purchase supportPurchase = new Purchase(remoteSupport, 1);
		
		// Add purchases to the customer's transaction list
		
		customer.transact(laptopPurchase);
		customer.transact(keyboardPurchase);
		customer.transact(mousePurchase);
		customer.transact(setupPurchase);
		customer.transact(supportPurchase);
		
		// Create a refund
		
		Refund keyboardRefund = new Refund(8999, "Mechanical keyboard was faulty");
		
		// Add the refund to the customer's transaction list
		
		customer.transact(keyboardRefund);
		
		// Display the business name
		
		System.out.println("==================================");
		System.out.println("Welcome to Vasta Tech Solutions");
		System.out.println("==================================");
		
		// Display the customer's purchases
		
		System.out.println();
		System.out.println("Customer purchases:");
		System.out.println(gamingLaptop.getName());
		System.out.println(mechanicalKeyboard.getName());
		System.out.println(wirelessMouse.getName() + " x2");
		System.out.println(laptopSetup.getName());
		System.out.println(remoteSupport.getName());
		
		//Display the refund
		System.out.println();
		System.out.println("Refund:");
		System.out.println(mechanicalKeyboard.getName());
		System.out.println("Reason: " + keyboardRefund.getReason());
		
		//Display the total
		System.out.println();
		double total = customer.getTotal() / 100.0;
		System.out.printf("Customer total: £%.2f%n", total);
		
		//Display a delivery example
		System.out.println();
		double delivery = gamingLaptop.calculateDelivery() / 100.0;
		System.out.printf("Gaming Laptop delivery: £%.2f%n", delivery);
	}

}
