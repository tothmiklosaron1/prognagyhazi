package Mapcalculate;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Queue;

public class Pathmap {
    private Map map;
    private Integer[][] integerMap;
    Graph graph;

    Pathmap(Map map, Graph graph) {
        this.map = map;
        this.graph = graph;
        integerMap = new Integer[map.SIZE][map.SIZE];
        for (int i = 0; i < Map.SIZE; i++) {
            for (int y = 0; y < Map.SIZE; y++) {
                integerMap[i][y] = -1;
            }
        }
    }

    void setintegerMap() {
        java.util.Map<Coordinate, List<Coordinate>> neighbours = new HashMap<>();
        for (List<Coordinate> list : graph.getneighbourList()) {
            neighbours.put(list.get(0), list.subList(1, list.size()));
        }

        Queue<Coordinate> row = new ArrayDeque<>();
        integerMap[map.getPacManCoordinate().getRow()][map.getPacManCoordinate().getColumn()] = 0;
        row.add(map.getPacManCoordinate());

        while (!row.isEmpty()) {
            Coordinate current = row.remove();
            int distance = integerMap[current.getRow()][current.getColumn()];

            for (Coordinate neighbour : neighbours.getOrDefault(current, Collections.emptyList())) {
                int neighbourRow = neighbour.getRow();
                int neighbourColumn = neighbour.getColumn();

                if (integerMap[neighbourRow][neighbourColumn] == -1) {
                    integerMap[neighbourRow][neighbourColumn] = distance + 1;
                    row.add(neighbour);
                }
            }
        }
    }
    void fillGraph(){
        List<Coordinate> nodeList=new ArrayList<>();
        for(int i=0;i<map.SIZE;i++){
            for(int y=0;y<map.SIZE;y++){
                Coordinate current=new Coordinate(i, y);
                if (map.isWalkable(current)) {
                    nodeList.add(current);
                }
                
            }
        }
        graph.setNodes(nodeList);
        for(int i=0;i<map.SIZE;i++){
            for(int y=0;y<map.SIZE;y++){
                Coordinate current=new Coordinate(i, y);
                if (map.isWalkable(current)) {
                    graph.fillSpecificNode(current, neighboursFill(current));
                }
                
            }
        }
    }
    List<Coordinate> neighboursFill(Coordinate current){
        List<Coordinate> ret=new ArrayList<>();
        for(int i=-1;i<2;i++){
            Coordinate temp=new Coordinate(current.getRow()-1, current.getColumn()+i);
            if(isIn(current.getRow()-1,current.getColumn()+i)) {
                if (map.isWalkable(temp)) {
                    ret.add(temp);
                }
            }
        }
        Coordinate temp0=new Coordinate(current.getRow(), current.getColumn()-1);
        if(isIn(current.getRow(),current.getColumn()-1) ){
                if (map.isWalkable(temp0)) {
                    ret.add(temp0);
                }
        }
        Coordinate temp1=new Coordinate(current.getRow(), current.getColumn()+1);
        if(isIn(current.getRow(),current.getColumn()+1) ){
                if (map.isWalkable(temp1)) {
                    ret.add(temp1);
                }
        }
        for(int i=-1;i<2;i++){
            Coordinate temp=new Coordinate(current.getRow()+1, current.getColumn()+i);
            if(isIn(current.getRow()+1,current.getColumn()+i) ){
                if (map.isWalkable(temp)) {
                    ret.add(temp);
                }
            }
        }
        return ret;
    }
    boolean isIn(int row, int column){
        if(row<0 || row>=map.SIZE){
            return false;
        }
        if(column<0 || row >=map.SIZE){
            return false;
        }
        return true;
    }
}
