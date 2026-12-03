package GUI;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

import Entities.Pacman;
import Entities.Entity;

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
    Directions dir;

    private final Timer movementTimer = new Timer(150, new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        switch (dir) {
            case UP:    turn(-1, 0); break;
            case DOWN:  turn(1, 0);  break;
            case LEFT:  turn(0, -1); break;
            case RIGHT: turn(0, 1);  break;
        }
    }
});
    GamePanel() {
        pacman = new Pacman();
        setKeyUp("W", -1, 0);
        setKeyUp("A", 0, -1);
        setKeyUp("S", 1, 0);
        setKeyUp("D", 0, 1);

        setKeyUp("UP", -1, 0);
        setKeyUp("LEFT", 0, -1);
        setKeyUp("DOWN", 1, 0);
        setKeyUp("RIGHT", 0, 1);

    }

    private void setKeyUp(String key, int rowDelta, int columnDelta) {
        getInputMap(WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke(key), key);

        getActionMap().put(key, new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                turn(rowDelta, columnDelta);
            }
        });
    }

    private void turn(int rowDelta, int columnDelta) {
        int newPacManRow = pacman.getCoord().getRow() + rowDelta;
        int newPacManColumn = pacman.getCoord().getColumn() + columnDelta;

        if (newPacManRow < 0 || newPacManRow >= BOARD_SIZE || newPacManColumn < 0 || newPacManColumn >= BOARD_SIZE) {
            return;
        }
        pacman.setCoord(newPacManRow, newPacManColumn);
        repaint();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        int BOARD_PIXEL_SIZE = SQUARE_SIZE * BOARD_SIZE;

        g.setColor(Color.black);
        g.fillRect(0, 0, BOARD_PIXEL_SIZE, BOARD_PIXEL_SIZE);

        g.setColor(Color.blue);
        g.fillRect(0, 1 * SQUARE_SIZE, SQUARE_SIZE, SQUARE_SIZE);

        g.setColor(Color.yellow);
        g.fillOval(pacman.getCoord().getColumn() * SQUARE_SIZE, pacman.getCoord().getRow() * SQUARE_SIZE, SQUARE_SIZE,
                SQUARE_SIZE);
    }
}
