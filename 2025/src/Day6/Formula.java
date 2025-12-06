package Day6;

import java.util.ArrayList;
import java.util.List;

public class Formula {
    private final List<Long> numbers = new ArrayList<>();
    private String operator;

    public Formula(String operator){
        this.operator = operator;
    }

    public Formula(){
    }

    public void setOperator(String currentOperator){
        this.operator = currentOperator;
    }

    public void addValue(Long value){
        numbers.add(value);
    }

    public long findTotal(){
        return switch (operator) {
            case "+" -> additionAllNumbers();
            case "*" -> multiplyAllNumbers();
            case "-" -> substractAllNumbers();
            default -> divideAllNumbers();
        };
    }

    private long additionAllNumbers(){
        Long total = null;
        for (Long number : numbers){
            if (total == null)
                total = number;
            else
                total += number;
        }
        return total;
    }

    private long substractAllNumbers(){
        Long total = null;
        for (Long number : numbers){
            if (total == null)
                total = number;
            else
                total -= number;
        }
        return total;
    }

    private long divideAllNumbers(){
        Long total = null;
        for (Long number : numbers){
            if (total == null)
                total = number;
            else
                total = total / number;
        }
        return total;
    }

    private long multiplyAllNumbers(){
        Long total = null;
        for (Long number : numbers){
            if (total == null)
                total = number;
            else
                total = total * number;
        }
        return total;
    }

}
