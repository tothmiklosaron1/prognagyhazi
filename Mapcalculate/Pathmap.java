package Mapcalculate;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Queue;
import java.util.Arrays;

public class Pathmap {
    private Map map;
    private Integer[][] integerMap;
    Graph graph;

    public Pathmap(Map map) {
        this.map = map;
        graph=new Graph();
        this.fillGraph();
        integerMap = new Integer[map.SIZE][map.SIZE];
        for (int i = 0; i < Map.SIZE; i++) {
            for (int y = 0; y < Map.SIZE; y++) {
                integerMap[i][y] = -1;
            }
        }
    }

    public void setintegerMap(Coordinate pacmanPosition) {
        for (Integer[] row : integerMap) {
            Arrays.fill(row, -1);
        }

        java.util.Map<Coordinate, List<Coordinate>> neighbours = new HashMap<>();
        for (List<Coordinate> list : graph.getneighbourList()) {
            Coordinate node = list.get(0);
            neighbours.put(node, list.subList(1, list.size()));
        }

        Queue<Coordinate> queue = new ArrayDeque<>();
        integerMap[pacmanPosition.getRow()][pacmanPosition.getColumn()] = 0;
        queue.add(pacmanPosition);

        while (!queue.isEmpty()) {
            Coordinate current = queue.remove();
            int distance = integerMap[current.getRow()][current.getColumn()];

            for (Coordinate neighbour : neighbours.getOrDefault(current, Collections.emptyList())) {
                int row = neighbour.getRow();
                int column = neighbour.getColumn();

                if (integerMap[row][column] == -1) {
                    integerMap[row][column] = distance + 1;
                    queue.add(neighbour);
                }
            }
        }
    }

    private void fillGraph() {
        List<Coordinate> nodeList = new ArrayList<>();
        for (int i = 0; i < map.SIZE; i++) {
            for (int y = 0; y < map.SIZE; y++) {
                Coordinate current = new Coordinate(i, y);
                if (map.isWalkable(current)) {
                    nodeList.add(current);
                }

            }
        }
        graph.setNodes(nodeList);
        for (int i = 0; i < map.SIZE; i++) {
            for (int y = 0; y < map.SIZE; y++) {
                Coordinate current = new Coordinate(i, y);
                if (map.isWalkable(current)) {
                    graph.fillSpecificNode(current, neighboursFill(current));
                }

            }
        }
    }

    public List<Coordinate> neighboursFill(Coordinate current) {
        int[][] directions = { { -1, 0 }, { 1, 0 }, { 0, -1 }, { 0, 1 } };
        List<Coordinate> neighbours = new ArrayList<>();

        for (int[] direction : directions) {
            int row = current.getRow() + direction[0];
            int column = current.getColumn() + direction[1];

            if (isIn(row, column)) {
                Coordinate neighbour = new Coordinate(row, column);
                if (map.isWalkable(neighbour)) {
                    neighbours.add(neighbour);
                }
            }
        }

        return neighbours;
    }

    private  boolean isIn(int row, int column) {
        if (row < 0 || row >= map.SIZE) {
            return false;
        }
        if (column < 0 || column >= map.SIZE) {
            return false;
        }
        return true;
    }
    public Integer[][] getIntMap(){
        return integerMap;
    }
    public Graph getGraph(){
        return graph;
    }
}
