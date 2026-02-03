interface Remote {
    void turnOn();
    void turnOff();
}

class TV implements Remote {
    @Override
    public void turnOn() {
        System.out.println("TV turned on");
    }
    @Override
    public void turnOff() {
        System.out.println("TV turned off");
    }
}

class AC implements Remote {
    @Override
    public void turnOn() {
        System.out.println("AC turned on");
    }
    @Override
    public void turnOff() {
        System.out.println("AC turned off");
    }
}

public class RemoteControl {
    public static void main(String[] args) {
        Remote tv = new TV();
        Remote ac = new AC();
        tv.turnOn();
        tv.turnOff();
        ac.turnOn();
        ac.turnOff();
    }
}