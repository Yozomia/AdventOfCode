import Day6.Action;
import Day6.Grid;
import util.Day;
import util.FileManager;
import util.Filename;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() throws IOException {
    FileManager fm = new FileManager(Day.DAY6, Filename.INPUT);
    BufferedReader br = fm.getBufferedReader();
    String line;
    Grid grid = new Grid(1000, 1000);
    while ((line = br.readLine()) != null) {
        Pattern pattern = Pattern.compile("^(.{6,8})\\s(\\d{1,3}),(\\d{1,3}) through (\\d{1,3}),(\\d{1,3})$");
        Matcher matcher = pattern.matcher(line);
        if (matcher.find())
        {
            Action action = returnAction(matcher.group(1).toUpperCase());
            int line1 = Integer.parseInt(matcher.group(2));
            int column1 = Integer.parseInt(matcher.group(3));
            int line2 = Integer.parseInt(matcher.group(4));
            int column2 = Integer.parseInt(matcher.group(5));
            grid.performAction(action, line1, column1, line2, column2);
        }
        // Process the line as needed
    }
    System.out.println("NumberOfLightOn = " + grid.calculateNumberOfLightOn());
}

private Action returnAction(String action){
    if ("TURN ON".equals(action)) return Action.TURN_ON;
    else if ("TURN OFF".equals(action)) return Action.TURN_OFF;
    else return Action.TOGGLE;
}
