package org.example.model;

import java.util.ArrayList;
import java.util.List;

public class TrafficLightModel {
    private final Signal[] cycle = {
            Signal.GREEN,
            Signal.YELLOW,
            Signal.RED,
            Signal.YELLOW
    };

    private int currentIndex = 0;
    private final List<SignalObserver> observers = new ArrayList<>();

    public Signal getSignal() {
        return cycle[currentIndex];
    }

    public void addObserver(SignalObserver observer) {
        observers.add(observer);
        observer.setSignal(getSignal());
    }

    public void removeObserver(SignalObserver observer) {
        observers.remove(observer);
    }

    public void nextSignal() {
        currentIndex++;

        if (currentIndex == cycle.length) {
            currentIndex = 0;
        }

        Signal currentSignal = getSignal();

        for (SignalObserver observer : List.copyOf(observers)) {
            observer.setSignal(currentSignal);
        }
    }
}
