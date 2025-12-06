import Day6.Formula;
import util.Day;
import util.FileManager;
import util.Filename;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() throws URISyntaxException {
    long totalValue = 0;
    FileManager fm = new FileManager(Day.DAY6, Filename.INPUT);
    BufferedReader br = fm.getBufferedReader();
    try {
        String line;
        List<List<String>> lines = new ArrayList<>();
        List<Formula> formulas = new ArrayList<>();
        while ((line = br.readLine()) != null) {
            line = line.trim().replaceAll("\\s+", " ");
            String[] lineArray = line.split(" ");
            List<String> currentLine = Arrays.asList(lineArray);
            lines.add(currentLine);
            // Process the line as needed
        }
        for (int i = 0 ; i < lines.getLast().size() ; i++){
            Formula currentFormula = new Formula(lines.getLast().get(i));
            for (int lineNumber = 0; lineNumber < lines.size() - 1 ; lineNumber++) {
               currentFormula.addValue(Long.parseLong(lines.get(lineNumber).get(i)));
            }
            formulas.add(currentFormula);
        }
        for (Formula currentFormula : formulas){
            totalValue += currentFormula.findTotal();
        }

    } catch (Exception e) {
        System.err.println("Error reading file: " + e.getMessage());
    }
    System.out.println("totalValue: " + totalValue);

}
