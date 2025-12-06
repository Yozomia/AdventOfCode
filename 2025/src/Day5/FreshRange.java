package Day5;

public class FreshRange implements Comparable<FreshRange>  {
    private final long startNumber;
    private final long endNumber;

    public FreshRange(String range){
        String[] rangeArray = range.split("-");
        this.startNumber = Long.parseLong(rangeArray[0]);
        this.endNumber = Long.parseLong(rangeArray[1]);
    }

    public FreshRange(Long start, Long end){
        this.startNumber = start;
        this.endNumber = end;
    }

    public long getStartNumber() {
        return startNumber;
    }

    public long getEndNumber() {
        return endNumber;
    }

    public long getNbIngredients(){
        return this.getEndNumber() + 1 - this.getStartNumber();
    }

    public boolean contains(long ingredient){
        return (ingredient >= this.startNumber) && (ingredient <= this.endNumber);
    }

    @Override
    public int compareTo(FreshRange o) {
        return Long.compare(this.startNumber, o.startNumber);
    }
}
