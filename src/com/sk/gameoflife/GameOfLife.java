package com.sk.gameoflife;

import com.sk.gameoflife.config.GameConfig;
import com.sk.gameoflife.engine.EvolutionEngine;
import com.sk.gameoflife.pattern.GliderPattern;
import com.sk.gameoflife.renderer.ConsoleRenderer;
import com.sk.gameoflife.rule.DefaultEvolutionRule;
import com.sk.gameoflife.runner.GameRunner;

/**
 * Game of Life Entry point:
 */
public class GameOfLife {

    public static void main(String[] args) {

        // 1. using default config for the simulation
        GameConfig defaultConfig = GameConfig.defaultConfig();

        // 2. wire all components to the runner
        GameRunner runner = new GameRunner(defaultConfig, new GliderPattern(), new EvolutionEngine(new DefaultEvolutionRule()), new ConsoleRenderer());

        // 3. Run the simulation:
        runner.run();
    }
}
