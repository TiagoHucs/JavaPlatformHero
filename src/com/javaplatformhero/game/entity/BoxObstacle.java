package com.javaplatformhero.game.entity;

import com.javaplatformhero.game.level.BoxObstaclePlacement;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;

public class BoxObstacle {
    private final Rectangle bounds = new Rectangle();
    private final BoxObstaclePlacement placement;

    public BoxObstacle(BoxObstaclePlacement placement) {
        this.placement = placement;
    }

    public void setPosition(int worldWidth, int platformY) {
        int width = placement.getWidth();
        int height = placement.getHeight();
        int centerX = (int) (placement.getHorizontalPosition() * worldWidth);
        bounds.setBounds(centerX - width / 2, platformY - height, width, height);
    }

    public Rectangle getBounds() {
        return new Rectangle(bounds);
    }

    public void draw(Graphics2D graphics) {
        graphics.setColor(new Color(150, 88, 42));
        graphics.fillRect(bounds.x, bounds.y, bounds.width, bounds.height);
        graphics.setColor(new Color(230, 170, 85));
        graphics.drawRect(bounds.x + 3, bounds.y + 3, bounds.width - 7, bounds.height - 7);
        graphics.drawLine(bounds.x + 8, bounds.y + 8,
                bounds.x + bounds.width - 8, bounds.y + bounds.height - 8);
        graphics.drawLine(bounds.x + bounds.width - 8, bounds.y + 8,
                bounds.x + 8, bounds.y + bounds.height - 8);
    }
}
