package Structural;
//Converts one interface into another to make incompatible classes work together.
interface Charger {
    void charge();
}
class OldCharger {
    public void oldCharge() {
        System.out.println("Charging with old charger");
    }
}

class ChargerAdapter implements Charger {
    private OldCharger oldCharger;

    public ChargerAdapter(OldCharger oldCharger) {
        this.oldCharger = oldCharger;
    }

    @Override
    public void charge() {
        oldCharger.oldCharge();  // adapting
    }
}

public class Adapter {

public static void main(String[] args) {
        OldCharger oldCharger = new OldCharger();

        Charger charger = new ChargerAdapter(oldCharger);
        charger.charge();
    }
}

