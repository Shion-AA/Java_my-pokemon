/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mypokemon;

import static java.lang.Thread.sleep;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JFrame;
import javax.swing.JLayeredPane;
import javax.swing.JPanel;

public class MyPokemon {
    static MainFrame mainFrame;
    static JFrame mainJF;
    static JLayeredPane mainLayeredPane;
    static MainMap mainMap;
    static MenuPanel menuPanel;
    static PartyPanel partyPanel;
    static JPanel grayHollow;
    static MCSprite mainCharSprite;
    static CombatAreaPanel combatAreaPanel;
    static JLayeredPane combatLayeredPane;
    static CombatPanelController combatPanelController;
    static JPanel dialogBox;
    static PartyPanelController partyPanelController;
    
    static MenuController menuController;
    static MainMapController mainMapController;

    static AutoSave autoSave;
    
    static initDB iDB = new initDB();
        
    public static MonsterData species[] = MyPokemon.iDB.getBasicSpecies();
    public static MonsterData specialSpecies[] = MyPokemon.iDB.getSpecialSpecies();
    public static MonsterData party[] = MyPokemon.iDB.getCurrentParty();
    public static int partyCount;
    static int coordX;
    static int coordY;
    static int money;
    static int ball;
    
    
    public MyPokemon() {

        mainFrame = new MainFrame();
        mainJF = mainFrame.MakeFrame();
        mainLayeredPane = mainFrame.MakeLayeredPane();
        mainMap = mainFrame.makeMainMap();
        grayHollow = mainFrame.makeGrayHollow();
        menuPanel = mainFrame.makeMenu();
        mainCharSprite = mainFrame.makeMCSprite();
        combatAreaPanel = mainFrame.makeCombatArea();
        partyPanel = mainFrame.makePartyPanel();
        combatLayeredPane = combatAreaPanel.getLayeredPane();
        dialogBox = combatAreaPanel.getDialogBox();
        
        int arr[] = iDB.getSavedCoord();
        System.out.println("0: " + arr[0]);
        System.out.println("1: " + arr[1]);
        mainMapController = new MainMapController(arr[0], arr[1]);
        menuController = new MenuController();
        partyPanelController = new PartyPanelController();
        combatPanelController = new CombatPanelController();
        
        
        mainMap.setVisible(true);
        mainMap.requestFocusInWindow();

        autoSave = new AutoSave();
        Thread t1 = new Thread(autoSave);
        t1.start();
    }

}
