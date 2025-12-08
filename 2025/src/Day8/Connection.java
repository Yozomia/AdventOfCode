package Day8;

import java.util.ArrayList;
import java.util.List;

public class Connection implements Comparable<Connection> {
    private final double distance;
    private final List<JunctionBox> boxes = new ArrayList<>();


    public Connection (JunctionBox a, JunctionBox b){
        boxes.add(a);
        boxes.add(b);
        this.distance = a.calculeDistance(b);
    }

    public double getDistance(){
        return this.distance;
    }

    public List<JunctionBox> getBoxes(){
        return boxes;
    }

    @Override
    public int compareTo(Connection o) {
        return Double.compare(this.getDistance(), o.getDistance());
    }

    public boolean isConnected(){
        return boxes.getFirst().isConnected() || boxes.getLast().isConnected();
    }

    public int numberOfConnected(){
        int nbConnection = 0;
        if (boxes.getFirst().isConnected()) nbConnection++;
        if (boxes.getLast().isConnected()) nbConnection++;
        return nbConnection;
    }

    public Circuit getConnectedCircuit(){
        if (boxes.getFirst().isConnected()) {
            return boxes.getFirst().getConnectedCircuit();
        } else if (boxes.getLast().isConnected()) {
            return boxes.getLast().getConnectedCircuit();
        } else {
            return null;
        }
    }

    public long multiplyX(){
        return boxes.getFirst().getX() * boxes.getLast().getX();
    }
}
