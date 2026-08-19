package java1;

public class InstanceVariable {
    // Instance variable
    private int number;
    private String text;

    
    public InstanceVariable(int number, String text) {
        this.number = number;
        this.text = text;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    // display  
    public void display() {
        System.out.println("Number: " + number + ", Text: " + text);
    }

    public static void main(String[] args) {
        InstanceVariable obj = new InstanceVariable(10, "Hello");
        obj.display();
    }
}
