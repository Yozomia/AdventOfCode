package Day3;

public class House {
    private final int coordinate_NS;
    private final int coordinate_EW;

    public House(int coordinate_NS, int coordinate_EW){
        this.coordinate_EW = coordinate_EW;
        this.coordinate_NS = coordinate_NS;
    }

    public int getCoordinateNorthSouth(){
        return this.coordinate_NS;
    }

    public int getCoordinateEastWest(){
        return this.coordinate_EW;
    }

    public boolean equals(House otherHouse) {
        return ((otherHouse != null) &&
                (this.getCoordinateEastWest() == otherHouse.getCoordinateEastWest())  &&
                (this.getCoordinateNorthSouth() == otherHouse.getCoordinateNorthSouth())
                );
    }

    public String coordinate(){
        return "{" + this.getCoordinateNorthSouth() + "," + this.getCoordinateEastWest() + "}";
    }
}
