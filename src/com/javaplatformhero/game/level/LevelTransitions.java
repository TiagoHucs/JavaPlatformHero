package com.javaplatformhero.game.level;

import java.util.EnumMap;
import java.util.Map;

public class LevelTransitions {
    private static final Map<LevelId, LevelDefinition> NEXT_LEVELS = new EnumMap<>(LevelId.class);

    static {
        NEXT_LEVELS.put(LevelId.LEVEL_ONE, new LevelTwo());
        NEXT_LEVELS.put(LevelId.LEVEL_TWO, new LevelThree());
        NEXT_LEVELS.put(LevelId.LEVEL_THREE, new LevelOne());
    }

    public LevelDefinition nextAfter(LevelDefinition currentLevel) {
        LevelDefinition nextLevel = NEXT_LEVELS.get(currentLevel.getId());
        if (nextLevel == null) {
            throw new IllegalArgumentException("Nenhuma transição configurada para " + currentLevel.getId());
        }
        return nextLevel;
    }
}
