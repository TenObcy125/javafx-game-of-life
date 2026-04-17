package org.example.grafika;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Logic {
    protected static Integer GRID_SIZE = 20;
    protected static Integer WIDTH = 800;
    protected static Integer HEIGHT = 600;
    static Integer[][] coords = new Integer[40][30];

    public record CellData(double x, double y, double size) {}

    public static void DrawGrid(GraphicsContext gc) {
        for (int i = 0; i < WIDTH; i += GRID_SIZE) {
            gc.setFill(Color.rgb(48, 48, 48));
            gc.fillRect(i, 0, 1, HEIGHT);
        }
        for (int j = 0; j < HEIGHT; j += GRID_SIZE) {
            gc.setFill(Color.rgb(48, 48, 48));
            gc.fillRect(0, j, WIDTH, 1);
        }
    }

    private static CellData CoordsToCanvas(int gridX, int gridY) {
        return new CellData(
                gridX * GRID_SIZE,
                gridY * GRID_SIZE,
                GRID_SIZE
        );
    }

    public static void DrawCell(GraphicsContext gc, int gridX, int gridY) {
        CellData cell = CoordsToCanvas(gridX, gridY);

        gc.setFill(Color.LIME);
        gc.fillRect(cell.x(), cell.y(), cell.size(), cell.size());
    }

    private static int countNeighbors(int x, int y) {
        int count = 0;
        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                if (i == 0 && j == 0) continue;

                int nx = x + i;
                int ny = y + j;

                if (nx >= 0 && nx < 40 && ny >= 0 && ny < 30) {
                    if (coords[nx][ny] != null && coords[nx][ny] == 1) {
                        count++;
                    }
                }
            }
        }
        return count;
    }

    private static void Core() {
        Integer[][] nextCoords = new Integer[40][30];

        for (int x = 0; x < 40; x++) {
            for (int y = 0; y < 30; y++) {
                int neighbors = countNeighbors(x, y);
                int currentState = (coords[x][y] != null) ? coords[x][y] : 0;

                if (currentState == 1) {

                    nextCoords[x][y] = (neighbors == 2 || neighbors == 3) ? 1 : 0;
                } else {
                    nextCoords[x][y] = (neighbors == 3) ? 1 : 0;
                }
            }
        }
        coords = nextCoords;
    }

    public static void Draw(GraphicsContext gc) {
        gc.setFill(Color.BLACK);
        gc.fillRect(0, 0, WIDTH, HEIGHT);
        DrawGrid(gc);

        Core();

        for (int x = 0; x < 40; x++) {
            for (int y = 0; y < 30; y++) {
                if (coords[x][y] != null && coords[x][y] == 1) {
                    DrawCell(gc, x, y);
                }
            }
        }
    }

}
