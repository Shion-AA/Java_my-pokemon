package mypokemon;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class MenuController extends KeyAdapter {

    public MenuController() {
        MyPokemon.menuPanel.addKeyListener(this);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int keyCode = e.getKeyCode();
        switch (keyCode) {
            case KeyEvent.VK_ESCAPE -> this.escPressed();
            default -> System.out.println("Error");
        }
    }

    public void escPressed() {
        System.out.println("Esc is pressed! by Menu");
        MyPokemon.grayHollow.setVisible(false);
        MyPokemon.menuPanel.setVisible(false);
        MyPokemon.mainMap.requestFocusInWindow();
    }
    
    public void showPartyPanel(){
        MyPokemon.grayHollow.setVisible(true);
        MyPokemon.menuPanel.setVisible(false);
//        MyPokemon.partyPanel.updateParty(MyPokemon.party);
        MyPokemon.partyPanel.showPartyPanel();

    }
    public void showPartyPanelClickable() {
        MyPokemon.grayHollow.setVisible(true);
        MyPokemon.menuPanel.setVisible(false);
//        MyPokemon.partyPanel.updatePartyClickable(MyPokemon.party);
        MyPokemon.partyPanel.setVisible(true);
        MyPokemon.mainLayeredPane.moveToFront(MyPokemon.partyPanel);
        MyPokemon.partyPanel.requestFocusInWindow();
    }
    
}