package Structural;
//A Facade provides a single simple interface to a set of complex subsystem classes.

class Kitchen {
    void cookFood() {
        System.out.println("Kitchen: Cooking food...");
    }
}

class Payment {
    void pay() {
        System.out.println("Payment: Payment done.");
    }
}

class Delivery {
    void deliver() {
        System.out.println("Delivery: Food delivered.");
    }
}

class FoodOrderFacade {
    private Kitchen kitchen = new Kitchen();
    private Payment payment = new Payment();
    private Delivery delivery = new Delivery();

    public void placeOrder() {
        kitchen.cookFood();
        payment.pay();
        delivery.deliver();
    }
}


public class Facade_Pattern {
	
	    public static void main(String[] args) {
	        FoodOrderFacade order = new FoodOrderFacade();
	        order.placeOrder();
	    
	}

}
