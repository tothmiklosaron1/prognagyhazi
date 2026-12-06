package Entities;

import Mapcalculate.Coordinate;
/**
 * The ghosts are defined by this children class.
 * Ghost
 */
public class Ghost extends Entity{
    /**
     * Since every ghost is unique, every one of them needs an id to distinguish them.
     */
    int id;
    /**
     * The full constructor of the class.
     * @param Id The ghost's id.
     * @param coord The entity's coordinate, which is a ghost.
     */
    public Ghost(int Id, Coordinate coord){
        this.id=Id;
        super(coord);
    }
    /**
     * The ghost's id trough a getter function.
     * @return The said id.
     */
    public int getId(){
        return  id;
    }
}
