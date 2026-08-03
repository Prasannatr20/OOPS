package accessModifiers;

public class Main2 {

	public static void main(String[] args)
	{
		Protected p1= new Protected();
		p1.age=22;
		System.out.println(p1.age);
		int age=p1.age(23);
		System.out.println(age);
		System.out.println(p1.age);
	}

}
