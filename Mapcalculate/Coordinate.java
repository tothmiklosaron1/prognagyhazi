package Mapcalculate;

import java.io.Serializable;
public class Coordinate implements Serializable{
    private int row;
    private int column;

    public Coordinate(int row, int column){
        this.row=row;
        this.column=column;
    }

    public int getRow(){
        return row;
    }
   public  int getColumn(){
        return column;
    }
    public Coordinate getCoordinate(){
        return this;
    }
    public void setCoordinate(int row, int column){
        this.row=row;
        this.column=column;
    }
    public boolean equals(Coordinate coordinate){
        return (this.getRow()==coordinate.getRow()) && (this.getColumn()==coordinate.getColumn());
    }
}
