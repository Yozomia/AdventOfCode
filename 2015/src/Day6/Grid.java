package Day6;

public class Grid {
    private Light[][] grid;
    private int maxLine;
    private int maxColumn;

    public Grid(){
        this(1000, 1000);
    }

    public Grid(int nbLine, int nbColumn){
        grid = new Light[nbLine][nbColumn];
        this.maxLine = nbLine;
        this.maxColumn = nbColumn;
    }

    public void performAction(Action action, int line1, int column1, int line2, int column2){
        for (int line = Integer.min(line1, line2); line <= Integer.max(line1, line2); line++){
            for (int column = Integer.min(column1, column2); column <= Integer.max(column1, column2); column++){
                if (grid[line][column] == null){
                    grid[line][column] = new Light();
                }
                grid[line][column].performAction(action);
            }
        }
    }

    public long calculateNumberOfLightOn(){
        long numberOfLightOn = 0;
        for (int line = 0; line < maxLine; line++){
            for (int column = 0; column < maxColumn; column++){
                if (grid[line][column] != null) {
                    numberOfLightOn += grid[line][column].lightOnValue();
                }
            }
        }
        return numberOfLightOn;
    }
}
