package com.sk.gameoflife.rule;

import com.sk.gameoflife.model.Grid;

/**
 * 1. UNDERPOPULATION[ DEAD ]: Live cell + < 2 live neighbors → dies
 * 2. SURVIVE [ALIVE]: Live cell + 2 or 3 neighbors → stays alive
 * 3. OVERCROWDING [DEAD]: Live cell + > 3 neighbors → dies
 * 4. REPRODUCTION [ALIVE]: Dead cell + exactly 3 neighbors → becomes alive
 */
public class DefaultEvolutionRule implements EvolutionRule {

    @Override
    public boolean shouldBeAlive(Grid grid, int row, int column, int liveNeighbors) {
        boolean currentlyAlive = grid.isAlive(row, column);
        if (currentlyAlive) {
            // Rule 1, 2, 3: survive only with 2 or 3 neighbors
            return liveNeighbors == 2 || liveNeighbors == 3;
        } else {
            // Rule 4: dead cell born with exactly 3 neighbors
            return liveNeighbors == 3;
        }
    }
}
