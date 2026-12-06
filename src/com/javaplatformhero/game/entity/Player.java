package com.javaplatformhero.game.entity;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.util.List;

public class Player {
    private static final int WIDTH = 40;
    private static final int HEIGHT = 56;
    private static final double MOVE_SPEED = 260.0;
    private static final double JUMP_SPEED = 620.0;
    private static final double GRAVITY = 1600.0;

    private double x;
    private double y;
    private double verticalSpeed;
    private int horizontalDirection;
    private boolean grounded;
    private boolean movingLeft;
    private boolean movingRight;

    public Player(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public void setMovingLeft(boolean moving) {
        movingLeft = moving;
        updateHorizontalDirection();
    }

    public void setMovingRight(boolean moving) {
        movingRight = moving;
        updateHorizontalDirection();
    }

    private void updateHorizontalDirection() {
        horizontalDirection = (movingRight ? 1 : 0) - (movingLeft ? 1 : 0);
    }

    public void jump() {
        if (grounded) {
            verticalSpeed = -JUMP_SPEED;
            grounded = false;
        }
    }

    public double getX() {
        return x;
    }

    public double getRightEdge() {
        return x + WIDTH;
    }

    public void update(double deltaSeconds, int worldWidth, int platformY, List<Rectangle> obstacles) {
        x += horizontalDirection * MOVE_SPEED * deltaSeconds;
        for (Rectangle obstacle : obstacles) {
            if (horizontalDirection != 0 && overlapsObstacle(x, y, obstacle)) {
                x = horizontalDirection > 0
                        ? obstacle.x - WIDTH
                        : obstacle.x + obstacle.width;
            }
        }
        x = Math.max(0, Math.min(x, worldWidth - WIDTH));

        double previousY = y;
        verticalSpeed += GRAVITY * deltaSeconds;
        y += verticalSpeed * deltaSeconds;

        boolean landed = false;
        for (Rectangle obstacle : obstacles) {
            if (overlapsObstacle(x, y, obstacle)) {
                if (verticalSpeed >= 0
                        && previousY + HEIGHT <= obstacle.y
                        && y + HEIGHT >= obstacle.y) {
                    y = obstacle.y - HEIGHT;
                    landed = true;
                    break;
                } else if (verticalSpeed < 0
                        && previousY >= obstacle.y + obstacle.height
                        && y <= obstacle.y + obstacle.height) {
                    y = obstacle.y + obstacle.height;
                    verticalSpeed = 0;
                    break;
                }
            }
        }

        if (landed) {
            verticalSpeed = 0;
            grounded = true;
        } else if (y + HEIGHT >= platformY) {
            y = platformY - HEIGHT;
            verticalSpeed = 0;
            grounded = true;
        } else {
            grounded = false;
        }
    }

    private boolean overlapsObstacle(double playerX, double playerY, Rectangle obstacleBounds) {
        return playerX < obstacleBounds.x + obstacleBounds.width
                && playerX + WIDTH > obstacleBounds.x
                && playerY < obstacleBounds.y + obstacleBounds.height
                && playerY + HEIGHT > obstacleBounds.y;
    }

    public void reset(double startX, int platformY) {
        x = startX;
        y = platformY - HEIGHT;
        verticalSpeed = 0;
        horizontalDirection = 0;
        movingLeft = false;
        movingRight = false;
        grounded = true;
    }

    public void draw(Graphics2D graphics) {
        graphics.setColor(new Color(220, 55, 55));
        graphics.fillRoundRect((int) x, (int) y, WIDTH, HEIGHT, 8, 8);
        graphics.setColor(Color.WHITE);
        graphics.fillOval((int) x + 25, (int) y + 12, 6, 6);
    }
}
