interface TV {
    void turnOn();
}

class SonyTV implements TV {
    public void turnOn() {
        System.out.println("Sony TV ON");
    }
}

class LGTV implements TV {
    public void turnOn() {
        System.out.println("LG TV ON");
    }
}

class Remote {
    private TV tv;

    public Remote(TV tv) {
        this.tv = tv;
    }

    public void pressPower() {
        tv.turnOn();
    }
}

public class dip {
    public static void main(String[] args) {

        TV sony = new SonyTV();
        Remote remote1 = new Remote(sony);
        remote1.pressPower();

        TV lg = new LGTV();
        Remote remote2 = new Remote(lg);
        remote2.pressPower();
    }
}