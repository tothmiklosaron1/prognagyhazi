package Mapcalculate;

import java.util.ArrayList;
import java.util.List;

public class Graph {
    private List<List<Coordinate>> neighbourList;

    // Initializes all nodes, but the Node neighbor list is empty
    Graph(List<Coordinate> nodes) {
        neighbourList = new ArrayList<>(nodes.size());

        for (Coordinate node : nodes) {
            List<Coordinate> list = new ArrayList<>();
            list.add(node);
            neighbourList.add(list);
        }
    }
    //adds neighbors list to the end of specified node
    void fillSpecificNode(Coordinate node, List<Coordinate> neighbours){
        for(int i=0; i<neighbourList.size();i++){
            if(neighbourList.get(i).get(0).equals(node)){
                neighbourList.get(i).addAll(neighbours);
            }
        }
    }
    List<Coordinate> findShortestPath(Coordinate begin, Coordinate end){
        
    } 
}
