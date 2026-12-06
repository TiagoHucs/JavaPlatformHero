package com.javaplatformhero.ui;

import javax.swing.JFrame;

public class GameWindow {
    private final JFrame frame;

    public GameWindow() {
        frame = new JFrame("Java Platform Hero");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.add(new GamePanel());
        frame.pack();
        frame.setLocationRelativeTo(null);
    }

    public void show() {
        frame.setVisible(true);
    }
}
