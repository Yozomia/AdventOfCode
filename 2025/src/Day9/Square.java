package Day9;

public class Square implements Comparable<Square> {
    private final long numberOfSquare;
    private final Light a;
    private final Light b;

    public Square(Light a, Light b){
        this.a = a;
        this.b = b;
        numberOfSquare =  calculateDifference(a.getLine(), b.getLine()) * calculateDifference(a.getColumn(), b.getColumn());
    }

    public long getNumberOfSquare() {
        return numberOfSquare;
    }

    private long calculateDifference(long number1, long number2){
        return Math.max(number1, number2) - Math.min(number1, number2) + 1;
    }

    @Override
    public int compareTo(Square o) {
        return Long.compare(o.getNumberOfSquare(), this.getNumberOfSquare());
    }

    public long maxLine(){
        return Long.max(a.getLine(), b.getLine());
    }

    public long minLine(){
        return Long.min(a.getLine(), b.getLine());
    }

    public long maxColumn(){
        return Long.max(a.getColumn(), b.getColumn());
    }

    public long minColumn(){
        return Long.min(a.getColumn(), b.getColumn());
    }

    public String toString(){
        return a.getCoordinates() + "/" + b.getCoordinates();
    }
}
