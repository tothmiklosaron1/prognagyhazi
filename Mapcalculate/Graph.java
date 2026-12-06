package Mapcalculate;

import java.util.*;
public class Graph {
    private List<List<Coordinate>> neighbourList;

    // Initializes all nodes, but the Node neighbor list is empty
    public void setNodes(List<Coordinate> nodes) {
        neighbourList = new ArrayList<>(nodes.size());

        for (Coordinate node : nodes) {
            List<Coordinate> list = new ArrayList<>();
            list.add(node);
            neighbourList.add(list);
        }
    }
    //adds neighbors list to the end of specified node
    public void fillSpecificNode(Coordinate node, List<Coordinate> neighbours){
        for(int i=0; i<neighbourList.size();i++){
            if(neighbourList.get(i).get(0).equals(node)){
                neighbourList.get(i).addAll(neighbours);
            }
        }
    }
    public List<Coordinate> findShortestPath(Coordinate begin, Coordinate end){
        java.util.Map<Coordinate, List<Coordinate>> neighbours=new HashMap<>();
        for(List<Coordinate> list : neighbourList){
            neighbours.put(list.get(0),list.subList(1, list.size()));
        }
        Queue<Coordinate> row=new ArrayDeque<>();
        java.util.Map<Coordinate,Coordinate> before=new HashMap<>();
        row.add(begin);
        before.put(begin, null);
        while(!row.isEmpty()){
            Coordinate current =row.remove();
            if(current.equals(end)){
                LinkedList<Coordinate> path=new LinkedList<>();
                for(Coordinate node=current; node!=null; node=before.get(node)){
                    path.addFirst(node);
                }
                return path;
            }
            for(Coordinate neighbour:neighbours.getOrDefault(current, Collections.emptyList())){
                if(!before.containsKey(neighbour)){
                    before.put(neighbour, current);
                    row.add(neighbour);
                }
            }
        }
        return Collections.emptyList();
    } 
    public List<List<Coordinate>> getneighbourList(){
        return neighbourList;
    }
}
