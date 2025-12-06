import Day5.FreshRange;
import util.Day;
import util.FileManager;
import util.Filename;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() throws URISyntaxException {
    int nbFreshIngredient = 0;
    List<FreshRange> listFreshIngredient = new ArrayList<>();
    FileManager fm = new FileManager(Day.DAY5, Filename.INPUT);
    BufferedReader br = fm.getBufferedReader();
    try {
        String line;
        boolean isIngredientRange = true;
        while ((line = br.readLine()) != null) {
            if ("".equals(line)){
                System.out.println("SKIP EMPTY LINE ");
                isIngredientRange = false;
            } else if (isIngredientRange){
                listFreshIngredient.add(new FreshRange(line));
            } else {
                if (isInCurrentList(listFreshIngredient, Long.parseLong(line))) {
                    nbFreshIngredient++;
                }
            }
            // Process the line as needed
        }
    } catch (Exception e) {
        System.err.println("Error reading file: " + e.getMessage());
    }
    System.out.println("nbFreshIngredient: " + nbFreshIngredient);
    System.out.println("nbFreshIngredient in range: " + calcultateNbFrechIngredientInRange(listFreshIngredient));
}

private boolean isInCurrentList(List<FreshRange> listFreshIngredient, long ingredient){
    for (FreshRange currentRange : listFreshIngredient){
        if (currentRange.contains(ingredient)){
            return true;
        }
    }
    return false;
}

private long calcultateNbFrechIngredientInRange(List<FreshRange> listFreshIngredient){
    Collections.sort(listFreshIngredient);
    long nbFreshIngredient = 0;
    List<FreshRange> listOfUsedRange = new ArrayList<>();
    for (FreshRange currentRange : listFreshIngredient){
        long start = currentRange.getStartNumber();
        long end = currentRange.getEndNumber();
        FreshRange newRange;
        boolean skipCurrentRange = false;
        System.out.println("currentRange: " + currentRange.getStartNumber() + "-" + currentRange.getEndNumber());
        if (isInCurrentList(listOfUsedRange,start)){
            if (isInCurrentList(listOfUsedRange,end)){
                skipCurrentRange = true;
            } else {
                start = listOfUsedRange.getLast().getEndNumber() + 1;
            }
        }
        if (!skipCurrentRange){
            newRange = new FreshRange(start, end);
            System.out.println("newRange: " + newRange.getStartNumber() + "-" + newRange.getEndNumber());
            nbFreshIngredient += newRange.getNbIngredients();
            listOfUsedRange.add(newRange);
        }
    }
    return nbFreshIngredient;
}