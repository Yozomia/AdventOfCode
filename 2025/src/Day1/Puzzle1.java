import util.Day;
import util.FileManager;
import util.Filename;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() throws IOException {
    int dialPosition = 50;
    int nbZero = 0;
    FileManager fm = new FileManager(Day.DAY1, Filename.INPUT);
    BufferedReader br = fm.getBufferedReader();
    String line;
    while ((line = br.readLine()) != null) {
        String letter = line.substring(0,1);
        int distance = Integer.parseInt(line.substring(1));
        if ("L".equals(letter)){
            if (dialPosition == 0)
                nbZero -= 1;
            dialPosition -= distance;
            while (dialPosition < 0) {
                dialPosition = 100 + dialPosition;
                nbZero++;
            }
            if (dialPosition == 0){
                nbZero++;
            }
        } else if ("R".equals(letter)){
            dialPosition += distance;
            while (dialPosition >= 100){
                dialPosition = dialPosition - 100;
                nbZero++;
            }
        } else {
            System.err.println("Bad letter value: " + letter);
        }
        System.out.println("line: " + line + " ; dialPosition = " + dialPosition + " ; " + nbZero);
        // Process the line as needed
    }
    System.out.println("nbZero: " + nbZero);

}
