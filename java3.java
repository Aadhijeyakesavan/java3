class Cricket{
	void play(){
	System.out.println("Dhoni finishes off in style");
	}
}
class Coffeeshop{
	void order(){
		System.out.println("One strong filter coffee");
	}
}
class BankATM{
	void withdraw(){
		System.out.println("Balance:₹10");
	}
}
class OnlineClass{
	void attend(){
		System.out.println("Mic off,video off,sleep on");
	}
}
public class iplfinal{
	public static void main(String[]args)
	{
		Cricket c =new Cricket();
		CoffeeShop cs =new CoffeShop();
		BankATM atm =new BankATM();
		OnlineClass oc =new OnlineClass();
		
		c.Cricket();
		cs.CoffeeShop();
		atm.BankATM();
		oc.OnlineClass();
		System.out/println("Ee salas cup namdhe");
	}
}
