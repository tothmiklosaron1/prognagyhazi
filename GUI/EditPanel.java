package GUI;

import javax.swing.JButton;
import javax.swing.JPanel;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.SwingUtilities;

import Mapcalculate.Coordinate;
import Mapcalculate.Map;
import Mapcalculate.Spaces;

import java.awt.*;

public class EditPanel extends JPanel {
    private Map map;
    private static int SQUARE_SIZE = 20; // in pixels
    private static int BOARD_SIZE = 27;

    public EditPanel() {
        int boardPixels = BOARD_SIZE * SQUARE_SIZE;
        setPreferredSize(new Dimension(boardPixels, boardPixels));
        try {
            this.map = Map.loadFile(true);
            refreshDots();
        } catch (Exception e) {
            e.printStackTrace();
        }

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (!SwingUtilities.isLeftMouseButton(e)) {
                    return;
                }

                int column = e.getX() / SQUARE_SIZE;
                int row = e.getY() / SQUARE_SIZE;

                if (row >= map.getSIZE() || column >= map.getSIZE()) {
                    return;
                }

                Spaces[][] cells = map.getMap();

                if (cells[row][column] == Spaces.WALL) {
                    cells[row][column] = Spaces.EMPTY;
                } else {
                    cells[row][column] = Spaces.WALL;
                }
                refreshDots();
                repaint();
            }
        });
    }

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
                        g.fillRect(y * SQUARE_SIZE, i * SQUARE_SIZE, SQUARE_SIZE, SQUARE_SIZE);
                        break;
                    case EMPTY:
                        break;
                    case GHOSTDOOR:
                        g.setColor(Color.PINK);
                        g.fillRect(y * SQUARE_SIZE, i * SQUARE_SIZE, SQUARE_SIZE, SQUARE_SIZE);
                        break;
                    case SPEED_BOOST:
                        g.setColor(Color.RED);
                        g.fillRect(y * SQUARE_SIZE, i * SQUARE_SIZE, SQUARE_SIZE, SQUARE_SIZE);
                        break;
                    case CLEAR_BOOST:
                        g.setColor(Color.GREEN);
                        g.fillRect(y * SQUARE_SIZE, i * SQUARE_SIZE, SQUARE_SIZE, SQUARE_SIZE);
                        break;
                    case DOT:
                        this.paintSingleDot(g, new Coordinate(i, y));
                    default:
                        break;
                }
            }
        }

    }

    private void dotFill(Coordinate coor, boolean[][] reachable) {
        int row = coor.getRow();
        int column = coor.getColumn();
        int size = map.getSIZE();

        if (row < 0 || row >= size || column < 0 || column >= size) {
            return;
        }
        if (reachable[row][column] || !map.isWalkable(coor)) {
            return;
        }

        reachable[row][column] = true;

        dotFill(new Coordinate(row - 1, column), reachable);
        dotFill(new Coordinate(row + 1, column), reachable);
        dotFill(new Coordinate(row, column - 1), reachable);
        dotFill(new Coordinate(row, column + 1), reachable);
    }

    private void refreshDots() {
        List<Coordinate> boostList=new ArrayList<>();
        boostList.add(new Coordinate(1, 1));
        boostList.add(new Coordinate(1, 25));
        boostList.add(new Coordinate(25, 1));
        boostList.add(new Coordinate(25, 25));
        boostList.add(new Coordinate(5, 13));
        List<Coordinate> clearList=new ArrayList<>();
        clearList.add(new Coordinate(9, 13));
        clearList.add(new Coordinate(23, 9));
        clearList.add(new Coordinate(23, 17));
        int size = map.getSIZE();
        boolean[][] reachable = new boolean[size][size];
        dotFill(new Coordinate(19, 13), reachable); // pacman coordinate needs to be accessed by getPacManCoordinate
        Spaces[][] cells = map.getMap();
        int dots = 0;

        for (int row = 0; row < size; row++) {
            for (int column = 0; column < size; column++) {
                if (boostList.contains(new Coordinate(row, column)) || clearList.contains(new Coordinate(row, column))) {
                    if (!reachable[row][column] && (row != 19 || column != 13)) {
                        cells[row][column] = Spaces.EMPTY;
                    }
                    if(reachable[row][column] && (row != 19 || column != 13) && boostList.contains(new Coordinate(row, column))){
                        cells[row][column]=Spaces.SPEED_BOOST;
                    }
                    if(reachable[row][column] && (row != 19 || column != 13) && clearList.contains(new Coordinate(row, column))){
                        cells[row][column]=Spaces.CLEAR_BOOST;
                    }
                }
                if ((cells[row][column] == Spaces.EMPTY || cells[row][column] == Spaces.DOT) && (cells[row][column]!=Spaces.CLEAR_BOOST || cells[row][column]!=Spaces.SPEED_BOOST)) {
                    if (reachable[row][column] && (row != 19 || column != 13)) {
                        cells[row][column] = Spaces.DOT;
                        dots++;
                    } else {
                        cells[row][column] = Spaces.EMPTY;
                    }
                }
                
            }
        }

        map.setDots(dots);
    }

    private void paintSingleDot(Graphics g, Coordinate coor) {
        g.setColor(Color.YELLOW);
        int dotSize = SQUARE_SIZE / 10;
        int distance = (SQUARE_SIZE - dotSize) / 2;
        int i = coor.getRow();
        int y = coor.getColumn();
        g.fillOval(y * SQUARE_SIZE + distance, i * SQUARE_SIZE + distance, SQUARE_SIZE / 10,
                SQUARE_SIZE / 10);
        map.setMapCoordinate(coor, Spaces.DOT);
    }

    public void restoreDefault() {
        try {
            this.map = this.map.loadFile(true);
            refreshDots();
            repaint();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void save() {
        try {
            map.saveFile(this.checkIfDefaultMap());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public boolean checkIfDefaultMap() throws IOException {
        boolean temp = true;
        Spaces[][] tempMap;
        try {
            tempMap = map.loadFile(true).getMap();
        } catch (Exception e) {
            throw new IOException("Error", e);
        }
        for (int i = 0; i < map.getSIZE(); i++) {
            for (int y = 0; y < map.getSIZE(); y++) {
                if (!map.getMap()[i][y].equals(tempMap[i][y])) {
                    temp = false;
                }
            }
        }
        return temp;
    }
}
/*
 * map.setMapCoordinate(new Coordinate(1, 1), Spaces.SPEED_BOOST);
 * map.setMapCoordinate(new Coordinate(1, 25), Spaces.SPEED_BOOST);
 * map.setMapCoordinate(new Coordinate(25, 1), Spaces.SPEED_BOOST);
 * map.setMapCoordinate(new Coordinate(25, 25), Spaces.SPEED_BOOST);
 * map.setMapCoordinate(new Coordinate(5, 13), Spaces.SPEED_BOOST);
 * map.setMapCoordinate(new Coordinate(9, 13), Spaces.CLEAR_BOOST);
 * map.setMapCoordinate(new Coordinate(23, 9), Spaces.CLEAR_BOOST);
 * map.setMapCoordinate(new Coordinate(23, 17), Spaces.CLEAR_BOOST);
 */