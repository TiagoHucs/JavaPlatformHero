package com.javaplatformhero.game.level;

import java.util.List;

public class LevelTwo implements LevelDefinition {
    @Override
    public LevelId getId() {
        return LevelId.LEVEL_TWO;
    }

    @Override
    public String getName() {
        return "Fase 2";
    }

    @Override
    public double getWorldWidthInScreens() {
        return 2.0;
    }

    @Override
    public int getFloorHeight() {
        return 100;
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
                new BoxObstaclePlacement(0.32, 70, 58),
                new BoxObstaclePlacement(0.59, 96, 54),
                new BoxObstaclePlacement(0.78, 70, 72));
    }
}
