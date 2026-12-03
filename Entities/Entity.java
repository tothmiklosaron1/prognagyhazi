package Entities;

import Mapcalculate.Coordinate;

public class Entity {
    Coordinate coord;
    Entity(){
        coord=new Coordinate(1,1);
        
    }
    Entity(Coordinate coord){
        this.coord=coord;
    }
    public void setCoord(int row, int column) {
        coord.setCoordinate(row, column);
    }
    public Coordinate getCoord(){
        return this.coord;
    }
}
