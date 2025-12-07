import util.Day;
import util.FileManager;
import util.Filename;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() throws IOException {
    this.part1test();
    this.part1();
    this.part2test();
    this.part2();
}

private void part1test() throws IOException {
    System.out.println("******* PART 1 TEST *******");
    FileManager fm = new FileManager(Day.DAY1, Filename.INPUTTEST);
    BufferedReader br = fm.getBufferedReader();
    String line;
    int noLine = 1;
    while ((line = br.readLine()) != null) {
        System.out.println("Line #" + noLine++ + " = " + findFloor(line));
        // Process the line as needed
    }
}

private void part1() throws IOException {
    System.out.println("******* PART 1 *******");
    FileManager fm = new FileManager(Day.DAY1, Filename.INPUT);
    BufferedReader br = fm.getBufferedReader();
    String line;
    int noLine = 1;
    while ((line = br.readLine()) != null) {
        System.out.println("Line #" + noLine++ + " = " + findFloor(line));
        // Process the line as needed
    }
}

private void part2test() throws IOException {
    System.out.println("******* PART 2 TEST *******");
    System.out.println(") = " + findPositionOfFloor(")", -1));
    System.out.println(") = " + findPositionOfFloor("()())", -1));
}

private void part2() throws IOException {
    System.out.println("******* PART 2 *******");
    FileManager fm = new FileManager(Day.DAY1, Filename.INPUT);
    BufferedReader br = fm.getBufferedReader();
    String line;
    int noLine = 1;
    while ((line = br.readLine()) != null) {
        System.out.println("Line #" + noLine++ + " = " + findPositionOfFloor(line, -1));
        // Process the line as needed
    }
}

private int findFloor(String line){
    int currentFloor = 0;
    for (int charNo = 0; charNo < line.length() ; charNo++){
        if (line.charAt(charNo) == '('){
            currentFloor++;
        } else if  (line.charAt(charNo) == ')'){
            currentFloor--;
        } else {
            throw new RuntimeException("Invalid character : " + line.charAt(charNo));
        }
    }
    return currentFloor;
}

private int findPositionOfFloor(String line, int floorNumber){
    int currentFloor = 0;
    for (int charNo = 0; charNo < line.length() ; charNo++){
        if (line.charAt(charNo) == '('){
            currentFloor++;
        } else if  (line.charAt(charNo) == ')'){
            currentFloor--;
        } else {
            throw new RuntimeException("Invalid character : " + line.charAt(charNo));
        }
        if (currentFloor == floorNumber){
            return charNo+1;
        }
    }
    return -1;
}
