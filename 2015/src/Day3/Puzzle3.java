import Day2.Present;
import Day3.House;
import util.Day;
import util.FileManager;
import util.Filename;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() throws IOException {
    part1test();
    part1();
    part2test();
    part2();
}

private void part1test() throws IOException {
    System.out.println("******* PART 1 TEST *******");
    FileManager fm = new FileManager(Day.DAY3, Filename.INPUTTEST);
    BufferedReader br = fm.getBufferedReader();
    String line;
    int noLine = 1;
    while ((line = br.readLine()) != null) {
        System.out.println(line + " = " + calculateNumberOfHouseVisited(line, 1));
    }
}

private void part1() throws IOException {
    System.out.println("******* PART 1 *******");
    FileManager fm = new FileManager(Day.DAY3, Filename.INPUT);
    BufferedReader br = fm.getBufferedReader();
    String line;
     int totalNbHouse = 0;
    while ((line = br.readLine()) != null) {
        int nbHouse = calculateNumberOfHouseVisited(line, 1);
        totalNbHouse += nbHouse;
    }
    System.out.println("totalNbHouse = " + totalNbHouse);
}

private void part2test() throws IOException {
    System.out.println("******* PART 2 TEST *******");
    FileManager fm = new FileManager(Day.DAY3, Filename.INPUTTEST);
    BufferedReader br = fm.getBufferedReader();
    String line;
    int noLine = 1;
    while ((line = br.readLine()) != null) {
        System.out.println(line + " = " + calculateNumberOfHouseVisited(line, 2));
    }
}

private void part2() throws IOException {
    System.out.println("******* PART 2 *******");
    FileManager fm = new FileManager(Day.DAY3, Filename.INPUT);
    BufferedReader br = fm.getBufferedReader();
    String line;
    int totalNbHouse = 0;
    while ((line = br.readLine()) != null) {
        int nbHouse = calculateNumberOfHouseVisited(line, 2);
        totalNbHouse += nbHouse;
    }
    System.out.println("totalNbHouse = " + totalNbHouse);
}

private int calculateNumberOfHouseVisited(String line, int nbSanta){
    Map<String, House> listVisitedHouses = new HashMap<>();
    House initialHouse = new House(0,0);
    listVisitedHouses.put(initialHouse.coordinate(), initialHouse);
    List<String> lastHouse = new ArrayList<>();
    for (int noSanta = 0 ; noSanta < nbSanta; noSanta++){
        lastHouse.add(initialHouse.coordinate());
    }
    for (int i = 0  ; i < line.length() ; ){
        for (int noSanta = 0 ; noSanta < nbSanta ; noSanta++) {
            char direction = line.charAt(i++);
            House newHouse = moveToNextHouse(listVisitedHouses.get(lastHouse.get(noSanta)), direction);
            if (!listVisitedHouses.containsKey(newHouse.coordinate())) {
                listVisitedHouses.put(newHouse.coordinate(), newHouse);
            }
            lastHouse.set(noSanta, newHouse.coordinate());
        }
    }
    return listVisitedHouses.size();
}

private House moveToNextHouse(House previousHouse, char direction){
    int coord_NS = previousHouse.getCoordinateNorthSouth();
    int coord_EW = previousHouse.getCoordinateEastWest();
    switch (direction) {
        case '^':
            coord_NS++;
            break;
        case 'v':
            coord_NS--;
            break;
        case '<':
            coord_EW--;
            break;
        case '>':
            coord_EW++;
            break;
    }
    return new House(coord_NS, coord_EW);

}

