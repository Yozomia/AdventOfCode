package Day9;

import java.util.HashMap;
import java.util.Map;

public class Grid {
    private final Map<Long, Long> minColumn = new HashMap<>();
    private final Map<Long, Long> maxColumn = new HashMap<>();

    public void addLight(Light currentLight) {
        this.addLight(currentLight.getLine(), currentLight.getColumn());
    }

    public void addLight(Long line, Long column) {
        if (!minColumn.containsKey(line)) {
            minColumn.put(line, column);
            maxColumn.put(line, column);
        } else {
            if (minColumn.get(line) > column) {
                minColumn.put(line, column);
            } else if (maxColumn.get(line) < column) {
                maxColumn.put(line, column);
            }
        }
    }

    public boolean validateLight(Light currentLight){
        return this.validateLight(currentLight.getLine(), currentLight.getColumn());
    }

    public boolean validateLight(Long line, Long column){
        if (!minColumn.containsKey(line)){
            return false;
        } else {
            if (minColumn.get(line) > column){
                return false;
            } else return maxColumn.get(line) >= column;
        }
    }
}
