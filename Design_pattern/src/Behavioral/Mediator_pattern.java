package Behavioral;
//Centralizes communication between objects to reduce direct dependencies.
//Instead of objects talking to each other directly, they talk through a Mediator_pattern.

//Mediator_pattern
interface Mediator_pattern {
 void notify(String message);
}

//Concrete Mediator_pattern
class AppMediator implements Mediator_pattern {
 public void notify(String message) {
     System.out.println("Mediator_pattern: " + message);
 }
}

//Colleague 1
class Button {
 private Mediator_pattern mediator_pattern;

 Button(Mediator_pattern mediator_pattern) {
     this.mediator_pattern = mediator_pattern;
 }

 void click() {
     mediator_pattern.notify("Button clicked");
 }
}


//Client
public class Mediator_pattern {
 public static void main(String[] args) {
     Mediator_pattern mediator_pattern = new AppMediator();

     Button btn = new Button(mediator_pattern);

     btn.click();
 }
}