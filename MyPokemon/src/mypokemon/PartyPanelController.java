package mypokemon;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class PartyPanelController extends KeyAdapter {

    public PartyPanelController() {
        MyPokemon.partyPanel.addKeyListener(this);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int keyCode = e.getKeyCode();
        switch (keyCode) {
            case KeyEvent.VK_ESCAPE ->
                this.escPressed();
            default ->
                System.out.println("Error");
        }
    }

    public void escPressed() {
        System.out.println("Esc is pressed! by Party PAnel");
        MyPokemon.partyPanel.setVisible(false);
        MyPokemon.menuController.escPressed();
    }
}