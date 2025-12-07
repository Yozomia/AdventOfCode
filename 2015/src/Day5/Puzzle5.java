import Day5.Validator;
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
    FileManager fm = new FileManager(Day.DAY5, Filename.INPUTTEST);
    BufferedReader br = fm.getBufferedReader();
    String line;
    int noLine = 1;
    while ((line = br.readLine()) != null) {
        System.out.println(line + " = " + Validator.part1Validator(line));
    }
}

private void part1() throws IOException {
    System.out.println("******* PART 1 *******");
    FileManager fm = new FileManager(Day.DAY5, Filename.INPUT);
    BufferedReader br = fm.getBufferedReader();
    String line;
    int totalNiceWord = 0;
    while ((line = br.readLine()) != null) {
        if (Validator.part1Validator(line)){
            System.out.println(line + " = " + Validator.containsVowels(line, 3) + ";" + Validator.containsLettersChain(line, 1, 2, 1) + ";" + !Validator.containsInvalidString(line, 1));
            totalNiceWord++;
        }
    }
    System.out.println("totalNiceWord = " + totalNiceWord);
}

private void part2test() throws IOException {
    System.out.println("******* PART 2 TEST *******");
    System.out.println("qjhvhtzxzqqjkmpb = " + Validator.part2Validator("qjhvhtzxzqqjkmpb"));
    System.out.println("xxyxx = " + Validator.part2Validator("xxyxx"));
    System.out.println("uurcxstgmygtbstg = " + Validator.part2Validator("uurcxstgmygtbstg"));
    System.out.println("ieodomkazucvgmuy = " + Validator.part2Validator("ieodomkazucvgmuy"));
}

private void part2() throws IOException {
    System.out.println("******* PART 1 *******");
    FileManager fm = new FileManager(Day.DAY5, Filename.INPUT);
    BufferedReader br = fm.getBufferedReader();
    String line;
    int totalNiceWord = 0;
    while ((line = br.readLine()) != null) {
        if (Validator.part2Validator(line)){
            System.out.println(line + " = " + Validator.step2Validation1(line) + ";" + Validator.step2Validation2(line));
            totalNiceWord++;
        }
    }
    System.out.println("totalNiceWord = " + totalNiceWord);
}