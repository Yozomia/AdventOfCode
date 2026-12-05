package Day9;

public class Light implements Comparable<Light>{

    private final long line;
    private final long column;
    private final String coordinates;

    public Light(Long column, Long line){
        this.coordinates = generateCoordinates(column, line);
        this.column = column;
        this.line = line;
    }
    public Light(String coordinates){
        this.coordinates = coordinates;
        String[] coordinatesArray = coordinates.split(",");

        this.column = Long.parseLong(coordinatesArray[0]);
        this.line = Long.parseLong(coordinatesArray[1]);
    }

    public long getLine(){
        return this.line;
    }

    public long getColumn(){
        return this.column;
    }

    public String getCoordinates(){
        return this.coordinates;
    }

    @Override
    public int compareTo(Light o) {
        return Long.compare(this.line, o.getLine());
    }

    public static String generateCoordinates(Long column, Long line){
        return column + "," + line;
    }
}
