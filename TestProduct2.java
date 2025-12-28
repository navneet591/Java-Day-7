public class TestProduct2 
{
	public static void main(String[] args) 
	{
		Product product1=new Product(112, "Mouse", "Logitech", 700);
		System.out.println(product1);
		product1.setPrice(product1.getPrice()+150);
		System.out.println(product1);
	}
}
