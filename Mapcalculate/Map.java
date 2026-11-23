package Mapcalculate;

enum Spaces {
    WALL,
    DOT,
    EMPTY,
    GHOSTDOOR,
    SPEED_BOOST,
    CLEAR_BOOST
}

public class Map {
    private Spaces[][] map;
    private Coordinate pacManCoordinate;
    private Coordinate ghostSpawnCoordinate;
    private int dots;
    static final int SIZE = 21;

    public Map(Spaces[][] map, Coordinate pacManCoordinate, Coordinate ghostSpawnCoordinate, int dots) {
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

    public void setMap(Spaces[][] map, Coordinate pacManCoordinate, Coordinate ghostSpawnCoordinate, int dots) {
        this.pacManCoordinate = pacManCoordinate;
        this.ghostSpawnCoordinate = ghostSpawnCoordinate;
        this.map = map;
        this.dots=dots;
    }

    public Spaces[][] getMap() {
        return map;
    }
    public Spaces getSpace(Coordinate coor){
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

    public boolean hasWon(){
        return dots>0 ? false:true;
    }
    public int getSIZE(){
        return SIZE;
    }
    public boolean isWalkable(Coordinate coor){
        if(this.getSpace(coor)==Spaces.WALL || this.getSpace(coor)==Spaces.GHOSTDOOR){
            return false;
        }
        else{
            return true;
        }
    }
}
