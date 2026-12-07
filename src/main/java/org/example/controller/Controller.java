package org.example.controller;

import org.example.model.TrafficLightModel;

import javax.swing.Timer;

public class Controller {
    private final TrafficLightModel model;
    private final Timer timer;

    public Controller(TrafficLightModel model) {
        this.model = model;
        timer = new Timer(0, event -> changeSignal());
        timer.setRepeats(false);
    }

    public void start() {
        scheduleNextSignal();
    }

    private void changeSignal() {
        model.nextSignal();
        scheduleNextSignal();
    }

    private void scheduleNextSignal() {
        int seconds = model.getSignal().getSeconds();
        timer.setInitialDelay(seconds * 1000);
        timer.restart();
    }
}
