package com.javaplatformhero.game;

import com.javaplatformhero.game.entity.BoxObstacle;
import com.javaplatformhero.game.entity.Cloud;
import com.javaplatformhero.game.entity.Goal;
import com.javaplatformhero.game.entity.Platform;
import com.javaplatformhero.game.entity.Player;
import com.javaplatformhero.game.level.BoxObstaclePlacement;
import com.javaplatformhero.game.level.LevelDefinition;
import com.javaplatformhero.game.level.LevelOne;
import com.javaplatformhero.game.level.LevelTransitions;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.List;

public class GameWorld {
    private final Player player = new Player(80, 0);
    private final Platform platform = new Platform(0, 0, 0, 0);
    private final List<BoxObstacle> obstacles = new ArrayList<>();
    private final LevelTransitions transitions = new LevelTransitions();
    private final Goal goal = new Goal();
    private final List<Cloud> clouds = List.of(
            new Cloud(0.08, 105, 100),
            new Cloud(0.27, 175, 130),
            new Cloud(0.46, 90, 115),
            new Cloud(0.66, 150, 140),
            new Cloud(0.86, 95, 105));
    private LevelDefinition currentLevel = new LevelOne();
    private int cameraX;
    private int worldWidth;
    private int platformY;

    public GameWorld() {
        for (BoxObstaclePlacement placement : currentLevel.getObstacles()) {
            obstacles.add(new BoxObstacle(placement));
        }
    }

    public Player getPlayer() {
        return player;
    }

    public void update(double deltaSeconds, int viewportWidth, int worldHeight) {
        worldWidth = (int) (viewportWidth * currentLevel.getWorldWidthInScreens());
        platformY = worldHeight - currentLevel.getFloorHeight();
        platform.setBounds(0, platformY, worldWidth, currentLevel.getFloorHeight());
        for (BoxObstacle obstacle : obstacles) {
            obstacle.setPosition(worldWidth, platformY);
        }
        goal.setPosition((int) (currentLevel.getGoalPosition() * worldWidth), platformY);
        player.update(deltaSeconds, worldWidth, platformY, getObstacleBounds());

        if (goal.hasReached(player)) {
            currentLevel = transitions.nextAfter(currentLevel);
            configureLevel(viewportWidth, worldHeight);
            player.reset(currentLevel.getPlayerStartX(), platformY);
        }

        cameraX = Math.max(0, Math.min(
                (int) player.getX() - viewportWidth / 2,
                worldWidth - viewportWidth));
    }

    public String getCurrentLevelName() {
        return currentLevel.getName();
    }

    private void configureLevel(int viewportWidth, int worldHeight) {
        worldWidth = (int) (viewportWidth * currentLevel.getWorldWidthInScreens());
        platformY = worldHeight - currentLevel.getFloorHeight();
        platform.setBounds(0, platformY, worldWidth, currentLevel.getFloorHeight());
        obstacles.clear();
        for (BoxObstaclePlacement placement : currentLevel.getObstacles()) {
            BoxObstacle obstacle = new BoxObstacle(placement);
            obstacle.setPosition(worldWidth, platformY);
            obstacles.add(obstacle);
        }
        goal.setPosition((int) (currentLevel.getGoalPosition() * worldWidth), platformY);
    }

    private List<Rectangle> getObstacleBounds() {
        List<Rectangle> bounds = new ArrayList<>(obstacles.size());
        for (BoxObstacle obstacle : obstacles) {
            bounds.add(obstacle.getBounds());
        }
        return bounds;
    }

    public void draw(Graphics2D graphics) {
        Graphics2D worldGraphics = (Graphics2D) graphics.create();
        worldGraphics.translate(-cameraX, 0);
        for (Cloud cloud : clouds) {
            cloud.draw(worldGraphics, worldWidth);
        }
        platform.draw(worldGraphics);
        for (BoxObstacle obstacle : obstacles) {
            obstacle.draw(worldGraphics);
        }
        goal.draw(worldGraphics);
        player.draw(worldGraphics);
        worldGraphics.dispose();
    }

}
