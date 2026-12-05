package GUI;

import java.awt.*;

import javax.swing.*;


public class MainMenu {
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
        boolean isDefault=false;
        GamePanel gamePanel=new GamePanel(isDefault);
        EditPanel editPanel=new EditPanel(isDefault);
        main.add(menu,"menu");
        main.add(gamePanel, "gamePanel");
        main.add(editPanel, "editPanel");

        play.setActionCommand("play");
        play.addActionListener(new MenuActionListener(card, main));

        edit.setActionCommand("edit");
        edit.addActionListener(new MenuActionListener(card, main));

        exit.setActionCommand("exit");
        exit.addActionListener(new MenuActionListener(card, main));
        
        pacMan.setContentPane(main);
        pacMan.setSize(800, 600);
        pacMan.setVisible(true);
        pacMan.setResizable(false);
        pacMan.setLocationRelativeTo(null);
    }
}
