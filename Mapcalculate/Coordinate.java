package Mapcalculate;

import java.io.Serializable;

/**
 *  The coordinate class. It gives a navigating tool on the map.
 * Coordinate
 */
public class Coordinate implements Serializable {
    /**
     * The given row on the map.
     */
    private int row;
    /**
     * The given column on the map.
     */
    private int column;
    /**
     * The full constructor
     * @param row The given row
     * @param column The given column
     */
    public Coordinate(int row, int column) {
        this.row = row;
        this.column = column;
    }
    /**
     * 
     * @return
     */
    public int getRow() {
        return row;
    }

    public int getColumn() {
        return column;
    }

    public Coordinate getCoordinate() {
        return this;
    }

    public void setCoordinate(int row, int column) {
        this.row = row;
        this.column = column;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Coordinate other)) {
            return false;
        }

        return getRow() == other.getRow()
                && getColumn() == other.getColumn();
    }

    public int hashCode() {
        return 31 * getRow() + getColumn();
    }
}
