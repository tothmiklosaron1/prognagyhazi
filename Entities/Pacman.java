package Entities;

import Mapcalculate.Coordinate;

public class Pacman extends Entity{
    long fastEndTick;
    public Pacman(Coordinate coor){
        super(coor);
        fastEndTick=1;
    }
}
