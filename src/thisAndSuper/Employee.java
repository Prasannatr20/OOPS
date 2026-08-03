package thisAndSuper;

public class Employee extends Person
{
	int empId;
	Employee()
	{
		
	}
	Employee(int empId, String name)
	{
		this.empId=empId;
		super.name=name;
	}
	void show()
	{
		System.out.println(name);
		System.out.println(empId);
	}
}