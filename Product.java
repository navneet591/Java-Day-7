public class Product 
{
	//Fields(non-static variables)
	private int pid;
	private String name;
	private String brand;
	private int price;
	
	//Constructors
	public Product() {}
	public Product(int pid,String name,String brand,int price)
	{
		this.pid=pid;
		this.name=name;
		this.brand=brand;
		this.price=price;
	}
	
	//Methods
	public String toString()//This method is called automatically by println() method
	{
		return "Product [Pid = "+pid+", Name = "+name+", Brand = "+brand+", Price = "+price+"]";
	}
	
	//Getter of price
	public int getPrice()
	{
		return price;
	}
	//Setter of price
	public void setPrice(int price)
	{
		this.price=price;
	}
}
