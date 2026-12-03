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
import Mapcalculate.Spaces;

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
            


            repaint();
        }
    });

    GamePanel() throws Exception {
        pacman = new Pacman();
        map = new Map(new Coordinate(1, 1), new Coordinate(0, 0), 100);
        map=map.loadFile(true);
        ghosts=new ArrayList<>();
        ghosts.add(new Ghost(1,new Coordinate(1, 1)));
        ghosts.add(new Ghost(2, new Coordinate(1, 1)));
        pmap=new Pathmap(map);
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

        if (newPacManRow < 0 || newPacManRow >= BOARD_SIZE || newPacManColumn < 0 || newPacManColumn >= BOARD_SIZE && map.isWalkable(new Coordinate(newPacManRow, newPacManColumn))) {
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
                        int dotSize=SQUARE_SIZE/10;
                        int distance=(SQUARE_SIZE-dotSize)/2;
                        g.fillOval(i * SQUARE_SIZE+distance, y * SQUARE_SIZE + distance, SQUARE_SIZE / 10, SQUARE_SIZE / 10);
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
    }

    private Coordinate nextGhostSquare(int ghostId){
        return new Coordinate(0, 0);
    }
}
