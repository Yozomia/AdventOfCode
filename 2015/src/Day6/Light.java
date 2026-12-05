package Day6;

public class Light {
    private boolean lighted = false;


    public void turnOff(){
        lighted = false;
    }

    public void turnOn(){
        lighted = true;
    }

    public void toggle(){
        lighted = !lighted;
    }

    public void performAction(Action action){
        switch (action) {
            case Action.TOGGLE -> this.toggle();
            case Action.TURN_OFF -> this.turnOff();
            case Action.TURN_ON -> this.turnOn();
            default -> throw new IllegalStateException("Unexpected value: " + action);
        }
    }

    public int lightOnValue(){
        if (lighted) return 1;
        else return 0;
    }
}
