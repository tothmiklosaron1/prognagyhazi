package tests;

import Mapcalculate.*;

import java.util.List;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GraphTest {

    @Test
    void setNodesCreatesOneListForEachNode() {
        Graph graph = new Graph();
        Coordinate first = new Coordinate(0, 0);
        Coordinate second = new Coordinate(0, 1);

        graph.setNodes(List.of(first, second));

        assertEquals(List.of(List.of(first), List.of(second)), graph.getneighbourList());
    }

    @Test
    void setNodesCanClearTheGraph() {
        Graph graph = new Graph();
        graph.setNodes(List.of(new Coordinate(0, 0)));

        graph.setNodes(List.of());

        assertTrue(graph.getneighbourList().isEmpty());
    }

    @Test
    void fillSpecificNodeAppendsNeighborsOnlyToTheSelectedNode() {
        Graph graph = new Graph();
        Coordinate center = new Coordinate(1, 1);
        Coordinate left = new Coordinate(1, 0);
        Coordinate right = new Coordinate(1, 2);
        graph.setNodes(List.of(center, left, right));

        graph.fillSpecificNode(new Coordinate(1, 1), List.of(left));
        graph.fillSpecificNode(center, List.of(right));

        assertEquals(List.of(List.of(center, left, right), List.of(left), List.of(right)),
                graph.getneighbourList());
    }

    @Test
    void findShortestPathChoosesTheShorterRoute() {
        Graph graph = new Graph();
        Coordinate start = new Coordinate(0, 0);
        Coordinate middle = new Coordinate(0, 1);
        Coordinate end = new Coordinate(0, 2);
        Coordinate detourStart = new Coordinate(1, 0);
        Coordinate detourMiddle = new Coordinate(1, 1);
        Coordinate detourEnd = new Coordinate(1, 2);
        graph.setNodes(List.of(start, middle, end, detourStart, detourMiddle, detourEnd));

        graph.fillSpecificNode(start, List.of(detourStart, middle));
        graph.fillSpecificNode(detourStart, List.of(detourMiddle));
        graph.fillSpecificNode(detourMiddle, List.of(detourEnd));
        graph.fillSpecificNode(detourEnd, List.of(end));
        graph.fillSpecificNode(middle, List.of(end));

        assertEquals(List.of(start, middle, end), graph.findShortestPath(start, end));
    }

    @Test
    void findShortestPathReturnsEmptyListForUnreachableTarget() {
        Graph graph = new Graph();
        Coordinate start = new Coordinate(0, 0);
        Coordinate neighbor = new Coordinate(0, 1);
        Coordinate end = new Coordinate(2, 2);
        graph.setNodes(List.of(start, neighbor, end));
        graph.fillSpecificNode(start, List.of(neighbor));

        assertTrue(graph.findShortestPath(start, end).isEmpty());
    }

    @Test
    void findShortestPathReturnsOneNodeWhenStartEqualsEnd() {
        Graph graph = new Graph();
        Coordinate start = new Coordinate(0, 0);
        graph.setNodes(List.of(start));

        assertEquals(List.of(start), graph.findShortestPath(start, new Coordinate(0, 0)));
    }
}
