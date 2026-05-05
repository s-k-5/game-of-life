package com.sk.gameoflife.model;

public class Grid {

    private final boolean[][] cells;

    private final int rowCount;

    private final int columnCount;

    public Grid(int rowCount, int columnCount) {
        this.rowCount = rowCount;
        this.columnCount = columnCount;
        this.cells = new boolean[rowCount][columnCount]; // all dead cells initially
    }

    public boolean isAlive(int row, int column) {
        return cells[row][column];
    }

    public void setAlive(int row, int column) {
        cells[row][column] = true;
    }

    public boolean isDead(int row, int column) {
        return !cells[row][column];
    }

    public void setDead(int row, int column) {
        cells[row][column] = false;
    }

    public int getColumnCount() {
        return columnCount;
    }

    public int getRowCount() {
        return rowCount;
    }

    public int countNeighbors(int row, int column) {
        int count = 0;

        for (int dr = -1; dr <= 1; dr++) {
            for (int dc = -1; dc <= 1; dc++) {
                if (dr == 0 && dc == 0) {
                    continue;
                }

                int neighborRow = row + dr;
                int neighborColumn = column + dc;

                // boundary check
                if (neighborRow < 0 || neighborRow >= rowCount) {
                    continue;
                }
                if (neighborColumn < 0 || neighborColumn >= columnCount) {
                    continue;
                }

                if (cells[neighborRow][neighborColumn]) {
                    count++;
                }
            }
        }
        return count;
    }

    public Grid copy() {
        Grid copy = new Grid(rowCount, columnCount);
        for (int r = 0; r < rowCount; r++) {
            for (int c = 0; c < columnCount; c++) {
                copy.cells[r][c] = this.cells[r][c];
            }
        }
        return copy;
    }

    // count alive cells
    public int getAliveCount() {
        int count = 0;
        for (int r = 0; r < rowCount; r++) {
            for (int c = 0; c < columnCount; c++) {
                if (cells[r][c]) {
                    count++;
                }
            }
        }
        return count;
    }
}
