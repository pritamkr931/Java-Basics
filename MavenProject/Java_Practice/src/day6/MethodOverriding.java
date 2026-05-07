package day6;

class Bank{
	double getRateOfInterest()
	{
		return 0;
	}
}

class SBI extends Bank{
	double getRateOfInterest()
	{
		return 6.5;
	}
}

class BOI extends Bank{
	double getRateOfInterest()
	{
		return 8.5;
	}
}

class AXIS extends Bank{
	double getRateOfInterest()
	{
		return 7;
	}
}

public class MethodOverriding {

	public static void main(String[] args) {
		
		SBI sbi = new SBI();
		System.out.println(sbi.getRateOfInterest());
		
		AXIS axis = new AXIS();
		System.out.println(axis.getRateOfInterest());
		
		BOI boi = new BOI();
		System.out.println(boi.getRateOfInterest());

	}

}
