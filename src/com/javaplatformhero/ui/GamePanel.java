package com.javaplatformhero.ui;

import com.javaplatformhero.game.GameWorld;
import com.javaplatformhero.input.GameInput;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import javax.swing.JPanel;
import javax.swing.Timer;

public class GamePanel extends JPanel {
    private static final int WIDTH = 960;
    private static final int HEIGHT = 540;
    private static final int TARGET_FPS = 60;
    private static final double MAX_DELTA_SECONDS = 0.05;

    private final GameWorld world = new GameWorld();
    private final Timer gameLoop;
    private long previousFrameTime;
    private long fpsWindowStart;
    private int framesInWindow;
    private int currentFps;

    public GamePanel() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(new Color(135, 206, 235));
        setFocusable(true);
        new GameInput(this, world.getPlayer());

        gameLoop = new Timer(1000 / TARGET_FPS, this::onFrame);
        gameLoop.setCoalesce(true);
    }

    @Override
    public void addNotify() {
        super.addNotify();
        previousFrameTime = System.nanoTime();
        fpsWindowStart = previousFrameTime;
        gameLoop.start();
    }

    @Override
    public void removeNotify() {
        gameLoop.stop();
        super.removeNotify();
    }

    private void onFrame(ActionEvent event) {
        long now = System.nanoTime();
        double deltaSeconds = Math.min((now - previousFrameTime) / 1_000_000_000.0, MAX_DELTA_SECONDS);
        previousFrameTime = now;

        world.update(deltaSeconds, getWidth(), getHeight());
        updateFps(now);
        repaint();
    }

    private void updateFps(long now) {
        framesInWindow++;
        if (now - fpsWindowStart >= 1_000_000_000L) {
            currentFps = framesInWindow;
            framesInWindow = 0;
            fpsWindowStart = now;
        }
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D g = (Graphics2D) graphics.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        world.draw(g);

        g.setColor(Color.WHITE);
        g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
        g.drawString("Mover: A/D ou setas  |  Pular: W, seta para cima ou espaço", 20, 28);
        g.drawString("FPS: " + currentFps + " / " + TARGET_FPS, 20, 50);
        g.drawString(world.getCurrentLevelName(), getWidth() - 90, 28);
        g.dispose();
    }
}
