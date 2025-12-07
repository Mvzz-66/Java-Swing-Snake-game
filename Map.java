import java.awt.*;

public class Map {
    private int[][] mapGrid = new int[20][20];
    private int cellSize = 30; //dimensione della cella

    public void stampaMap(){
        for (int i = 0; i < mapGrid.length; i++) {
            for (int j = 0; j < mapGrid[0].length; j++) {
                System.out.print("      " + mapGrid[i][j]);
            }
            System.out.println();
        }
    }

    public void addApple(int row, int col){
        this.mapGrid[row][col] = 2;
    }

    public void bodyPartOnTheMap(int row, int col){
        this.mapGrid[row][col] = 1;
    }

    public int[][] getMapGrid() {
        return mapGrid;
    }

    public void setMapGrid(int[][] mapGrid) {
        this.mapGrid = mapGrid;
    }

    public int getCellSize() {
        return cellSize;
    }

    public void setCellSize(int cellSize) {
        this.cellSize = cellSize;
    }


}
