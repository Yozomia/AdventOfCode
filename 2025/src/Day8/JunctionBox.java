package Day8;

public class JunctionBox {
    private final long x;
    private final long y;
    private final long z;
    private final String coordinates;
    private Circuit connectedCircuit = null;

    public JunctionBox(String coordinates){
        this.coordinates = coordinates;
        String[] coordinatesArray = coordinates.split(",");

        this.x = Integer.parseInt(coordinatesArray[0]);
        this.y = Integer.parseInt(coordinatesArray[1]);
        this.z = Integer.parseInt(coordinatesArray[2]);
    }

    public double calculeDistance(JunctionBox second){
        //Square of ((x1 - x2)^2 + (y1 - y2)^2 (z1 - z2)^2)
        return Math.sqrt(Math.pow(this.x - second.x, 2) + Math.pow(this.y - second.y, 2) + Math.pow(this.z - second.z, 2));
    }

    public String getCoordinates(){
        return coordinates;
    }

    public boolean isConnected(){
        return connectedCircuit != null;
    }

    public void connectCircuit(Circuit circuit){
        this.connectedCircuit = circuit;
    }

    public Circuit getConnectedCircuit(){
        return this.connectedCircuit;
    }

    public long getX() {
        return x;
    }
}
