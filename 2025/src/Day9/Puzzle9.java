import Day9.Grid;
import Day9.Light;
import Day9.Square;
import util.Day;
import util.FileManager;
import util.Filename;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() throws IOException {
    part1(new FileManager(Day.DAY9, Filename.INPUTTEST));
    part1(new FileManager(Day.DAY9, Filename.INPUT));
    part2(new FileManager(Day.DAY9, Filename.INPUTTEST));
    part2(new FileManager(Day.DAY9, Filename.INPUT));
}



private void part1(FileManager fm) throws IOException {
    System.out.println("******* PART 1 *******");
    BufferedReader br = fm.getBufferedReader();
    String line;
    int nbSplit = 0;
    List<Light> redlightList = new ArrayList<>();
    while ((line = br.readLine()) != null) {
        redlightList.add(new Light(line));
    }
    List<Square> squareList = createSortedListofSquare(redlightList);
    System.out.println("Biggest Square = " + squareList.getFirst().getNumberOfSquare());
    System.out.println("Smallest Square = " + squareList.getLast().getNumberOfSquare());
}

private List<Square> createSortedListofSquare(List<Light> lightList){
    List<Square> squareList = new ArrayList<>();
    for (int i = 0; i < lightList.size() - 1; i++){
        for (int j = i + 1; j < lightList.size(); j++) {
            squareList.add(new Square(lightList.get(i), lightList.get(j)));
        }
    }
    Collections.sort(squareList);
    return squareList;
}


private void part2(FileManager fm) throws IOException {
    System.out.println("******* PART 2 *******");
    BufferedReader br = fm.getBufferedReader();
    String line;
    int nbSplit = 0;
    List<Light> redlightList = new ArrayList<>();
    while ((line = br.readLine()) != null) {
        redlightList.add(new Light(line));
    }
    List<Square> squareList = createSortedListofSquare(redlightList);

    System.out.println("Biggest Square = " + findBiggestSquare(squareList, redlightList));
    System.out.println("Smallest Square = " + squareList.getLast().getNumberOfSquare());
}

private Grid createGreenLigntGrid(List<Light> redlightList){
    Grid greenLightGrid = new Grid();
    for (int i = 0; i < redlightList.size() - 1; i++){
        for (int j = i + 1; j < redlightList.size(); j++) {
            if (redlightList.get(i).getLine() == redlightList.get(j).getLine()){
                generateColumnGreenLight(greenLightGrid, redlightList.get(i).getLine(), redlightList.get(i).getColumn(), redlightList.get(j).getColumn());
            } else if (redlightList.get(i).getColumn() == redlightList.get(j).getColumn()){
                generateLineGreenLight(greenLightGrid, redlightList.get(i).getColumn(), redlightList.get(i).getLine(), redlightList.get(j).getLine());
            }
        }
    }
    return greenLightGrid;
}

private void generateColumnGreenLight(Grid greenLightGrid, Long currentLine, Long firstColumn, Long lastColumn){
    for (long column = Long.min(firstColumn, lastColumn); column < Long.max(firstColumn, lastColumn); column++){
        greenLightGrid.addLight(currentLine, column);
    }
}

private void generateLineGreenLight(Grid greenLightGrid, Long currentColumn, Long firstLine, Long lastLine) {
    for (long line = Long.min(firstLine, lastLine); line < Long.max(firstLine, lastLine); line++) {
        greenLightGrid.addLight(line, currentColumn);
    }
}

private long findBiggestSquare(List<Square> squareList, List<Light> redlightList){
    Grid greenLightGrid = createGreenLigntGrid(redlightList);
    for (Square currentSquare : squareList){
        if (isValidPerimeter(currentSquare, greenLightGrid)){
            System.out.println("Biggest Square = " + currentSquare.toString());
            return currentSquare.getNumberOfSquare();
        }
    }
    return 0;
}

private boolean isValidSquare(Square currentSquare, Grid greenLightGrid){
    for (long line = currentSquare.minLine(); line < currentSquare.maxLine(); line++){
        for (long column = currentSquare.minColumn(); column < currentSquare.maxColumn(); column++){
            if (!greenLightGrid.validateLight(line, column)){
                return false;
            }
        }
    }
    return true;
}

private boolean isValidCorner(Square currentSquare, Grid greenLightGrid){
    boolean side1 = greenLightGrid.validateLight(currentSquare.minLine(), currentSquare.minColumn());
    boolean side2 = greenLightGrid.validateLight(currentSquare.minLine(), currentSquare.maxColumn());
    boolean side3 = greenLightGrid.validateLight(currentSquare.maxLine(), currentSquare.minColumn());;
    boolean side4 = greenLightGrid.validateLight(currentSquare.maxLine(), currentSquare.maxColumn());
    return side1 && side2 && side3 && side4;
}

private boolean isValidPerimeter(Square currentSquare, Grid greenLightGrid){
    boolean side1 = isValidLine(greenLightGrid, currentSquare.minLine(), currentSquare.minColumn(), currentSquare.maxColumn());
    boolean side2 = isValidLine(greenLightGrid, currentSquare.maxLine(), currentSquare.minColumn(), currentSquare.maxColumn());
    boolean side3 = isValidColumn(greenLightGrid, currentSquare.minColumn(), currentSquare.minLine(), currentSquare.maxLine());
    boolean side4 = isValidColumn(greenLightGrid, currentSquare.maxColumn(), currentSquare.minLine(), currentSquare.maxLine());
    return side1 && side2 && side3 && side4;
}

private boolean isValidLine(Grid greenLightGrid, Long currentLine, Long firstColumn, Long lastColumn){
    for (long column = Long.min(firstColumn, lastColumn); column < Long.max(firstColumn, lastColumn); column++){
        if (!greenLightGrid.validateLight(currentLine, column)){
            return false;
        }
    }
    return true;
}

private boolean isValidColumn(Grid greenLightGrid, Long currentColumn, Long firstLine, Long lastLine) {
    for (long line = Long.min(firstLine, lastLine); line < Long.max(firstLine, lastLine); line++) {
        if (!greenLightGrid.validateLight(line, currentColumn)){
            return false;
        }
    }
    return true;
}