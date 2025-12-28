public class TestProduct 
{
	public static void main(String[] args) 
	{
		Product product1=new Product(112, "Mouse", "Logitech", 700);
		System.out.println(product1);
		//Increase price of the product by 100 
		//Get price of product from object
		int oldPrice=product1.getPrice();
		int newPrice=oldPrice+100;
		//Set newPrice value in object
		product1.setPrice(newPrice);
		System.out.println(product1);
	}
}
