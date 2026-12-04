package Entities;

import Mapcalculate.Coordinate;
public class Ghost extends Entity{
    int id;
    public Ghost(int Id, Coordinate coord){
        this.id=Id;
        super(coord);
    }

    public int getId(){
        return  id;
    }
}
