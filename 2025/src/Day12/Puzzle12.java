import Day6.Formula;
import util.Day;
import util.FileManager;
import util.Filename;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() throws IOException {
    part1(new FileManager(Day.DAY12, Filename.INPUTTEST));
    part1(new FileManager(Day.DAY12, Filename.INPUT));
    //part2(new FileManager(Day.DAY12, Filename.INPUTTEST));
    //part2(new FileManager(Day.DAY12, Filename.INPUT));
}



private void part1(FileManager fm) throws IOException {
    System.out.println("******* PART 1 *******");
    BufferedReader br = fm.getBufferedReader();
    String line;
    int nbValidGrid = 0;
    HashMap<Integer, Integer> numberOfGift = new HashMap<>();
    while ((line = br.readLine()) != null) {
        if (line.endsWith(":")) {
            String number = line.substring(0,line.length()-1);
            Integer giftNumber = Integer.parseInt(number);
            int nbGift = 0;
            while (((line = br.readLine()) != null) && !line.isEmpty()) {
                for (char value : line.toCharArray()){
                    if (value == '#'){
                        nbGift++;
                    }
                }
            }
            numberOfGift.put(giftNumber, nbGift);
        } else if (line.contains("x")){
            String[] splitLine = line.split(": ");
            String[] gridDimension = splitLine[0].split("x");
            String[] GiftArray = splitLine[1].split(" ");
            int gridSize = Integer.parseInt(gridDimension[0]) * Integer.parseInt(gridDimension[1]);
            int totalOfGift = 0;
            for (int i = 0; i < GiftArray.length; i++){
                int nbGift = Integer.parseInt(GiftArray[i]);
                totalOfGift = totalOfGift + nbGift * numberOfGift.get(i);
            }
            if (totalOfGift < gridSize){
                nbValidGrid++;
            }
        }
    }
    System.out.println("nbValidGrid = " + nbValidGrid);
}

private void part2(FileManager fm) throws IOException {
    System.out.println("******* PART 2 *******");
    BufferedReader br = fm.getBufferedReader();
    String line;
    long nbSplit = 0L;
    Map<String, Long> cache = new HashMap<>();
    List<String> listLine = new ArrayList<>();
    List<Integer> previousListBeam = null;
    while ((line = br.readLine()) != null) {
        listLine.add(line);
    }
    //long nbSplit = calculateNumberOfPossibilities(cache, listLine, 1, listLine.getFirst().indexOf("S"), 0);
    System.out.println("nbSplit = " + nbSplit);
}