package com.javaplatformhero.game.level;

public class BoxObstaclePlacement {
    private final double horizontalPosition;
    private final int width;
    private final int height;

    public BoxObstaclePlacement(double horizontalPosition, int width, int height) {
        this.horizontalPosition = horizontalPosition;
        this.width = width;
        this.height = height;
    }

    public double getHorizontalPosition() {
        return horizontalPosition;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }
}
