package com.sk.gameoflife.rule;

import com.sk.gameoflife.model.Grid;

public interface EvolutionRule {

    /**
     * Decide if a cell at (row, column) should be ALIVE in the next generation:
     */
    boolean shouldBeAlive(Grid grid, int row, int column, int liveNeighbors);

}
