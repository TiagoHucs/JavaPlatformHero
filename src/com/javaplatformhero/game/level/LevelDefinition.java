package com.javaplatformhero.game.level;

import java.util.List;

public interface LevelDefinition {
    LevelId getId();

    String getName();

    double getWorldWidthInScreens();

    int getFloorHeight();

    int getPlayerStartX();

    double getGoalPosition();

    List<BoxObstaclePlacement> getObstacles();
}
