package Day8;

import java.util.ArrayList;
import java.util.List;

public class Circuit implements Comparable<Circuit> {
    private List<JunctionBox> connectedCircuit = new ArrayList<>();

    public Circuit(){

    }

    public void add(JunctionBox box){
        connectedCircuit.add(box);
        box.connectCircuit(this);
    }

    public void add(Connection connection){

        if (!connectedCircuit.contains(connection.getBoxes().getFirst())){
            connectedCircuit.add(connection.getBoxes().getFirst());
            connection.getBoxes().getFirst().connectCircuit(this);
        }
        if (!connectedCircuit.contains(connection.getBoxes().getLast())){
            connectedCircuit.add(connection.getBoxes().getLast());
            connection.getBoxes().getLast().connectCircuit(this);
        }
    }

    public boolean contains(JunctionBox box){
        return connectedCircuit.contains(box);
    }

    public int size(){
        return connectedCircuit.size();
    }

    @Override
    public int compareTo(Circuit o) {
        return Integer.compare(o.size(), this.size());
    }

    public void merge(Circuit second){
        this.connectedCircuit.addAll(second.connectedCircuit);
        for (JunctionBox currentBox : second.connectedCircuit){
            currentBox.connectCircuit(this);
        }
        second.clearCircuit();
    }

    public void clearCircuit(){
        this.connectedCircuit.clear();
    }
}
