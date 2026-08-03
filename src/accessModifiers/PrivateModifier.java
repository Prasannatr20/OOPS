package accessModifiers;

class PrivateModifier
{
	private String name;
	private int age;
	
	void setName(String name)
	{
		this.name=name;
	}
	void setAge(int age)
	{
		this.age=age;
	}
	void getName()
	{
		System.out.println(name);
	}
	void getAge()
	{
		System.out.println(age);
	}
}
