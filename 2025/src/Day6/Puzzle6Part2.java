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
        List<String> lines = new ArrayList<>();
        List<Formula> formulas = new ArrayList<>();
        while ((line = br.readLine()) != null) {
            lines.add(line);
            // Process the line as needed
        }

        Formula currentFormula = new Formula();

        for (int charNb = getMaxSize(lines) - 1 ; charNb >= 0  ; charNb--){
             StringBuilder currentString = new StringBuilder();
             for (int noLine = 0 ; noLine < lines.size() - 1; noLine++){
                 if (charNb < lines.get(noLine).length()) {
                     currentString.append(lines.get(noLine).charAt(charNb));
                 }
             }
             if (!currentString.toString().trim().isEmpty()){
                currentFormula.addValue(Long.parseLong(currentString.toString().trim()));
                }
             if (charNb < lines.getLast().length()) {
                 String currentOperator = Character.toString(lines.getLast().charAt(charNb));
                 if (!" ".equals(currentOperator)) {
                     currentFormula.setOperator(currentOperator);
                     formulas.add(currentFormula);
                     currentFormula = new Formula();
                 }
             }
        }
        for (Formula formula : formulas){
            totalValue = totalValue + formula.findTotal();
        }

    } catch (Exception e) {
        System.err.println("Error reading file: " + e.getMessage());
    }
    System.out.println("totalValue: " + totalValue);

}

private int getMaxSize(List<String> lines){
    int maxSize = 0;
    for (String line : lines){
        maxSize = Integer.max(maxSize, line.length());
    }
    return maxSize;
}
