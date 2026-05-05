package com.sk.gameoflife.runner;

import com.sk.gameoflife.config.GameConfig;
import com.sk.gameoflife.engine.EvolutionEngine;
import com.sk.gameoflife.model.Grid;
import com.sk.gameoflife.pattern.Pattern;
import com.sk.gameoflife.renderer.GridRenderer;

/**
 * Complete logic for game of life simulation
 */
public class GameRunner {

    private final GameConfig config;
    private final Pattern pattern;
    private final EvolutionEngine engine;
    private final GridRenderer renderer;

    public GameRunner(GameConfig config, Pattern pattern, EvolutionEngine engine, GridRenderer renderer) {
        this.config = config;
        this.pattern = pattern;
        this.engine = engine;
        this.renderer = renderer;
    }

    public void run() {

        // Step 1: Initialize fresh grid:
        Grid grid = new Grid(config.getRows(), config.getColumns());

        // step 2: place the glider pattern at the center of the grid
        pattern.placeAt(grid, config.getCenterRow(), config.getCenterColumn());

        // Step 3: Print output header:
        System.out.println("=======================================================");
        System.out.println("Game Of Life starting ......");
        System.out.println("PATTERN: "+ pattern.getName());
        System.out.printf("GRID: %dX%d | GENERATIONS: %d%n", config.getRows(), config.getColumns(), config.getGenerationCount());
        System.out.println("=======================================================");

        // Step 4: Render GENERATION-0 (initial generation)
        renderer.render(grid, 0);

        // Step 5: Tick N times, render after each tick:
        for (int currentGeneration = 1; currentGeneration <= config.getGenerationCount(); currentGeneration++) {
            grid = engine.tick(grid); // return new grid
            renderer.render(grid, currentGeneration);
            sleep(config.getGenerationDelayMs());
        }
        System.out.println("=======================================================");
        System.out.println("SIMULATION COMPLETE. TOTAL: " + config.getGenerationCount() + " GENERATION EVOLVED.");
        System.out.println("=======================================================");
    }

    /**
     * Pause execution between generations.
     * If millis <=0 - return immediately, no sleep
     */
    private void sleep(long millis){
        if(millis <=0){
            return;
        }

        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt(); // restore interrupt flag
        }
    }
}
