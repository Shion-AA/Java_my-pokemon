 package mypokemon;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Insets;
import static java.lang.Thread.sleep;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JFrame;
import javax.swing.JLayeredPane;
import javax.swing.JPanel;

public class MainFrame {
    private static JFrame mainJF;
    private static JLayeredPane mainLayeredPane;
    private static MainMap mm;  //Jpanel
    private static MenuPanel mp;  //Jpanel
    private static MCSprite mcs;  //Jpanel
    private static CombatAreaPanel cap;  //Jpanel
    private static PartyPanel pp;
    
    private static Insets mainJFInset;
    private static int totalWidth = 0, totalHeight = 0;
    
    public JFrame MakeFrame() {
        mainJF = new JFrame("MyPokemon");
        mainJF.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        double tileSize = 24;
        int widthTileNum = 13;
        int heightTileNum = 9;
        int zoom = 3;

        int width = (int) (tileSize * widthTileNum * zoom);
        int height = (int) (tileSize * heightTileNum * zoom);

        mainJF.setSize(width, height);

        mainJF.setVisible(true);
        mainJFInset = mainJF.getInsets();
        totalWidth = width + mainJFInset.left + mainJFInset.right;
        totalHeight = height + mainJFInset.top + mainJFInset.bottom;
//        mainJF.setVisible(false);

        mainJF.setSize(totalWidth, totalHeight);
        mainJF.setLocationRelativeTo(null);
        mainJF.setLayout(new BorderLayout());
        mainJF.setResizable(false);

        mainJF.revalidate();
        mainJF.repaint();
        return mainJF;
    }
    
    public JLayeredPane MakeLayeredPane(){
        mainLayeredPane = new JLayeredPane();
        mainJF.add(mainLayeredPane);
        return mainLayeredPane;
    }
    
    public MainMap makeMainMap(){
        mm = new MainMap();
        mm.setBounds(0, 0, mainJF.getWidth(), mainJF.getHeight());
        mainLayeredPane.add(mm, 0);
        mainLayeredPane.moveToFront(mm);
        mm.setVisible(false);
        return mm;
    }
    
    public MCSprite makeMCSprite(){
        MCSprite mcs = new MCSprite();
        mcs.setLocation((mainJF.getWidth() - mainJFInset.left - mainJFInset.right - mcs.getWidth()) / 2,
                        (totalHeight  - mainJFInset.top - mainJFInset.bottom - mcs.getHeight()) / 2 - 24 * 3 / 3);
        mainLayeredPane.add(mcs, 1);
        mcs.setVisible(true);
        mainLayeredPane.moveToFront(mcs);
        return mcs;
    }
    
    public JPanel makeGrayHollow(){
//        JPanel gh = new JPanel();
        JPanel gh = new JPanel(){
            protected void paintComponent(Graphics g){
                g.setColor( getBackground() );
                g.fillRect(0, 0, getWidth(), getHeight());
                super.paintComponent(g);
            }
        };
        gh.setOpaque(false);
        gh.setBackground( new Color(0, 0, 0, 127) );
        gh.setSize(mainJF.getWidth(), mainJF.getHeight());
//        gh.setBackground(new Color(0,0,0,127));
        gh.setVisible(false);
        mainLayeredPane.add(gh, 5);
        return gh;
    }
    
    public MenuPanel makeMenu(){
        mp = new MenuPanel();
        mp.setVisible(false);
        mp.setLocation((mainJF.getWidth() - mp.getWidth()) / 2, (mainJF.getHeight() - mp.getHeight()) / 2);
//        mp.setBounds( 300, 450);
        mainLayeredPane.add(mp, 100);
        return mp;
    }
    
    public CombatAreaPanel makeCombatArea(){
        cap = new CombatAreaPanel();
        cap.setVisible(false);
        cap.setLocation((mainJF.getWidth() - cap.getWidth()) / 2, (mainJF.getHeight() - cap.getHeight()) / 2 - 50);
        mainLayeredPane.add(cap, 90);
        return cap;
    }
    
    public PartyPanel makePartyPanel(){
        pp = new PartyPanel();
        pp.setVisible(false);
        pp.setLocation((mainJF.getWidth() - pp.getWidth()) / 2, (mainJF.getHeight() - pp.getHeight()) / 2);
        mainLayeredPane.add(pp, 200);
        return pp;
    }
    
}