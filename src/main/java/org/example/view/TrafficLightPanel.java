package org.example.view;

import org.example.model.Signal;
import org.example.model.SignalObserver;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

public class TrafficLightPanel extends JPanel implements SignalObserver {
    private Signal signal = Signal.GREEN;

    public TrafficLightPanel() {
        setPreferredSize(new Dimension(280, 370));
        setBackground(Color.WHITE);
        setFont(new Font(Font.SANS_SERIF, Font.BOLD, 18));
    }

    @Override
    public void setSignal(Signal signal) {
        this.signal = signal;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        int center = getWidth() / 2;

        g2.setColor(Color.BLACK);
        g2.fillRect(center - 57, 24, 114, 290);

        drawLamp(g2, center, 43, Color.RED, signal == Signal.RED);
        drawLamp(g2, center, 132, Color.YELLOW, signal == Signal.YELLOW);
        drawLamp(g2, center, 221, Color.GREEN, signal == Signal.GREEN);

        g2.setColor(Color.BLACK);
        FontMetrics metrics = g2.getFontMetrics();
        String title = signal.getTitle();
        int textX = center - metrics.stringWidth(title) / 2;
        g2.drawString(title, textX, 347);
    }

    private void drawLamp(Graphics2D g2, int center, int top,
                          Color color, boolean on) {
        if (on) {
            g2.setColor(color);
        } else {
            g2.setColor(Color.DARK_GRAY);
        }

        g2.fillOval(center - 37, top, 74, 74);
    }
}
