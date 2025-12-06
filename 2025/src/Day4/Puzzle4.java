import util.Day;
import util.FileManager;
import util.Filename;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() throws URISyntaxException {
    List<List<Boolean>> rollsGrid = new ArrayList<>();
    FileManager fm = new FileManager(Day.DAY4, Filename.INPUT);
    BufferedReader br = fm.getBufferedReader();
    try {
        String line;
        while ((line = br.readLine()) != null) {
            char[] rolls =  line.toCharArray();
            List<Boolean> rollsLine = new ArrayList<>();
            for (char roll : rolls) rollsLine.add(roll == '@');
            rollsGrid.add(rollsLine);
            // Process the line as needed
        }
    } catch (IOException e) {
        System.err.println("Error reading file: " + e.getMessage());
    }
    System.out.println("Nb Rolls = " + calculateNbRollsAccessed(rollsGrid));

}
private int calculateNbRollsAccessed(List<List<Boolean>> rollsGrid){
    int nbRolls = 0;
    boolean continueClean = true;
    while (continueClean){
        int currentCleanedRolls = calculateNbRollsAccessedAndClean(rollsGrid);
        if (currentCleanedRolls == 0){
            continueClean = false;
        } else {
            nbRolls += currentCleanedRolls;
        }
    }
    return nbRolls;
}

private int calculateNbRollsAccessedAndClean(List<List<Boolean>> rollsGrid){
    int nbRolls = 0;
    for (int noLine = 0; noLine < rollsGrid.size(); noLine++){
        List<Boolean> previousLine = null;
        if (noLine > 0) previousLine = rollsGrid.get(noLine - 1);
        List<Boolean> currentLine = rollsGrid.get(noLine);
        List<Boolean> nextLine = null;
        if (noLine < rollsGrid.size() - 1) nextLine = rollsGrid.get(noLine + 1);
        int noColumn = 0;
        for (Boolean currentRoll : currentLine){
            if (currentRoll) {
                if (validateCurrentRoll(noColumn, previousLine, currentLine, nextLine)){
                    System.out.print("X");
                    currentLine.set(noColumn, false);
                    nbRolls++;
                } else {
                    System.out.print("@");
                }
            } else {
                System.out.print(".");
            }
            noColumn++;
        }
        System.out.println();
    }
    return nbRolls;
}

private boolean validateCurrentRoll(int noColumn, List<Boolean> previousLine, List<Boolean> currentLine, List<Boolean> nextLine){
    int nbAdjacentRolls = 0;
    if (previousLine != null){
        nbAdjacentRolls += calculateNbValidRolls(previousLine, noColumn - 1);
        nbAdjacentRolls += calculateNbValidRolls(previousLine, noColumn);
        nbAdjacentRolls += calculateNbValidRolls(previousLine, noColumn + 1);
    }
    nbAdjacentRolls += calculateNbValidRolls(currentLine, noColumn - 1);
    nbAdjacentRolls += calculateNbValidRolls(currentLine, noColumn + 1);
    if (nextLine != null){
        nbAdjacentRolls += calculateNbValidRolls(nextLine, noColumn - 1);
        nbAdjacentRolls += calculateNbValidRolls(nextLine, noColumn);
        nbAdjacentRolls += calculateNbValidRolls(nextLine, noColumn + 1);
    }
    return nbAdjacentRolls < 4;
}

private int calculateNbValidRolls(List<Boolean> currentLine, int index){
    if ((index >= 0) && (index < currentLine.size()) && currentLine.get(index)){
        return 1;
    } else {
        return 0;
    }
}