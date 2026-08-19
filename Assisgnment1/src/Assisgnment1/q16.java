package Assisgnment1;

//18.Implement a chain of responsibility pattern using interfaces for Handler to pass requests from one handler to another.

// Request class
class Request {
    String message;

    Request(String message) {
        this.message = message;
    }
}

// Handler interface
interface Handler {
    void setNext(Handler next);
    void handle(Request request);
}

// First handler
class HandlerA implements Handler {

    private Handler next;

    @Override
    public void setNext(Handler next) {
        this.next = next;
    }

    @Override
    public void handle(Request request) {
        System.out.println("HandlerA received: " + request.message);

        if (next != null) {
            next.handle(request);
        }
    }
}

// Second handler
class HandlerB implements Handler {

    private Handler next;

    @Override
    public void setNext(Handler next) {
        this.next = next;
    }

    @Override
    public void handle(Request request) {
        System.out.println("HandlerB received: " + request.message);

        if (next != null) {
            next.handle(request);
        }
    }
}

// Third handler
class HandlerC implements Handler {

    private Handler next;

    @Override
    public void setNext(Handler next) {
        this.next = next;
    }

    @Override
    public void handle(Request request) {
        System.out.println("HandlerC received: " + request.message);

        if (next != null) {
            next.handle(request);
        }
    }
}

// Test class
public class q16 {
    public static void main(String[] args) {

        Handler h1 = new HandlerA();
        Handler h2 = new HandlerB();
        Handler h3 = new HandlerC();

        // Set chain: A → B → C
        h1.setNext(h2);
        h2.setNext(h3);

        // Send request
        Request r = new Request("Process this request");
        h1.handle(r);  // starts chain
    }
}
