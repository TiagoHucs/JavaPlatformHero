package com.javaplatformhero.game.level;

import java.util.List;

public class LevelThree implements LevelDefinition {
    @Override
    public LevelId getId() {
        return LevelId.LEVEL_THREE;
    }

    @Override
    public String getName() {
        return "Fase 3";
    }

    @Override
    public double getWorldWidthInScreens() {
        return 2.25;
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
                new BoxObstaclePlacement(0.28, 72, 60),
                new BoxObstaclePlacement(0.48, 96, 58),
                new BoxObstaclePlacement(0.68, 80, 72),
                new BoxObstaclePlacement(0.84, 100, 58));
    }
}
