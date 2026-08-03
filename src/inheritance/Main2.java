package inheritance;

public class Main2 {

	public static void main(String[] args)
	{
		Clothing c= new Clothing();
		c.name="Zara";
		c.price=400;
		c.size='s';
		c.display();
		c.showSize();
		Electronics e= new Electronics();
		e.name="1+";
		e.price=1000.00;
		e.warrantyMonths=10;
		e.showWarrenty();
		e.display();
	}

}
