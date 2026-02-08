/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mypokemon;

import java.awt.Color;
import java.awt.Font;
import java.io.InputStream;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.LineBorder;

/**
 *
 * @author suzuk
 */
public class CombatStatusPanel extends JPanel{
    
    private JLabel name;
    private JLabel lv;
    private JLabel hpLabel;
    private JLabel maxhp;
    private JLabel hp;
    private JLabel slash;
    private JLabel dmgPopUp1;
    private JLabel dmgPopUp2;
    
    public CombatStatusPanel() {
        setSize(225, 50);
        setVisible(true);
        setOpaque(false);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        name = setUpLabel("Undefined");
        name.setFont(loadFont(20));
        name.setAlignmentX(CENTER_ALIGNMENT);
        add(name);

        JPanel bottomRow = new JPanel();
        bottomRow.setLayout(new BoxLayout(bottomRow, BoxLayout.X_AXIS));
        bottomRow.setOpaque(false);

        lv = setUpLabel("0");
        lv.setFont(loadFont(20));
        lv.setAlignmentX(CENTER_ALIGNMENT);
        
        hpLabel = setUpLabel("HP: ");
        hpLabel.setFont(loadFont(20));
        hpLabel.setAlignmentX(CENTER_ALIGNMENT);
        
        hp = setUpLabel("0");
        hp.setFont(loadFont(24));
        hp.setAlignmentX(CENTER_ALIGNMENT);
        
        slash = setUpLabel("/");
        slash.setFont(loadFont(20));
        slash.setAlignmentX(CENTER_ALIGNMENT);
        
        maxhp = setUpLabel("0");
        maxhp.setFont(loadFont(20));
        maxhp.setAlignmentX(CENTER_ALIGNMENT);
        
        bottomRow.add(Box.createHorizontalStrut(10));
        bottomRow.add(lv);
        bottomRow.add(Box.createHorizontalStrut(30));
        bottomRow.add(hpLabel);
        bottomRow.add(Box.createHorizontalStrut(10));
        bottomRow.add(hp);
        bottomRow.add(Box.createHorizontalStrut(10));
        bottomRow.add(slash);
        bottomRow.add(Box.createHorizontalStrut(10));
        bottomRow.add(maxhp);
        bottomRow.add(Box.createHorizontalStrut(30));
        add(bottomRow);
        
        dmgPopUp1 = setUpLabel("0");
        dmgPopUp2 = setUpLabel("0");
        
        dmgPopUp1.setVisible(false);
        dmgPopUp2.setVisible(false);
    }
    
    public JLabel setUpLabel(String str){
        JLabel temp = new JLabel(str);
        temp.setFocusable(false);
        return temp;
    }
    
//    public void setName(String str){
//    }
//    public void setLevel(int level){
//    }
//    public void setMaxHP(int maxHP){
//    }
    public void setHP(int HP, int MaxHP){
        hp.setText("" + HP);
        double perc = (double) HP / MaxHP;
//        System.out.println("" + perc);
        if (perc <= (double)1 / 3) {
            hp.setForeground(Color.red);
        } else if (perc <= (double)2 / 3) {
            hp.setForeground(Color.orange);
        } else {
            hp.setForeground(Color.green);
        }
    }
    
//    public void checkLowHP(int HP, int MaxHP){
//
//    }
    
    public void setStatus(String str, int level, int maxHP, int HP){
        name.setText(str);
        System.out.println("Name: " + str);
        lv.setText("Lv." + level);
        System.out.println("Level: " + level);
        setHP(HP, maxHP);
        maxhp.setText("" + maxHP);
        System.out.println("MaxHP: " + maxHP);
    }
    
    public Font loadFont(float fontSize){
        Font f = null;
        try {
            InputStream fontStream = getClass().getResourceAsStream("/mypokemon/fonts/Orange Kid.otf");
            f = Font.createFont(Font.TRUETYPE_FONT, fontStream).deriveFont(fontSize);
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Error loading font");
        }
        
        if (f == null) {
            f = new Font("Arial", Font.PLAIN, 16);
        }
        
        return f;
    }
}
