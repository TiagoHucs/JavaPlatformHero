package com.javaplatformhero.game.entity;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;

public class Platform {
    private final Rectangle bounds;

    public Platform(int x, int y, int width, int height) {
        bounds = new Rectangle(x, y, width, height);
    }

    public void setBounds(int x, int y, int width, int height) {
        bounds.setBounds(x, y, width, height);
    }

    public void draw(Graphics2D graphics) {
        graphics.setColor(new Color(75, 170, 75));
        graphics.fillRect(bounds.x, bounds.y, bounds.width, bounds.height);
        graphics.setColor(new Color(120, 85, 50));
        graphics.fillRect(bounds.x, bounds.y + 14, bounds.width, bounds.height - 14);
    }
}
