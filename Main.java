import GUI.MainMenu;
import Mapcalculate.Coordinate;
import Mapcalculate.Spaces;
import Mapcalculate.*;
public class Main {
    public static void main(String[] args) {
        try {
            Map defaultMap = new Map(new Coordinate(1, 1), new Coordinate(0, 0), 1);
            defaultMap.getMap()[1][2] = Spaces.DOT;
            defaultMap.saveFile(true);
            MainMenu m = new MainMenu();
        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}