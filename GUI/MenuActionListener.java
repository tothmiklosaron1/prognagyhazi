package GUI;

import java.awt.CardLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JPanel;

public class MenuActionListener implements ActionListener {
    private CardLayout card;
    private JPanel current;
    
    public MenuActionListener(CardLayout card, JPanel main) {
        this.card = card;
        this.current = main;
    }
    public void actionPerformed(ActionEvent e){
        if("play".equals(e.getActionCommand())){
            card.show(current,"gameScreen");
        }
        if("edit".equals(e.getActionCommand())){
            card.show(current, "editScreen");
        }
        if("exit".equals(e.getActionCommand())){
            System.exit(0);
        }
    }
}
