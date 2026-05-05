package com.sk.gameoflife.renderer;

import com.sk.gameoflife.model.Grid;

public interface GridRenderer {

    /**
     * Renders the current state of the given grid:
     */
    void render(Grid grid, int generation);

}
