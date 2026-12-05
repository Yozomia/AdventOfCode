package Day10;

import java.util.ArrayList;
import java.util.List;

public class Calculator extends Thread {

    private Integer res;
    private final Joltage expectedJoltage;
    private final List<List<Integer>> buttonsJoltage;
    private final static Object syncObject = new Object();
    private int index;
    private List<Joltage> currentResult;
    private Joltage total;

    public Calculator (Joltage expectedJolt, List<List<Integer>> buttonsJolt){
        this.expectedJoltage = expectedJolt;
        this.buttonsJoltage = buttonsJolt;
        this.res = null;
    }

    public int getResultSize(){
        if (res == null){
            return 0;
        }
        return res;
    }

    public void run(){
        dts(0, new ArrayList<>(), Joltage.getEmptyJoltage(this.expectedJoltage.size()));
        System.out.println("Result thread (" + this.expectedJoltage.toString() + ") = " + getResultSize());
    }

//    public void start(){
//        System.out.println("Start thread : " + this.expectedJoltage.toString());
//        dts(0, new ArrayList<>(), Joltage.getEmptyJoltage(this.expectedJoltage.size()));
//    }

    private void dts(int index, List<List<Integer>> currentResult, Joltage total){
        if (total.equals(expectedJoltage)){
            if ((res == null) || (currentResult.size() < res)){
                res = currentResult.size();
            }
            return;
        } else if (index >= buttonsJoltage.size() || total.greaterThan(expectedJoltage)){
            return;
        }
        currentResult.add(buttonsJoltage.get(index));
        dts(index, new ArrayList<>(currentResult), Joltage.addJoltage(total, buttonsJoltage.get(index)));
        currentResult.removeLast();
        dts(++index, currentResult, total);
    }
}
