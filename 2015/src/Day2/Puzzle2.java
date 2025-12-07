import Day2.Present;
import util.Day;
import util.FileManager;
import util.Filename;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() throws IOException {
    this.part1test();
    this.part1();
    this.part2test();
    this.part2();
}

private void part1test() throws IOException {
    System.out.println("******* PART 1 TEST *******");
    FileManager fm = new FileManager(Day.DAY2, Filename.INPUTTEST);
    BufferedReader br = fm.getBufferedReader();
    String line;
    int noLine = 1;
    while ((line = br.readLine()) != null) {
        Present currentPresent = new Present(line);
        System.out.println("Line #" + noLine++ + "(" + line + ") = " + currentPresent.getWrappingPaperDimension());
        // Process the line as needed
    }
}

private void part1() throws IOException {
    System.out.println("******* PART 1 *******");
    FileManager fm = new FileManager(Day.DAY2, Filename.INPUT);
    BufferedReader br = fm.getBufferedReader();
    String line;
    int noLine = 1;
    int totalWrappingPaperDimension = 0;
    while ((line = br.readLine()) != null) {
        Present currentPresent = new Present(line);
        System.out.println("Line #" + noLine++ + "(" + line + ") = " + currentPresent.getWrappingPaperDimension());
        totalWrappingPaperDimension += currentPresent.getWrappingPaperDimension();
        // Process the line as needed
    }
    System.out.println("totalWrappingPaperDimension = " + totalWrappingPaperDimension);
}

private void part2test() throws IOException {
    System.out.println("******* PART 2 TEST *******");
    System.out.println("2x3x4 = " + (new Present("2x3x4")).getWrappingPaperPerimeter());
    System.out.println("1x1x10 = " +(new Present("1x1x10")).getWrappingPaperPerimeter());
}

private void part2() throws IOException {
    System.out.println("******* PART 2 *******");
    FileManager fm = new FileManager(Day.DAY2, Filename.INPUT);
    BufferedReader br = fm.getBufferedReader();
    String line;
    int noLine = 1;
    int totalWrappingPaperDimension = 0;
    while ((line = br.readLine()) != null) {
        Present currentPresent = new Present(line);
        System.out.println("Line #" + noLine++ + "(" + line + ") = " + currentPresent.getWrappingPaperPerimeter());
        totalWrappingPaperDimension += currentPresent.getWrappingPaperPerimeter();
        // Process the line as needed
    }
    System.out.println("totalWrappingPaperDimension = " + totalWrappingPaperDimension);
}

