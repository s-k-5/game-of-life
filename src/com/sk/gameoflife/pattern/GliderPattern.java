package com.sk.gameoflife.pattern;

import com.sk.gameoflife.model.Grid;

/*

Glider pattern:
. # .
. . #
# # #

 */
public class GliderPattern implements Pattern {

    // Glider patter - 5 alive cells, offset relative to center
    private static final int[][] OFFSETS = {
            {-1, 0}, // TOP-CENTER
            {0, 1},  // MIDDLE-RIGHT
            {1, -1}, // BOTTOM-LEFT
            {1, 0},  // BOTTOM-CENTER
            {1, 1}   // BOTTOM RIGHT
    };

    /**
     * Seeds the given grid with this pattern's initial alive cells.
     */
    @Override
    public void placeAt(Grid grid, int centerRow, int centerColumn) {
        for (int[] offset : OFFSETS) {
            int row = centerRow + offset[0];
            int column = centerColumn + offset[1];
            grid.setAlive(row, column);
        }
    }

    /**
     * Human-Readable name for logging and display the pattern
     */
    @Override
    public String getName() {
        return "GLIDER";
    }

}
