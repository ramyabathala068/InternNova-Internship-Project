interface Payment
{
	void pay();
	void showPaymentDetails();
}
class UPIPayment implements Payment
{
	public void pay()
	{
		System.out.println("Payment needs to be done using UPI");
	}
	public void showPaymentDetails()
	{
		System.out.println("You are successfully pay the payment for Dinner using UPI");
	}
}
class CardPayment implements Payment
{
	public void pay()
	{
		System.out.println("Payment needs to be done using card only!!..");
	}
	public void showPaymentDetails()
	{
		System.out.println("You have successfully completed payment using Credit card");
	}
}
class Main
{
	public static void main(String[] args)
	{
		UPIPayment upi = new UPIPayment();
		upi.pay();
		upi.showPaymentDetails();
		System.out.println();
		CardPayment card = new CardPayment();
		card.pay();
		card.showPaymentDetails();
	}
}
