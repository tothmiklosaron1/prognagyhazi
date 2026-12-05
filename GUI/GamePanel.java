package GUI;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

import java.util.ArrayList;
import java.util.List;

import Entities.*;
import Mapcalculate.Coordinate;
import Mapcalculate.Map;
import Mapcalculate.Pathmap;


enum Directions {
    UP,
    DOWN,
    LEFT,
    RIGHT,
    STILL
}

public class GamePanel extends JPanel {
    private static int SQUARE_SIZE = 20; // in pixels
    private static int BOARD_SIZE = 21; // the widht and height of the board in squares
    Pacman pacman;
    private Directions dir = Directions.STILL;
    private Map map;
    private List<Ghost> ghosts;
    private Pathmap pmap;

    private final Timer movementTimer = new Timer(150, new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            switch (dir) {
                case UP:
                    turn(-1, 0);
                    break;
                case DOWN:
                    turn(1, 0);
                    break;
                case LEFT:
                    turn(0, -1);
                    break;
                case RIGHT:
                    turn(0, 1);
                    break;
                default:
            }

            pmap.setintegerMap(pacman.getCoord());
            for (Ghost ghost : ghosts) {
                Coordinate newGhostCoordinate = nextGhostSquare(ghost.getId());
                ghost.setCoord(newGhostCoordinate.getRow(), newGhostCoordinate.getColumn());
            }
            if(isPacManSlimed() || map.getDots()==0){
                System.exit(1);
            }
            repaint();
        }
    });

    GamePanel(boolean isDefaultMap) throws Exception {
        pacman = new Pacman();
        map = new Map(new Coordinate(1, 1), new Coordinate(0, 0), 100);
        map = map.loadFile(isDefaultMap);
        ghosts = new ArrayList<>();
        ghosts.add(new Ghost(0, new Coordinate(5, 5)));
        ghosts.add(new Ghost(1, new Coordinate(6, 6)));
        pmap = new Pathmap(map);
        setKeyUp("W", Directions.UP);
        setKeyUp("A", Directions.LEFT);
        setKeyUp("S", Directions.DOWN);
        setKeyUp("D", Directions.RIGHT);

        setKeyUp("UP", Directions.UP);
        setKeyUp("LEFT", Directions.LEFT);
        setKeyUp("DOWN", Directions.DOWN);
        setKeyUp("RIGHT", Directions.RIGHT);

    }

    private void setKeyUp(String key, Directions newDir) {
        getInputMap(WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke(key), key);

        getActionMap().put(key, new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                dir = newDir;

                if (!movementTimer.isRunning()) {
                    movementTimer.start();
                }
            }
        });
    }

    private void turn(int rowDelta, int columnDelta) {
        int newPacManRow = pacman.getCoord().getRow() + rowDelta;
        int newPacManColumn = pacman.getCoord().getColumn() + columnDelta;

        if (newPacManRow < 0 || newPacManRow >= BOARD_SIZE || newPacManColumn < 0 || newPacManColumn >= BOARD_SIZE
                || !map.isWalkable(new Coordinate(newPacManRow, newPacManColumn))) {
            return;
        }
        pacman.setCoord(newPacManRow, newPacManColumn);
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        int BOARD_PIXEL_SIZE = SQUARE_SIZE * BOARD_SIZE;

        g.setColor(Color.black);
        g.fillRect(0, 0, BOARD_PIXEL_SIZE, BOARD_PIXEL_SIZE);

        for (int i = 0; i < map.getSIZE(); i++) {
            for (int y = 0; y < map.getSIZE(); y++) {
                switch (map.getMap()[i][y]) {
                    case WALL:
                        g.setColor(Color.BLUE);
                        g.fillRect(i * SQUARE_SIZE, y * SQUARE_SIZE, SQUARE_SIZE, SQUARE_SIZE);
                        break;
                    case DOT:
                        g.setColor(Color.YELLOW);
                        int dotSize = SQUARE_SIZE / 10;
                        int distance = (SQUARE_SIZE - dotSize) / 2;
                        g.fillOval(i * SQUARE_SIZE + distance, y * SQUARE_SIZE + distance, SQUARE_SIZE / 10,
                                SQUARE_SIZE / 10);
                        break;
                    case EMPTY:
                        break;
                    case GHOSTDOOR:
                        g.setColor(Color.PINK);
                        g.fillRect(i * SQUARE_SIZE, y * SQUARE_SIZE, SQUARE_SIZE, SQUARE_SIZE);
                        break;
                    case SPEED_BOOST:
                        g.setColor(Color.RED);
                        g.fillRect(i * SQUARE_SIZE, y * SQUARE_SIZE, SQUARE_SIZE, SQUARE_SIZE);
                        break;
                    case CLEAR_BOOST:
                        g.setColor(Color.GREEN);
                        g.fillRect(i * SQUARE_SIZE, y * SQUARE_SIZE, SQUARE_SIZE, SQUARE_SIZE);
                        break;
                    default:
                        break;
                }
            }
        }

        g.setColor(Color.yellow);
        g.fillOval(pacman.getCoord().getColumn() * SQUARE_SIZE, pacman.getCoord().getRow() * SQUARE_SIZE, SQUARE_SIZE,
                SQUARE_SIZE);

        g.setColor(Color.red);
        g.fillOval(ghosts.get(0).getCoord().getColumn() * SQUARE_SIZE, ghosts.get(0).getCoord().getRow() * SQUARE_SIZE,
                SQUARE_SIZE, SQUARE_SIZE);

        g.setColor(Color.pink);
        g.fillOval(ghosts.get(1).getCoord().getColumn() * SQUARE_SIZE, ghosts.get(1).getCoord().getRow() * SQUARE_SIZE,
                SQUARE_SIZE, SQUARE_SIZE);

    }

    // describes ghost ai
    private Coordinate nextGhostSquare(int ghostId) {
        // ghostid 0 checks the shortest path to pacman
        if (ghostId == 0) {
            Coordinate current = ghosts.get(0).getCoord();
            Integer[][] distances = pmap.getIntMap();
            int distance = distances[current.getRow()][current.getColumn()];

            if (distance > 0) {
                for (Coordinate neighbour : pmap.neighboursFill(current)) {
                    int nextDistance = distances[neighbour.getRow()][neighbour.getColumn()];

                    if (nextDistance == distance - 1) {
                        return neighbour;
                    }
                }
            }

            return current;
        }
        // travels to a square which is 4 squares away from pacman and cuts him off
        if (ghostId == 1) {
            return nextPinkSquare();
        }
        throw new IllegalArgumentException("not good input");
    }

    private boolean isPacManSlimed() {
        return pacman.getCoord().equals(ghosts.get(0).getCoord()) || pacman.getCoord().equals(ghosts.get(1).getCoord());
    }

    private Coordinate nextPinkSquare() {
        Coordinate ghostCoordinate = ghosts.get(1).getCoord();
        Coordinate pacManCoordinate = pacman.getCoord();
        List<Coordinate> toPacMan = pmap.getGraph().findShortestPath(ghostCoordinate, pacManCoordinate);
        int distanceToPacMan = toPacMan.size() - 1;

        if (distanceToPacMan <= 2 || dir == Directions.STILL) {
            return ghostCoordinate;
        }
        int columnDelta = 0;
        int rowDelta = 0;
        switch (dir) {
            case UP:
                rowDelta = 1;
                break;
            case LEFT:
                columnDelta = -1;
                break;
            case DOWN:
                rowDelta = -1;
                break;
            case RIGHT:
                columnDelta = 1;
                break;
            default:
                break;
        }

        for (int i = 1; i <= 4; i++) {
            int row = pacManCoordinate.getRow() + i * rowDelta;
            int column = pacManCoordinate.getColumn() + i * columnDelta;
            Coordinate nextPacmanCoord = new Coordinate(row, column);

            if (row < 0 || row >= BOARD_SIZE || column < 0 || column >= BOARD_SIZE
                    || !map.isWalkable(new Coordinate(row, column))) {
                break;
            }
            List<Coordinate> temp=pmap.getGraph().findShortestPath(ghostCoordinate, nextPacmanCoord);
            if(temp.size()==1){
                return ghostCoordinate;
            }
            if (temp.size()>1 && temp.size()-1<=i) {
                return temp.get(1);
            }

        }
        return toPacMan.get(1);
    }
}
