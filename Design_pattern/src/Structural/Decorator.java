package Structural;

//Component
interface Coffee {
 int cost();
}

//Concrete Component
class SimpleCoffee implements Coffee {
 public int cost() {
     return 50;
 }
}

//Decorator (wraps Coffee)
class Milk implements Coffee {
 private Coffee coffee;

 public Milk(Coffee coffee) {
     this.coffee = coffee;
 }

 public int cost() {
     return coffee.cost() + 10; // add extra cost
 }
}

//Client
public class Decorator {
 public static void main(String[] args) {
     Coffee coffee = new SimpleCoffee();   // 50
     coffee = new Milk(coffee);            // 50 + 10

     System.out.println(coffee.cost());    // 60
 }
}
