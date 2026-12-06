package Entities;

import Mapcalculate.Coordinate;
/**
 * A parent class, it's children are pacman the ghosts.
 * Entity
 */
public class Entity {
    /**
     * The entity's current coordinate. Every tick it changes.
     */
    Coordinate coord;
    /**
     * The entity's default construktor. Sets the coordinate to 1,1.
     */
    Entity(){
        coord=new Coordinate(1,1);
    }
    /**
     * Sets the attribute to the given coordinate in a constructor.
     * @param coord the attribute coordinate.
     */
    Entity(Coordinate coord){
        this.coord=coord;
    }
    /**
     * Sets the attribute trough a setter function.
     * @param row the nth row.
     * @param column the nth column.
     */
    public void setCoord(int row, int column) {
        coord.setCoordinate(row, column);
    }
    /**
     * The coordinate can be accessed trough a getter.
     * @return the entities coordinate.
     */
    public Coordinate getCoord(){
        return this.coord;
    }
}
