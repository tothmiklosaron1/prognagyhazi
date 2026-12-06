package tests;

import Mapcalculate.*;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MapTest {

    private final Map map = new Map(new Coordinate(19, 13), new Coordinate(9, 11), 5);

    @Test
    void constructorCreatesEmptyBoardAndStoresStartingValues() {
        assertEquals(27, map.getSIZE());
        assertEquals(new Coordinate(19, 13), map.getPacManCoordinate());
        assertEquals(new Coordinate(9, 11), map.getGhostSpawnCoordinate());
        assertEquals(5, map.getDots());

        Spaces[][] cells = map.getMap();
        assertEquals(27, cells.length);

        for (Spaces[] row : cells) {
            assertEquals(27, row.length);
            for (Spaces cell : row) {
                assertEquals(Spaces.EMPTY, cell);
            }
        }
    }

    @Test
    void setMapCoordinateUpdatesTheSpecifiedCell() {
        Coordinate cell = new Coordinate(2, 5);

        map.setMapCoordinate(cell, Spaces.DOT);

        assertEquals(Spaces.DOT, map.getMap()[2][5]);
        assertEquals(Spaces.DOT, map.getSpace(cell));
        assertEquals(Spaces.EMPTY, map.getSpace(new Coordinate(5, 2)));
    }

    @Test
    void setDotsUpdatesTheCounter() {
        map.setDots(3);

        assertEquals(3, map.getDots());
    }

    @Test
    void hasWonIsTrueWhenNoDotsRemain() {
        assertFalse(map.hasWon());

        map.setDots(0);
        assertTrue(map.hasWon());

        map.setDots(-1);
        assertTrue(map.hasWon());
    }

    @Test
    void isWalkableAllowsEmptyCellsAndDotsButBlocksWallsAndGhostDoors() {
        Coordinate cell = new Coordinate(2, 5);
        assertTrue(map.isWalkable(cell));

        map.setMapCoordinate(cell, Spaces.DOT);
        assertTrue(map.isWalkable(cell));

        map.setMapCoordinate(cell, Spaces.WALL);
        assertFalse(map.isWalkable(cell));

        map.setMapCoordinate(cell, Spaces.GHOSTDOOR);
        assertFalse(map.isWalkable(cell));
    }

    @ParameterizedTest
    @ValueSource(booleans = {true, false})
    void savesAndLoadsMap(boolean isDefault, @TempDir Path directory) throws Exception {
        Path java = Path.of(System.getProperty("java.home"), "bin", "java");
        if (File.separatorChar == '\\') {
            java = java.resolveSibling("java.exe");
        }

        Path testClasses = Path.of(
                MapTest.class.getProtectionDomain().getCodeSource().getLocation().toURI());
        Path gameClasses = Path.of(
                Map.class.getProtectionDomain().getCodeSource().getLocation().toURI());
        String classpath = testClasses + File.pathSeparator + gameClasses;

        Process process = new ProcessBuilder(java.toString(), "-ea", "-cp", classpath,
                SaveLoadCheck.class.getName(), Boolean.toString(isDefault))
                .directory(directory.toFile())
                .redirectErrorStream(true)
                .start();

        String output = new String(process.getInputStream().readAllBytes());
        assertEquals(0, process.waitFor(), output);

        String fileName = isDefault ? "default.txt" : "edited.txt";
        assertTrue(Files.isRegularFile(directory.resolve(fileName)));
    }

    public static class SaveLoadCheck {

        public static void main(String[] args) throws Exception {
            boolean isDefault = Boolean.parseBoolean(args[0]);
            Coordinate pacman = new Coordinate(19, 13);
            Coordinate ghost = new Coordinate(9, 11);
            Coordinate cell = new Coordinate(2, 5);
            Map original = new Map(pacman, ghost, 1);
            original.setMapCoordinate(cell, Spaces.DOT);

            original.saveFile(isDefault);
            Map loaded = Map.loadFile(isDefault);

            assert loaded.getSpace(cell) == Spaces.DOT : "The dot was not restored";
            assert loaded.getDots() == 1 : "The dot count was not restored";
            assert pacman.equals(loaded.getPacManCoordinate()) : "Pacman spawn was not restored";
            assert ghost.equals(loaded.getGhostSpawnCoordinate()) : "Ghost spawn was not restored";
        }
    }
}