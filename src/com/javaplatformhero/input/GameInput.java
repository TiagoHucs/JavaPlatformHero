package com.javaplatformhero.input;

import com.javaplatformhero.game.entity.Player;
import java.awt.event.KeyEvent;
import javax.swing.AbstractAction;
import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.KeyStroke;

public class GameInput {
    private final JPanel panel;
    private final Player player;

    public GameInput(JPanel panel, Player player) {
        this.panel = panel;
        this.player = player;
        bindMovement(KeyEvent.VK_LEFT, "left-arrow", true, true);
        bindMovement(KeyEvent.VK_A, "left-a", true, true);
        bindMovement(KeyEvent.VK_RIGHT, "right-arrow", false, true);
        bindMovement(KeyEvent.VK_D, "right-d", false, true);
        bindMovement(KeyEvent.VK_LEFT, "left-arrow-release", true, false);
        bindMovement(KeyEvent.VK_A, "left-a-release", true, false);
        bindMovement(KeyEvent.VK_RIGHT, "right-arrow-release", false, false);
        bindMovement(KeyEvent.VK_D, "right-d-release", false, false);
        bindJump(KeyEvent.VK_SPACE, "jump-space");
        bindJump(KeyEvent.VK_UP, "jump-up");
        bindJump(KeyEvent.VK_W, "jump-w");
    }

    private void bindMovement(int keyCode, String name, boolean left, boolean pressed) {
        panel.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke(keyCode, 0, !pressed), name);
        panel.getActionMap().put(name, new AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent actionEvent) {
                if (left) {
                    player.setMovingLeft(pressed);
                } else {
                    player.setMovingRight(pressed);
                }
            }
        });
    }

    private void bindJump(int keyCode, String name) {
        panel.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke(keyCode, 0, false), name);
        panel.getActionMap().put(name, new AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent actionEvent) {
                player.jump();
            }
        });
    }
}
