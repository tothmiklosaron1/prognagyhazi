package Mapcalculate;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class Map implements Serializable {

    private Spaces[][] map;
    private Coordinate pacManCoordinate;
    private Coordinate ghostSpawnCoordinate;
    private int dots;
    static final int SIZE = 27;

    public Map(Coordinate pacManCoordinate, Coordinate ghostSpawnCoordinate, int dots) {
        this.pacManCoordinate = pacManCoordinate;
        this.ghostSpawnCoordinate = ghostSpawnCoordinate;
        map = new Spaces[SIZE][SIZE];
        for (int i = 0; i < SIZE; i++) {
            for (int y = 0; y < SIZE; y++) {
                map[i][y] = Spaces.EMPTY;
            }
        }
        this.dots = dots;
    }

    public void setMapCoordinate(Coordinate coor, Spaces space) {
        map[coor.getRow()][coor.getColumn()] = space;
    }

    public void setDots(int dots) {
        this.dots = dots;
    }

    public Spaces[][] getMap() {
        return map;
    }

    public Spaces getSpace(Coordinate coor) {
        return map[coor.getRow()][coor.getColumn()];
    }

    public Coordinate getPacManCoordinate() {
        return pacManCoordinate;
    }

    public Coordinate getGhostSpawnCoordinate() {
        return ghostSpawnCoordinate;
    }

    public int getDots() {
        return dots;
    }

    public boolean hasWon() {
        return dots <= 0;
    }

    public int getSIZE() {
        return SIZE;
    }

    public boolean isWalkable(Coordinate coor) {
        if (this.getSpace(coor) == Spaces.WALL || this.getSpace(coor) == Spaces.GHOSTDOOR) {
            return false;
        } else {
            return true;
        }
    }

    public static Map loadFile(boolean isDefault) throws Exception {
        FileInputStream file;
        if (isDefault) {
            file = new FileInputStream("default.txt");
        } else {
            file = new FileInputStream("edited.txt");
        }
        ObjectInputStream in = new ObjectInputStream(file);

        Map ret = (Map) in.readObject();
        

        file.close();
        in.close();
        return ret;
    }

    public void saveFile(boolean isDefault) throws IOException {
        FileOutputStream file;  
        if(isDefault){
            file=new FileOutputStream("default.txt");
        }
        else{
            file=new FileOutputStream("edited.txt");
        }
        ObjectOutputStream out=new ObjectOutputStream(file);
        out.writeObject(this);
        out.close();
        file.close();
    }
}
