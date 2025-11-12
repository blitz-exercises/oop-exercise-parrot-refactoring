package nl.blitz.parrotrefactoring;

public class NorwegianBlueParrot extends Parrot {

    public NorwegianBlueParrot(int numberOfCoconuts, double voltage, boolean isNailed) {
        super(numberOfCoconuts, voltage, isNailed);
}

    @Override
    public double getSpeed() {
        if (isNailed) {
        return 0;
    } else {
        return calculateSpeed(voltage);
    }

       }

    @Override
    public String getCry() {
        if (voltage > 0) {
            return "Bzzzzzz";
        }
        return "...";
    }

}
