package com.sk.gameoflife.pattern;

import com.sk.gameoflife.model.Grid;

public interface Pattern {

    /**
     * Seeds the given grid with this pattern's initial alive cells.
     */
    void placeAt(Grid grid, int centerRow, int centerColumn);

    /**
     * Human-Readable name for logging and display the pattern
     */
    String getName();

}
