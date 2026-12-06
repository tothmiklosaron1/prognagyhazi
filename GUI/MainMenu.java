package GUI;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;
/**
 * The implementation of the main menu.
 * MainMenu
 */
public class MainMenu {
    /**
     * The gamePanel needs to be an attribute, because we need to pass the isDefault boolean. This requires a dinamic setter.
     *  */
    private GamePanel gamePanel;
    /**
     * The constructor of the mainmenu.
     * @throws Exception
     */
    public MainMenu() throws Exception {
        JFrame pacMan = new JFrame("PacMan");
        pacMan.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        CardLayout card = new CardLayout();
        JPanel main = new JPanel(card);
        JPanel menu = new JPanel(new GridBagLayout());
        JPanel buttons = new JPanel(new GridLayout(3, 1, 0, 8));

        JButton play = new JButton("Play");
        JButton edit = new JButton("Edit");
        JButton exit = new JButton("Exit");

        Dimension buttonSize = new Dimension(140, 45);

        play.setPreferredSize(buttonSize);
        edit.setPreferredSize(buttonSize);
        exit.setPreferredSize(buttonSize);

        buttons.add(play);
        buttons.add(edit);
        buttons.add(exit);

        menu.add(buttons);
        JPanel gameScreen = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton playBack = new JButton("Go back to the main menu");

        playBack.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                gamePanel.stopGame();
                gameScreen.remove(gamePanel);
                card.show(main, "menu");
            }
        });

        gameScreen.add(playBack);

        JPanel editScreen = new JPanel(new FlowLayout(FlowLayout.LEFT));
        EditPanel editPanel = new EditPanel();
        JButton restoreDefault = new JButton("Restore to default");
        JButton editBack = new JButton("Go back to the main menu");

        restoreDefault.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                editPanel.restoreDefault();
            }
        });

        editBack.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                editPanel.save();
                card.show(main, "menu");
            }
        });

        editScreen.add(editPanel);
        editScreen.add(restoreDefault);
        editScreen.add(editBack);

        main.add(menu, "menu");
        main.add(gameScreen, "gameScreen");
        main.add(editScreen, "editScreen");

        play.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    boolean isDefault = editPanel.checkIfDefaultMap();
                    gamePanel = new GamePanel(isDefault, playBack);
                    gameScreen.add(gamePanel, 0);
                    card.show(main, "gameScreen");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(
                            pacMan, "A pálya betöltése sikertelen: " + ex.getMessage());
                }
            }
        });

        edit.setActionCommand("edit");
        edit.addActionListener(new MenuActionListener(card, main));

        exit.setActionCommand("exit");
        exit.addActionListener(new MenuActionListener(card, main));

        pacMan.setContentPane(main);
        pacMan.pack();
        pacMan.setVisible(true);
        pacMan.setResizable(false);
        pacMan.setLocationRelativeTo(null);
    }
}
