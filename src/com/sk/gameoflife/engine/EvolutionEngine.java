package com.sk.gameoflife.engine;

import com.sk.gameoflife.model.Grid;
import com.sk.gameoflife.rule.EvolutionRule;

/**
 * Applies the evolution rules to the current grid to produce the next generation
 * Define the tick function to move the next generation according to the given evolution rules
 */
public class EvolutionEngine {

    private final EvolutionRule rule;

    public EvolutionEngine(EvolutionRule rule) {
        if (rule == null) {
            throw new IllegalArgumentException("EvolutionRule cannot be null");
        }
        this.rule = rule;
    }

    /**
     * Produces the next generation grid from the current grid.
     * Scans every cell, evaluate neighbors, applies rule
     */
    public Grid tick(Grid currentGrid) {
        Grid nextGenerationGrid = currentGrid.copy();
        for (int r = 0; r < currentGrid.getRowCount(); r++) {
            for (int c = 0; c < currentGrid.getColumnCount(); c++) {
                int liveNeighbors = currentGrid.countNeighbors(r, c);
                boolean nextState = rule.shouldBeAlive(currentGrid, r, c, liveNeighbors);

                if (nextState) {
                    nextGenerationGrid.setAlive(r, c);
                } else {
                    nextGenerationGrid.setDead(r, c);
                }
            }
        }
        return nextGenerationGrid; // new grid current grid is NOT changed
    }

}
