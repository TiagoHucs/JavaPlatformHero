package com.javaplatformhero.game.entity;

import java.awt.Color;
import java.awt.Graphics2D;

public class Cloud {
    private static final Color CLOUD_COLOR = new Color(255, 255, 255, 225);

    private final double horizontalPosition;
    private final int y;
    private final int width;

    public Cloud(double horizontalPosition, int y, int width) {
        this.horizontalPosition = horizontalPosition;
        this.y = y;
        this.width = width;
    }

    public void draw(Graphics2D graphics, int worldWidth) {
        int x = (int) (horizontalPosition * worldWidth);
        int height = width / 3;
        graphics.setColor(CLOUD_COLOR);
        graphics.fillOval(x, y + height / 3, width, height * 2 / 3);
        graphics.fillOval(x + width / 6, y, width / 3, height);
        graphics.fillOval(x + width / 3, y - height / 4, width / 2, height * 5 / 4);
        graphics.fillOval(x + width * 2 / 3, y + height / 6, width / 3, height * 5 / 6);
    }
}
