package Behavioral;
//helps save and restore an object's state without exposing its internal details. 
//It is like a "snapshot" that allows you to roll back changes if something goes wrong.
import java.util.Stack;

//Memento = snapshot of state
record Memento(String text) {
	
}

//Originator = object whose state changes
class Editor {
 String text = "";

 void write(String t) { text = t; }          // change state
 Memento save() { return new Memento(text); } // save snapshot
 void restore(Memento m) { text = m.text(); } // restore snapshot
}

public class Main {
 public static void main(String[] args) {
     Editor e = new Editor();
     Stack<Memento> history = new Stack<>();

     e.write("A");
     history.push(e.save());   // save

     e.write("AB");
     history.push(e.save());   // save

     e.write("ABC");           // current changed
     System.out.println("Now: " + e.text);

     // Undo (restore last saved)
     e.restore(history.pop());
     System.out.println("Undo1: " + e.text);

     e.restore(history.pop());
     System.out.println("Undo2: " + e.text);
 }
}