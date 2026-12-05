package GUI;

import javax.swing.JPanel;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

import javax.swing.SwingUtilities;

import Mapcalculate.Coordinate;
import Mapcalculate.Map;
import Mapcalculate.Spaces;

import java.awt.*;

public class EditPanel extends JPanel {
    boolean isDefault;
    private int SQUARE_SIZE = 20;
    private Map map;

    public EditPanel(boolean isDefault) {
        this.isDefault = isDefault;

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
                    if (cells[row][column] == Spaces.DOT) {
                        map.setDots(map.getDots() - 1);
                    }
                    cells[row][column] = Spaces.WALL;
                }

                repaint();
            }
        });
    }

    public void paintComponent(Graphics g) {

        for (int i = 0; i < map.getSIZE(); i++) {
            for (int y = 0; y < map.getSIZE(); y++) {
                switch (map.getMap()[i][y]) {
                    case WALL:
                        g.setColor(Color.BLUE);
                        g.fillRect(i * SQUARE_SIZE, y * SQUARE_SIZE, SQUARE_SIZE, SQUARE_SIZE);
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
        dotFill(g, map.getPacManCoordinate());
    }

    private void dotFill(Graphics g, Coordinate coor) {
        paintSingleDot(g, coor);

        int[][] directions = { { -1, 0 }, { 1, 0 }, { 0, -1 }, { 0, 1 } };
        for (int[] direction : directions) {
            int row = coor.getRow() + direction[0];
            int column = coor.getColumn() + direction[1];

            if (row >= 0 && row < map.getSIZE()
                    && column >= 0 && column < map.getSIZE()
                    && map.getMap()[row][column] == Spaces.EMPTY) {
                dotFill(g, new Coordinate(row, column));
            }

        }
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
}
