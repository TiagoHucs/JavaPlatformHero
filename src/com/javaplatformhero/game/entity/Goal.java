package com.javaplatformhero.game.entity;

import java.awt.Color;
import java.awt.Graphics2D;

public class Goal {
    public static final int WIDTH = 24;
    private static final int HEIGHT = 110;

    private int x;
    private int platformY;

    public void setPosition(int x, int platformY) {
        this.x = x;
        this.platformY = platformY;
    }

    public boolean hasReached(Player player) {
        return player.getRightEdge() >= x;
    }

    public void draw(Graphics2D graphics) {
        int top = platformY - HEIGHT;
        graphics.setColor(new Color(80, 80, 80));
        graphics.fillRect(x + WIDTH / 2 - 2, top, 4, HEIGHT);
        graphics.setColor(new Color(250, 210, 45));
        graphics.fillOval(x + WIDTH / 2 - 7, top - 7, 14, 14);
        graphics.setColor(new Color(225, 60, 60));
        graphics.fillPolygon(
                new int[]{x + WIDTH / 2 + 2, x + WIDTH + 24, x + WIDTH / 2 + 2},
                new int[]{top + 8, top + 22, top + 36},
                3);
    }
}
