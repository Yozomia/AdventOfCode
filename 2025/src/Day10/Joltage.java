package Day10;

import java.util.ArrayList;
import java.util.List;

public class Joltage {
    private List<Integer> joltageList;

    public Joltage(){
        this.joltageList = new ArrayList<>();
    }

    public Joltage(List<Integer> joltageList){
        this.joltageList = new ArrayList<>(joltageList);
    }

    public Joltage(String param){
        this();
        param = param.substring(1, param.length() - 1);
        String[] paramArray = param.split(",");
        for (String value : paramArray){
            this.joltageList.add(Integer.parseInt(value));
        }
    }

    public Joltage(String param, int size){
        this();
        for (int i = 0; i < size; i++){
            if (i < param.length()){
                this.joltageList.add(Character.getNumericValue(param.charAt(i)));
            } else {
                this.joltageList.add(0);
            }
        }
    }

    public boolean equals(Joltage o){
        for (int i = 0; i < size(); i++){
            if (!get(i).equals(o.get(i))){
                return false;
            }
        }
        return true;
    }

    public boolean greaterThan(Joltage o){
        for (int i = 0; i < size(); i++){
            if (get(i).compareTo(o.get(i)) > 0){
                return true;
            }
        }
        return false;
    }

    public boolean smallerThan(Joltage o){
        for (int i = 0; i < size(); i++){
            if (get(i).compareTo(o.get(i)) > 0){
                return false;
            }
        }
        return true;
    }

    public Integer get(int index){
        return joltageList.get(index);
    }

    public void set(int index, Integer value){
        joltageList.set(index, value);
    }

    public void add(Integer value){
        joltageList.add(value);
    }

    public List<Integer> getList(){
        return this.joltageList;
    }

    public static Joltage addJoltage(Joltage a, List<Integer> b){
        Joltage result = new Joltage(a.getList());
        for (Integer index : b) {
            result.set(index, a.get(index) + 1);
        }
        return result;
    }

    public static Joltage addJoltage(Joltage a, Joltage b){
        Joltage result = new Joltage();
        for (int i = 0; i < a.size(); i++){
            result.add(a.get(i) + b.get(i));
        }
        return result;
    }

    public static Joltage getEmptyJoltage(int size){
        Joltage result = new Joltage();
        for (int i = 0; i < size; i++){
            result.add(0);
        }
        return result;
    }

    public int size(){
        return joltageList.size();
    }

    public String toString(){
        return joltageList.toString();
    }
}
