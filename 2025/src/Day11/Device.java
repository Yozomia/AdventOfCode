package Day11;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Device {
    private final String name;
    private final List<String> connectedDevice = new ArrayList<>();

    public Device (String line){
        Pattern pattern = Pattern.compile("^(.*):\\s(.*)");
        Matcher matcher = pattern.matcher(line);
        if (matcher.find()) {
            name = matcher.group(1);
            String[] devices = matcher.group(2).split(" ");
            connectedDevice.addAll(Arrays.stream(devices).toList());
        } else {
            name = "";
        }
    }

    public String getName() {
        return name;
    }

    public List<String> getList(){
        return connectedDevice;
    }

    public String get(Integer index){
        return connectedDevice.get(index);
    }
}
