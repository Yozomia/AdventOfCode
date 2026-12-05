package Day10;

import javax.xml.stream.events.StartDocument;
import java.util.ArrayList;
import java.util.List;

public class Machine {
    private final int expectedLightNumber;
    private final int machineSize;
    private final List<Integer> buttons = new ArrayList<>();
    private final List<List<Integer>> buttonsJoltage = new ArrayList<>();
    private final Joltage expectedJoltage;

    public Machine(String line){
        String[] param = line.split(" ");
        String expectedLight = extractExpectedLight(param[0]);
        this.expectedLightNumber = Integer.parseInt(expectedLight, 2);
        this.machineSize = expectedLight.length();
        this.expectedJoltage = new Joltage(param[param.length-1]);
        for (int i=1; i < param.length - 1; i++){
            String buttonValue = extractButton(param[i]);
            buttons.add(Integer.parseInt(buttonValue, 2));
            buttonsJoltage.add(extractJoltageButton(param[i]));
        }
    }

    private String extractExpectedLight(String param){
        StringBuilder expectedLight = new StringBuilder();
        for (int i = 0 ; i < param.length(); i++){
            if (param.charAt(i) == '.') {
                expectedLight.append("0");
            } else if (param.charAt(i) == '#') {
                expectedLight.append("1");
            }
        }
        return expectedLight.toString();
    }

    private String extractButton(String param){
        StringBuilder button = new StringBuilder();
        for (int i=0; i < machineSize; i++){
            if (param.contains(Integer.toString(i))){
                button.append("1");
            } else {
                button.append("0");
            }
        }
        return button.toString();
    }

    private List<Integer> extractJoltageButton(String param){
        List<Integer> result = new ArrayList<>();
        String[] paramArray = param.substring(1, param.length() - 1).split(",");
        for (String current: paramArray){
            result.add(Integer.parseInt(current));
        }
        return result;
    }

    public int calculateLowerNumberOfButton(){
        if (buttons.contains(this.expectedLightNumber)){
            return 1;
        } else {
            return calculateCurrentStep(buttons, 2);
        }
    }

    private int calculateCurrentStep(List<Integer> previousResult, int step){
        List<Integer> currentResult = new ArrayList<>();
        for (Integer currentValue: previousResult) {
            for (Integer button : buttons) {
                Integer newValue = currentValue ^ button;
                if (newValue.equals(this.expectedLightNumber)){
                    return step;
                }
                currentResult.add(newValue);
            }
        }
        return calculateCurrentStep(currentResult, ++step);
    }


//    public int calculateLowerNumberOfButtonForJoltage(){
//        List<Joltage> currentResult = new ArrayList<>();
//        List<String> cache = new ArrayList<>();
//        for (Joltage button: buttonsJoltage) {
//            if (this.expectedJoltage.equals(button)){
//                return 1;
//            } else if (button.smallerThan(this.expectedJoltage)){
//                currentResult.add(button);
//            }
//        }
//        return calculateCurrentStepForJoltage(cache, currentResult, 2);
//    }
//
//    private int calculateCurrentStepForJoltage(List<String> cache, List<Joltage> previousResult, int step) {
//        List<Joltage> currentResult = new ArrayList<>();
//        System.out.println("Step: " + step + " / size = " + previousResult.size());
//        if (previousResult.isEmpty()){
//            return -1;
//        }
//        for (Joltage currentValue : previousResult) {
//            for (Joltage button : buttonsJoltage) {
//                Joltage newValue = Joltage.addJoltage(currentValue, button);
//                if (!cache.contains(newValue.toString())) {
//                    if (this.expectedJoltage.toString().equals(newValue.toString())) {
//                        return step;
//                    } else if (this.expectedJoltage.greaterThan(newValue)) {
//                        cache.add(newValue.toString());
//                        currentResult.add(newValue);
//                    }
//                }
//            }
//        }
//        ++step;
//        previousResult.clear();
//        previousResult = null;
//        return calculateCurrentStepForJoltage(cache, currentResult, step);
//    }
//
//    private long findMinValue(long v1, long v2){
//        if (v1 < 0){
//            return v2;
//        } else if (v2 < 0){
//            return v1;
//        } else {
//            return Long.min(v1, v2);
//        }
//    }

    private Calculator calc= null;

    public void startCalculatorThread(){
        calc = new Calculator(this.expectedJoltage, this.buttonsJoltage);
        calc.start();
    }

    public int getCalculatorResult() {
        try {
            calc.join();
            System.out.println("Calculator result = " + calc.getResultSize());
            return calc.getResultSize();
        } catch (InterruptedException e) {
            System.err.println("Thread Error");
            return 0;
        }
    }

}