package com.sk.gameoflife.renderer;

import com.sk.gameoflife.model.Grid;

public class ConsoleRenderer implements GridRenderer {

    private static final char ALIVE = '#';
    private static final char DEAD = '.';

    /**
     * Renders the current state of the given grid:
     */
    @Override
    public void render(Grid grid, int generation) {

        StringBuilder sb = new StringBuilder();
        sb.append("\n");
        sb.append(String.format("GENERATION: %d | ALIVE: %d%n", generation, grid.getAliveCount()));



        for (int r = 0; r < grid.getRowCount(); r++) {
            for (int c = 0; c < grid.getColumnCount(); c++) {
                sb.append(" ").append(grid.isAlive(r, c) ? ALIVE : DEAD);
            }
            sb.append("\n");
        }
        System.out.println(sb);
    }

}
