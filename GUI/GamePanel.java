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

/**
 * The directions where pacman and the ghosts can go.
 * Directions
 */
enum Directions {
    UP,
    DOWN,
    LEFT,
    RIGHT,
    STILL
}
/**
 * a panel which stores the actual game. It implements a lot of algorythms.
 * GamePanel
 */
public class GamePanel extends JPanel {
    /**
     * The width and heightof a square in pixels.
     */
    private static int SQUARE_SIZE = 20; 
    /**
     * The width and height of the board in squares.
     */
    private static int BOARD_SIZE = 27; 
    /**
     * The pacman object, which is controlled by the player.
     */
    Pacman pacman;
    /**
     * The current direction of pacman. It needs to be stored, beacuse pacman can run into a wall, then the last valid direction needs to be played with.
     */
    private Directions dir = Directions.STILL;
    /**
     * The playable map.
     */
    private Map map;
    /**
     * The list of chasing ghosts.
     */
    private List<Ghost> ghosts;
    /**
     * The pathmap of the map, which calculates the distance from pacman, etc...
     */
    private Pathmap pmap;
    /**
     * Checks if it needs to load in the default map. True if the default map needs to be loaded in.
     */
    private boolean isDefault;
    /**
     * Stores how many Timer ticks are left of the current SPEED_BOOST.
     */
    int speedBoostTicks;
    /**
     * SHHHHH!!! :3
     */
    private boolean isSecret = false;
    /**
     * Stores the 1st ghost's funky pic.
     */
    private Image ghost0Image;
    /**
     * Stores the 2nd ghost's funky pic.
     */
    private Image ghost1Image;
    /**
     * Stores the dot's funky pic.
     */
    private Image dotImage;
    /**
     * Stores pacMan's funky pic.
     */
    private Image pacManImage;
    /**
     * If pressed, the button returns the user into the main menu.
     */
    private JButton playBack;
    /**
     * The timer, which controlls every gametick. Trough a lambdafunction, within every tick a lot of important conditions are checked.
     */
    private final Timer movementTimer = new Timer(250, new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            int steps;
            if (speedBoostTicks > 0) {
                steps = 2;
                speedBoostTicks--;
            } else {
                steps = 1;
            }
            for (int i = 0; i < steps; i++) {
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
                Coordinate pacManCoord = pacman.getCoord();
                if (map.getMap()[pacManCoord.getRow()][pacManCoord.getColumn()] == Spaces.DOT) {
                    map.setMapCoordinate(pacManCoord, Spaces.EMPTY);
                    map.setDots(map.getDots() - 1);
                }
                if (map.getMap()[pacManCoord.getRow()][pacManCoord.getColumn()] == Spaces.CLEAR_BOOST) {
                    clearDots(pacManCoord);
                    map.setMapCoordinate(pacManCoord, Spaces.EMPTY);
                }
                if (map.getMap()[pacManCoord.getRow()][pacManCoord.getColumn()] == Spaces.SPEED_BOOST) {
                    speedBoostTicks = 30;
                    map.setMapCoordinate(pacManCoord, Spaces.EMPTY);
                }
                if (map.getDots() == 0) {
                    playBack.doClick();
                }
                if (isPacManSlimed()) {
                    System.exit(0);
                }
                if (map.getSpace(pacman.getCoord()) == Spaces.SECRETWALL) {
                    isSecret = true;
                }
            }

            pmap.setintegerMap(pacman.getCoord());
            for (Ghost ghost : ghosts) {
                Coordinate newGhostCoordinate = nextGhostSquare(ghost.getId());
                ghost.setCoord(newGhostCoordinate.getRow(), newGhostCoordinate.getColumn());
            }
            if (map.getDots() == 0) {
                playBack.doClick();
            }
            if (isPacManSlimed()) {
                System.exit(0);
            }
            repaint();
        }
    });
    /**
     * The gamePanel's constructor. It initializes the map by loading it in, ghosts, pacman, and configures every pressable key.
     * @param isDefault True if the default Map needs to be loaded.
     * @param playBack The playback button, which we need to press, when the game is won, and we need to go back to the main menu.
     * @throws Exception
     */
    GamePanel(boolean isDefault, JButton playBack) throws Exception {
        int boardPixels = BOARD_SIZE * SQUARE_SIZE;
        setPreferredSize(new Dimension(boardPixels, boardPixels));
        this.isDefault = isDefault;
        this.playBack = playBack;
        pacman = new Pacman(new Coordinate(19, 13));
        map = map.loadFile(isDefault);
        speedBoostTicks = 0;
        ghosts = new ArrayList<>();
        ghosts.add(new Ghost(0, new Coordinate(9, 11)));
        ghosts.add(new Ghost(1, new Coordinate(9, 15)));
        pmap = new Pathmap(map);
        setKeyUp("W", Directions.UP);
        setKeyUp("A", Directions.LEFT);
        setKeyUp("S", Directions.DOWN);
        setKeyUp("D", Directions.RIGHT);

        setKeyUp("UP", Directions.UP);
        setKeyUp("LEFT", Directions.LEFT);
        setKeyUp("DOWN", Directions.DOWN);
        setKeyUp("RIGHT", Directions.RIGHT);

        Coordinate secretWall = new Coordinate(11, 5);

        if (map.getSpace(secretWall) == Spaces.WALL) {
            map.setMapCoordinate(secretWall, Spaces.SECRETWALL);
        }
        ghost0Image = javax.imageio.ImageIO.read(new java.io.File("images/ghost0.png"));
        ghost1Image = javax.imageio.ImageIO.read(new java.io.File("images/ghost1.png"));
        dotImage = javax.imageio.ImageIO.read(new java.io.File("images/dot.png"));
        pacManImage = javax.imageio.ImageIO.read(new java.io.File("images/pacman.png"));
    }
    /**
     * Sets the next direction (and inputted key) up. If the next direction is invalid the current direction is stored in direction.
     * @param key The name of the pressed key.
     * @param newDir The next direction.
     */
    private void setKeyUp(String key, Directions newDir) {
        getInputMap(WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke(key), key);

        getActionMap().put(key, new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                int row = pacman.getCoord().getRow();
                int column = pacman.getCoord().getColumn();

                switch (newDir) {
                    case UP -> row--;
                    case DOWN -> row++;
                    case LEFT -> column--;
                    case RIGHT -> column++;
                    case STILL -> {
                        return;
                    }
                }

                if (row >= 0 && row < map.getSIZE()
                        && column >= 0 && column < map.getSIZE()
                        && map.isWalkable(new Coordinate(row, column))) {
                    dir = newDir;
                }

                if (!movementTimer.isRunning()) {
                    movementTimer.start();
                }
            }
        });
    }
    /**
     * Teleports pacMan to the next coordinate.
     * @param rowDelta  The change in the row.
     * @param columnDelta The change in the column
     */
    private void turn(int rowDelta, int columnDelta) {
        int newPacManRow = pacman.getCoord().getRow() + rowDelta;
        int newPacManColumn = pacman.getCoord().getColumn() + columnDelta;

        if (newPacManRow < 0 || newPacManRow >= BOARD_SIZE || newPacManColumn < 0 || newPacManColumn >= BOARD_SIZE
                || !map.isWalkable(new Coordinate(newPacManRow, newPacManColumn))) {
            return;
        }
        pacman.setCoord(newPacManRow, newPacManColumn);
    }

    /**  
     * Paints the canvas if called. The map and entities get painted here.
     * @see javax.swing.JComponent#paintComponent(java.awt.Graphics)
     */
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        int BOARD_PIXEL_SIZE = SQUARE_SIZE * BOARD_SIZE;

        g.setColor(Color.black);
        g.fillRect(0, 0, BOARD_PIXEL_SIZE, BOARD_PIXEL_SIZE);

        for (int i = 0; i < map.getSIZE(); i++) {
            for (int y = 0; y < map.getSIZE(); y++) {
                switch (map.getMap()[i][y]) {
                    case SECRETWALL:
                    case WALL:
                        g.setColor(Color.BLUE);
                        g.fillRect(y * SQUARE_SIZE, i * SQUARE_SIZE, SQUARE_SIZE, SQUARE_SIZE);
                        break;
                    case DOT:
                        if (isSecret) {
                            g.drawImage(dotImage, y * SQUARE_SIZE, i * SQUARE_SIZE,
                                    SQUARE_SIZE, SQUARE_SIZE, this);
                            break;
                        }
                        g.setColor(Color.YELLOW);
                        int dotSize = SQUARE_SIZE / 10;
                        int distance = (SQUARE_SIZE - dotSize) / 2;
                        g.fillOval(y * SQUARE_SIZE + distance, i * SQUARE_SIZE + distance, SQUARE_SIZE / 10,
                                SQUARE_SIZE / 10);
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
                    default:
                        break;
                }
            }
        }

        drawCharacter(g, pacman.getCoord(), Color.YELLOW, pacManImage);
        drawCharacter(g, ghosts.get(0).getCoord(), Color.RED, ghost0Image);
        drawCharacter(g, ghosts.get(1).getCoord(), Color.PINK, ghost1Image);
    }
    /**
     * Draws the given character. 
     * @param g The canvas onwhich the character needs to be painted.
     * @param coord The coordinate where the entity needs to be painted.
     * @param color The colour of the entity.
     * @param image SHHH!!! :3
     */
    private void drawCharacter(Graphics g, Coordinate coord, Color color, Image image) {
        int x = coord.getColumn() * SQUARE_SIZE;
        int y = coord.getRow() * SQUARE_SIZE;

        if (isSecret) {
            g.drawImage(image, x, y, SQUARE_SIZE, SQUARE_SIZE, this);
        } else {
            g.setColor(color);
            g.fillOval(x, y, SQUARE_SIZE, SQUARE_SIZE);
        }
    }

    /**
     * Determines the next valid square, where the given ghost needs to go. Different per ghost.
     * @param ghostId The given ghost's id
     * @return The next coordinate.
     */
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
        // travels to a square which is 6 squares away from pacman and cuts him off
        if (ghostId == 1) {
            return nextPinkSquare();
        }
        throw new IllegalArgumentException("not good input");
    }
    /**
     * Check if pacman gets slimed on the current coordinate.
     * @return True if slimed.
     */
    private boolean isPacManSlimed() {
        return pacman.getCoord().equals(ghosts.get(0).getCoord()) || pacman.getCoord().equals(ghosts.get(1).getCoord());
    }
    /**
     * The ai of the id=1 ghost.
     * @return The next coordinate of the ghost.
     */
    private Coordinate nextPinkSquare() {
        Coordinate ghostCoordinate = ghosts.get(1).getCoord();
        Coordinate pacManCoordinate = pacman.getCoord();
        List<Coordinate> toPacMan = pmap.getGraph().findShortestPath(ghostCoordinate, pacManCoordinate);
        int distanceToPacMan = toPacMan.size() - 1;

        if (toPacMan.size() < 2) {
            return ghostCoordinate;
        }

        if (distanceToPacMan <= 2 || dir == Directions.STILL) {
            return toPacMan.get(1);
        }
        int columnDelta = 0;
        int rowDelta = 0;
        switch (dir) {
            case UP:
                rowDelta = -1;
                break;
            case LEFT:
                columnDelta = -1;
                break;
            case DOWN:
                rowDelta = 1;
                break;
            case RIGHT:
                columnDelta = 1;
                break;
            default:
                break;
        }

        for (int i = 1; i <= 10; i++) {
            int row = pacManCoordinate.getRow() + i * rowDelta;
            int column = pacManCoordinate.getColumn() + i * columnDelta;
            Coordinate nextPacmanCoord = new Coordinate(row, column);

            if (row < 0 || row >= BOARD_SIZE || column < 0 || column >= BOARD_SIZE
                    || !map.isWalkable(new Coordinate(row, column))) {
                break;
            }
            List<Coordinate> temp = pmap.getGraph().findShortestPath(ghostCoordinate, nextPacmanCoord);
            if (temp.size() == 1) {
                return ghostCoordinate;
            }
            if (temp.size() > 1 && temp.size() - 1 <= i) {
                return temp.get(1);
            }

        }
        return toPacMan.get(1);
    }
    /**
     * Stops the timer of the game.
     */
    public void stopGame() {
        movementTimer.stop();
    }
    /**
     * The cleardot powerup gets implemented here.
     * @param current Clears around the current coordinate
     */
    public void clearDots(Coordinate current) {
        for (int i = current.getRow() - 2; i <= current.getRow() + 2; i++) {
            for (int j = current.getColumn() - 2; j <= current.getColumn() + 2; j++) {
                if (i < 0 || i >= map.getSIZE() || j < 0 || j >= map.getSIZE()) {
                    continue;
                }
                if (map.getMap()[i][j] == Spaces.DOT) {
                    map.setMapCoordinate(new Coordinate(i, j), Spaces.EMPTY);
                    map.setDots(map.getDots() - 1);
                }
            }
        }
    }
}
