package com.sk.gameoflife.config;

/**
 * Central configuration for the Game of Life simulation.
 */
public class GameConfig {

    private final int rows;
    private final int columns;
    private final int generationCount;
    private final long generationDelayMs;

    public GameConfig(int rows, int columns, int generationCount, long generationDelayMs) {
        if (rows <= 0 || columns <= 0) {
            throw new IllegalArgumentException("Grid dimensions must be positive");
        }
        if (generationCount <= 0) {
            throw new IllegalArgumentException("Generation must be positive");
        }
        if (generationDelayMs < 0) {
            throw new IllegalArgumentException("Delay cannot be negative");
        }

        this.rows = rows;
        this.columns = columns;
        this.generationCount = generationCount;
        this.generationDelayMs = generationDelayMs;
    }

    /**
     * Default config
     */
    public static GameConfig defaultConfig() {
        return new GameConfig(25, 25, 40, 200);
    }

    public int getColumns() {
        return columns;
    }

    public int getGenerationCount() {
        return generationCount;
    }

    public long getGenerationDelayMs() {
        return generationDelayMs;
    }

    public int getRows() {
        return rows;
    }

    public int getCenterRow() {
        return rows / 2;
    }

    public int getCenterColumn() {
        return columns / 2;
    }

}
