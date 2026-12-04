package view;

import controller.GasBurnerController;
import model.TemperatureObserver;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;


public class BurnerPanel extends JPanel implements TemperatureObserver {

    private final GasBurnerController controller;

    public BurnerPanel(GasBurnerController controller) {
        this.controller = controller;
        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(320, 180));
    }

    @Override
    public void update(double temperature) {
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        boolean burnerOn = controller.isBurnerOn();
        int centerX = getWidth() / 2;
        int bodyY = getHeight() - 70;


        g2.setColor(Color.BLACK);
        g2.fillRect(centerX - 70, bodyY, 140, 25);

        if (burnerOn) {
            g2.setColor(Color.ORANGE);
            drawFlame(g2, centerX - 40, bodyY, 40);
            drawFlame(g2, centerX, bodyY, 40);
            drawFlame(g2, centerX + 40, bodyY, 40);
        }


        String text = burnerOn ? "ГОРЕЛКА ВКЛЮЧЕНА" : "ГОРЕЛКА ОТКЛЮЧЕНА";
        g2.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
        g2.setColor(Color.BLACK);
        FontMetrics metrics = g2.getFontMetrics();
        g2.drawString(text, centerX - metrics.stringWidth(text) / 2, getHeight() - 15);
    }

    private void drawFlame(Graphics2D g2, int x, int baseY, int height) {
        int halfWidth = 18;
        g2.fillPolygon(new int[]{x - halfWidth, x + halfWidth, x}, new int[]{baseY, baseY, baseY - height}, 3);
    }
}