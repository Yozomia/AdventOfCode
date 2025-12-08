import Day6.Formula;
import Day8.Circuit;
import Day8.Connection;
import Day8.JunctionBox;
import util.Day;
import util.FileManager;
import util.Filename;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() throws IOException {
    part1(new FileManager(Day.DAY8, Filename.INPUTTEST), 10, 3);
    part1(new FileManager(Day.DAY8, Filename.INPUT), 1000, 3);
    part2(new FileManager(Day.DAY8, Filename.INPUTTEST));
    part2(new FileManager(Day.DAY8, Filename.INPUT));
}



private void part1(FileManager fm, int numberConnections, int numberOfCircuit) throws IOException {
    System.out.println("******* PART 1 *******");
    BufferedReader br = fm.getBufferedReader();
    String line;
    List<JunctionBox> junctionBoxList = new ArrayList<>();
    while ((line = br.readLine()) != null) {
        junctionBoxList.add(new JunctionBox(line));
    }
    List<Connection> connectionList = createSortedListOfConnection(junctionBoxList);
    System.out.println("Production = " + calculateProduction(connectionList, numberConnections, numberOfCircuit));
}

private List<Connection> createSortedListOfConnection(List<JunctionBox> junctionBoxList){
    List<Connection> connectionList = new ArrayList<>();
    for (int i = 0; i < junctionBoxList.size() - 1; i++){
        for (int j = i + 1; j < junctionBoxList.size(); j++) {
            connectionList.add(new Connection(junctionBoxList.get(i), junctionBoxList.get(j)));
        }
    }
    Collections.sort(connectionList);
    return connectionList;
}

private int calculateProduction(List<Connection> connectionList, int numberConnections, int numberOfCircuit){
    List<Circuit> circuitList = createSortedCircuitList(connectionList, numberConnections);
    int production = 1;
    for (int i = 0; i < numberOfCircuit; i++){
        production = production * circuitList.get(i).size();
    }
    return production;
}

private List<Circuit> createSortedCircuitList(List<Connection> connectionList, int numberConnections){
    List<Circuit> circuitList = new ArrayList<>();
    for (int i = 0 ; i < numberConnections ; i++){
        Connection currentConnection = connectionList.get(i);
        if (!currentConnection.isConnected()){
            Circuit currentCircuit = new Circuit();
            currentCircuit.add(currentConnection);
            circuitList.add(currentCircuit);
        } else {
            if (currentConnection.numberOfConnected() == 2){
                if (currentConnection.getBoxes().getFirst().getConnectedCircuit() != currentConnection.getBoxes().getLast().getConnectedCircuit()){
                    currentConnection.getBoxes().getFirst().getConnectedCircuit().merge(currentConnection.getBoxes().getLast().getConnectedCircuit());
                }
            } else {
                currentConnection.getConnectedCircuit().add(currentConnection);
            }

        }
    }
    Collections.sort(circuitList);
    return circuitList;
}

private void part2(FileManager fm) throws IOException {
    System.out.println("******* PART 2 *******");
    BufferedReader br = fm.getBufferedReader();
    String line;
    List<JunctionBox> junctionBoxList = new ArrayList<>();
    while ((line = br.readLine()) != null) {
        junctionBoxList.add(new JunctionBox(line));
    }
    List<Connection> connectionList = createSortedListOfConnection(junctionBoxList);
    System.out.println("Production = " + calculateXFrom2LastConnections(connectionList, junctionBoxList.size()));
}

private long calculateXFrom2LastConnections(List<Connection> connectionList, int numberOfJunctionSize){
    for (int i = 0 ; i < connectionList.size() ; i++){
        Connection currentConnection = connectionList.get(i);
        if (!currentConnection.isConnected()){
            Circuit currentCircuit = new Circuit();
            currentCircuit.add(currentConnection);
        } else {
            if (currentConnection.numberOfConnected() == 2){
                if (currentConnection.getBoxes().getFirst().getConnectedCircuit() != currentConnection.getBoxes().getLast().getConnectedCircuit()){
                    currentConnection.getBoxes().getFirst().getConnectedCircuit().merge(currentConnection.getBoxes().getLast().getConnectedCircuit());
                }
            } else {
                currentConnection.getConnectedCircuit().add(currentConnection);
            }
            if (currentConnection.getBoxes().getFirst().getConnectedCircuit().size() == numberOfJunctionSize){
                return currentConnection.multiplyX();
            }
        }
    }
    return 0;
}