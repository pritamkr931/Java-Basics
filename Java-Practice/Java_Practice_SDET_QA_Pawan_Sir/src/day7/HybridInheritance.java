package day7;

class CarBrand
{
	void Brand()
	{
		System.out.println("Different brands of car");
	}
}

interface CarModel
{
	void Model();
}

interface CarType
{
	void Type();
}

public class HybridInheritance extends CarBrand implements CarModel, CarType
{
	public void Model() {
		System.out.println("TATA is a Car Model variant");
	}

	public void Type() {
		System.out.println("Sunroof Car is a type of Car");
	}

	public static void main(String args[])
	{
		HybridInheritance hi = new HybridInheritance();

		hi.Brand(); // from class
		hi.Model(); // from 1st interface
		hi.Type(); // from 2nd interface
	}
}
