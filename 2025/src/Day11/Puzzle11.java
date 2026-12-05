import Day11.Device;
import Day6.Formula;
import util.Day;
import util.FileManager;
import util.Filename;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() throws IOException {
    part1(new FileManager(Day.DAY11, Filename.INPUTTEST));
    part1(new FileManager(Day.DAY11, Filename.INPUT));
    part2(new FileManager(Day.DAY11, Filename.INPUTTEST2));
    part2(new FileManager(Day.DAY11, Filename.INPUT));
}



private void part1(FileManager fm) throws IOException {
    System.out.println("******* PART 1 *******");
    BufferedReader br = fm.getBufferedReader();
    String line;
    int nbSplit = 0;
    HashMap<String, Device> devices = new HashMap<>();
    while ((line = br.readLine()) != null) {
        Device currentDevice = new Device(line);
        devices.put(currentDevice.getName(), currentDevice);
    }
    System.out.println("part1 = " + calculateNumberOfPath(devices));
}

private long calculateNumberOfPath(HashMap<String, Device> devices){
    return calculateNumberOfPath(devices, "you", 0);
}

private long calculateNumberOfPath(HashMap<String, Device> devices, String name, long nbPath) {
    if ("out".equals(name)) {
        return ++nbPath;
    } else {
        Device currentDevice = devices.get(name);
        for (String currentName : currentDevice.getList()) {
            nbPath = calculateNumberOfPath(devices, currentName, nbPath);
        }
        return nbPath;
    }
}

private void part2(FileManager fm) throws IOException {
    System.out.println("******* PART 2 *******");
    BufferedReader br = fm.getBufferedReader();
    String line;
    HashMap<String, Device> devices = new HashMap<>();
    while ((line = br.readLine()) != null) {
        Device currentDevice = new Device(line);
        devices.put(currentDevice.getName(), currentDevice);
    }
    System.out.println("part2 = " + calculateNumberOfPath2(devices));
}

private long calculateNumberOfPath2(HashMap<String, Device> devices){
    Map<String, Long> cache = new HashMap<>();
    long test = calculateNumberOfPath2(cache, devices, "svr", 0, false, false, "svr");
    return test;
}

private long calculateNumberOfPath2(Map<String, Long> cache, Map<String, Device> devices, String name, long nbPath, boolean hasDAC, boolean hasFFT, String path) {
    String key = name + convertToStringKey(hasDAC) + convertToStringKey(hasFFT);
    //hasDAC = hasDAC || "dac".equals(name);
    //hasFFT = hasFFT || "fft".equals(name);
    if ("out".equals(name)) {
        if (hasDAC && hasFFT) {
            System.out.println(path + " / " + key + ":" + 1);
            return ++nbPath;
        } else {
            return 0;
        }
    } else {
        if (cache.containsKey(key)){
            System.out.println(path + " / " + key + ":" + cache.get(key));
            return cache.get(key);
        }
        Device currentDevice = devices.get(name);
        if (currentDevice.getList().isEmpty()){
            return 0;
        }
        for (String currentName : currentDevice.getList()) {
           nbPath = nbPath + calculateNumberOfPath2(cache, devices, currentName, 0, hasDAC || "dac".equals(currentName), hasFFT || "fft".equals(currentName), path + "-" + currentName) ;
        }
        cache.put(key, nbPath);
        //System.out.println(path + " / " + key + " = " + nbPath);
        return nbPath;
    }
}

private String convertToStringKey(boolean value){
    if (value)
        return " Y";
    else
        return " N";
}