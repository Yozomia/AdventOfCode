import Day6.Formula;
import util.Day;
import util.FileManager;
import util.Filename;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() throws IOException {
    part1(new FileManager(Day.DAY7, Filename.INPUTTEST));
    part1(new FileManager(Day.DAY7, Filename.INPUT));
    part2(new FileManager(Day.DAY7, Filename.INPUTTEST));
    part2(new FileManager(Day.DAY7, Filename.INPUT));
}

private void addToListIfNotExist(List<Integer> listBeam, Integer beam){
    if (!listBeam.contains(beam)){
        listBeam.add(beam);
    }
}

private void part1(FileManager fm) throws IOException {
    System.out.println("******* PART 1 *******");
    BufferedReader br = fm.getBufferedReader();
    String line;
    int nbSplit = 0;
    List<Integer> previousListBeam = null;
    while ((line = br.readLine()) != null) {
        if (previousListBeam == null){
            //First Line
            previousListBeam = new ArrayList<>();
            previousListBeam.add(line.indexOf("S"));
        } else {
            List<Integer> newListBeam = new ArrayList<>();
            for (Integer beam: previousListBeam){
                if (line.charAt(beam) == '.'){
                    addToListIfNotExist(newListBeam, beam);
                } else if (line.charAt(beam) == '^') {
                    nbSplit++;
                    addToListIfNotExist(newListBeam, beam-1);
                    addToListIfNotExist(newListBeam, beam+1);
                }
            }
            previousListBeam = newListBeam;
        }
    }
    System.out.println("nbSplit = " + nbSplit);
}

private void part2(FileManager fm) throws IOException {
    System.out.println("******* PART 2 *******");
    BufferedReader br = fm.getBufferedReader();
    String line;

    Map<String, Long> cache = new HashMap<>();
    List<String> listLine = new ArrayList<>();
    List<Integer> previousListBeam = null;
    while ((line = br.readLine()) != null) {
        listLine.add(line);
    }
    long nbSplit = calculateNumberOfPossibilities(cache, listLine, 1, listLine.getFirst().indexOf("S"), 0);
    System.out.println("nbSplit = " + nbSplit);
}

private long calculateNumberOfPossibilities(Map<String, Long> cache, List<String> listLine, int currentLine, int beam, long nbSplit){
    String key = currentLine + ":" + beam;
    if (cache.containsKey(key)){
        return cache.get(key);
    }
    if (currentLine < listLine.size()) {
        if (listLine.get(currentLine).charAt(beam) == '.') {
            nbSplit = nbSplit + calculateNumberOfPossibilities(cache, listLine, currentLine + 1, beam, 0);
        } else if (listLine.get(currentLine).charAt(beam) == '^') {
            nbSplit = nbSplit + calculateNumberOfPossibilities(cache, listLine, currentLine + 1, beam - 1, 0);
            nbSplit = nbSplit + calculateNumberOfPossibilities(cache, listLine, currentLine + 1, beam + 1, 0);
        }
    } else {
        return 1;
    }
    cache.put(key, nbSplit);
    return nbSplit;
}