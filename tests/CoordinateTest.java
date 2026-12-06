package tests;
import Mapcalculate.Coordinate;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class CoordinateTest {

    @Test
    void constructorSetsRowAndColumn() {
        Coordinate coordinate = new Coordinate(19, 13);

        assertEquals(19, coordinate.getRow());
        assertEquals(13, coordinate.getColumn());
    }

    @Test
    void getCoordinateReturnsSameObject() {
        Coordinate coordinate = new Coordinate(19, 13);

        assertSame(coordinate, coordinate.getCoordinate());
    }

    @Test
    void setCoordinateUpdatesBothValues() {
        Coordinate coordinate = new Coordinate(3, 5);

        coordinate.setCoordinate(19, 13);

        assertEquals(19, coordinate.getRow());
        assertEquals(13, coordinate.getColumn());
    }

    @Test
    void equalsMatchesCoordinatesWithSameValues() {
        assertEquals(new Coordinate(19, 13), new Coordinate(19, 13));
    }

    @Test
    void equalsRejectsDifferentRowsAndColumns() {
        Coordinate coordinate = new Coordinate(19, 13);

        assertNotEquals(coordinate, new Coordinate(18, 13));
        assertNotEquals(coordinate, new Coordinate(19, 12));
    }

    @Test
    void equalsRejectsNullAndOtherTypes() {
        Coordinate coordinate = new Coordinate(19, 13);

        assertFalse(coordinate.equals(null));
        assertFalse(coordinate.equals("(19, 13)"));
    }

    @Test
    void equalCoordinatesHaveSameHashCode() {
        Coordinate first = new Coordinate(19, 13);
        Coordinate second = new Coordinate(19, 13);

        assertEquals(first.hashCode(), second.hashCode());
    }
}
