import Day10.Calculator;
import Day10.Joltage;
import Day10.Machine;
import Day6.Formula;
import util.Day;
import util.FileManager;
import util.Filename;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() throws IOException {
    //part1(new FileManager(Day.DAY10, Filename.INPUTTEST));
    //part1(new FileManager(Day.DAY10, Filename.INPUT));
    //part2(new FileManager(Day.DAY10, Filename.INPUTTEST));
    //part2(new FileManager(Day.DAY10, Filename.INPUT));
    //part3(new FileManager(Day.DAY10, Filename.INPUTTEST));
    part3(new FileManager(Day.DAY10, Filename.INPUT));
}



private void part1(FileManager fm) throws IOException {

    BufferedReader br = fm.getBufferedReader();
    String line;
    int numberOfButtonsPart1 = 0;
    int numberOfButtonsPart2 = 0;
    while ((line = br.readLine()) != null) {
        Machine currentMachine = new Machine(line);
        numberOfButtonsPart1 += currentMachine.calculateLowerNumberOfButton();
    }
    System.out.println("numberOfButtonsPart1 = " + numberOfButtonsPart1);
}

//private void part2(FileManager fm) throws IOException {
//
//    BufferedReader br = fm.getBufferedReader();
//    String line;
//    int numberOfButtonsPart2 = 0;
//    while ((line = br.readLine()) != null) {
//        Machine currentMachine = new Machine(line);
//        numberOfButtonsPart2 += currentMachine.calculateLowerNumberOfButtonForJoltage();
//    }
//    System.out.println("numberOfButtonsPart2 = " + numberOfButtonsPart2);
//}

private void part3(FileManager fm) throws IOException {

    BufferedReader br = fm.getBufferedReader();
    String line;
    //long numberOfButtonsPart2 = 75+104+250+26+94+51;
    List<Machine> machineList = new ArrayList<>();
    long numberOfButtonsPart2 = 0;
    while ((line = br.readLine()) != null) {
        Machine currentMachine = new Machine(line);
        currentMachine.startCalculatorThread();
        machineList.add(currentMachine);
    }
    for (Machine currentMachine: machineList){
        numberOfButtonsPart2 += currentMachine.getCalculatorResult();
    }
    System.out.println("numberOfButtonsPart2 = " + numberOfButtonsPart2);
}
