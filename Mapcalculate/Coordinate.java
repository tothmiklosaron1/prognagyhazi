package Mapcalculate;

import java.io.Serializable;

public class Coordinate implements Serializable {
    private int row;
    private int column;

    public Coordinate(int row, int column) {
        this.row = row;
        this.column = column;
    }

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
