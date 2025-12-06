import util.Day;
import util.FileManager;
import util.Filename;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() throws URISyntaxException {
    long joltageTotal = 0;
    FileManager fm = new FileManager(Day.DAY3, Filename.INPUT);
    BufferedReader br = fm.getBufferedReader();
    try {
        String line;
        while ((line = br.readLine()) != null) {
            long currentMaxJoltage = findMaxJoltage(line, 12);
            System.out.println(line + "  : " + currentMaxJoltage);
            joltageTotal += currentMaxJoltage;
            System.out.println(joltageTotal + "  : " + joltageTotal);
            // Process the line as needed

        }
    } catch (IOException e) {
        System.err.println("Error reading file: " + e.getMessage());
    }
    System.out.println("joltageTotal: " + joltageTotal);

}
private long findMaxJoltage(String banks, int batterySize){
    StringBuilder currentBanks = new StringBuilder();
    int maxJoltage = Integer.parseInt(banks.substring(0, 1));
    int maxPosition = 0;
    for (int position = 1; (maxJoltage < 9) && (position + batterySize <= banks.length()); position++){
        int currentBatteryJoltage = Integer.parseInt(banks.substring(position, position+1));
        if (maxJoltage < currentBatteryJoltage) {
            maxJoltage = currentBatteryJoltage;
            maxPosition = position;
        }
    }
    currentBanks.append(maxJoltage);
    if (batterySize > 1){
        currentBanks.append(findMaxJoltage(banks.substring(maxPosition + 1), batterySize -1));
    }
    return Long.parseLong(currentBanks.toString());
}