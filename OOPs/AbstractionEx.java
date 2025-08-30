package OOPs;

abstract class Instrument {
    // Abstract methods to be implemented by all instruments
    public abstract void play();

    public abstract void tune();

    public abstract void stop();
}

class Guitar extends Instrument {
    public void play() {
        System.out.println("Guitar is strumming...");
    }

    public void tune() {
        System.out.println("Tuning the guitar strings...");
    }

    public void stop() {
        System.out.println("Guitar stopped playing.");
    }
}

class Piano extends Instrument {
    public void play() {
        System.out.println("Piano is playing a melody...");
    }

    public void tune() {
        System.out.println("Tuning the piano keys...");
    }

    public void stop() {
        System.out.println("Piano stopped playing.");
    }
}

class Drum extends Instrument {
    public void play() {
        System.out.println("Drum is being hit rhythmically...");
    }

    public void tune() {
        System.out.println("Tuning the drum head...");
    }

    public void stop() {
        System.out.println("Drum stopped playing.");
    }
}

class Concert {
    // Runtime polymorphism: accepts any type of Instrument
    public void perform(Instrument instrument) {
        instrument.tune();
        instrument.play();
        instrument.stop();
        System.out.println();
    }
}

public class AbstractionEx {
    public static void main(String[] args) {
        Concert concert = new Concert();
        concert.perform(new Guitar());
        concert.perform(new Piano());
        concert.perform(new Drum());
    }
}
