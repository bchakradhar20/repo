package Assisgnment1;
//4.Define an interface Payment with method processPayment(). Implement it in classes CreditCardPayment and PayPalPayment. 

interface payment{
	void processingPayment();
}
class payPalPayment implements payment{

	@Override
	public void processingPayment() {
		// TODO Auto-generated method stub
		System.out.println("paypal processing system");
		
	}
	
}

public class q4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		payPalPayment p= new payPalPayment();
		p.processingPayment();
	}

}
