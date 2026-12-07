package org.example;

import org.example.controller.Controller;
import org.example.model.TrafficLightModel;
import org.example.view.TrafficLightPanel;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class BootClass {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TrafficLightModel model = new TrafficLightModel();
            TrafficLightPanel panel = new TrafficLightPanel();

            // Подписываем панель на изменения сигнала.
            model.addObserver(panel);

            Controller controller = new Controller(model);

            JFrame frame = new JFrame("Светофор");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setContentPane(panel);
            frame.setResizable(false);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);

            controller.start();
        });
    }
}