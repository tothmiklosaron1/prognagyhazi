package GUI;

import java.awt.CardLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JPanel;
/**
 * Implements the buttonpress listener for the main menu. 
 * MenuActionListener
 */
public class MenuActionListener implements ActionListener {
    /** 
     * The menu's cardlayout.
     */
    private CardLayout card;
    /**
     * The current active Jpanel.
     */
    private JPanel current;
    /**
     * The full constructor.
     * @param card The current Cardlayout.
     * @param main The current mainmenu panel.
     */
    public MenuActionListener(CardLayout card, JPanel main) {
        this.card = card;
        this.current = main;
    }
    /**    (non-Javadoc)
     * Implements the buttonpress listener.
     * @param e The buttonpress.
     * @see java.awt.event.ActionListener#actionPerformed(java.awt.event.ActionEvent)
     */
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
