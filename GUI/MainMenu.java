package GUI;

import java.awt.*;
import java.awt.event.*;

import javax.swing.*;
import javax.swing.border.Border;

import java.awt.event.*;

public class MainMenu {
    public MainMenu() {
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
        GamePanel gamePanel=new GamePanel();
        EditPanel editPanel=new EditPanel();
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
