package com.javaplatformhero.game.level;

import java.util.List;

public class LevelOne implements LevelDefinition {
    @Override
    public LevelId getId() {
        return LevelId.LEVEL_ONE;
    }

    @Override
    public String getName() {
        return "Fase 1";
    }

    @Override
    public double getWorldWidthInScreens() {
        return 2.0;
    }

    @Override
    public int getFloorHeight() {
        return 90;
    }

    @Override
    public int getPlayerStartX() {
        return 80;
    }

    @Override
    public double getGoalPosition() {
        return 0.96;
    }

    @Override
    public List<BoxObstaclePlacement> getObstacles() {
        return List.of(
                new BoxObstaclePlacement(0.60, 72, 56));
    }
}
