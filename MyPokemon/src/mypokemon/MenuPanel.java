/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mypokemon;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.io.InputStream;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.border.Border;

/**
 *
 * @author suzuk
 */
public class MenuPanel extends JPanel{
    public MenuPanel() {
        setSize(300, 450);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(Color.WHITE);
        Border border = BorderFactory.createLineBorder(Color.BLACK, 2);
        setBorder(border);
        
        JButton partyBtn = new JButton("Party");
        JButton itemBtn = new JButton("Item");
        JButton settingBtn = new JButton("Setting");
        JButton saveBtn = new JButton("Save");

        partyBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        itemBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        settingBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        saveBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        add(Box.createVerticalGlue());
        add(partyBtn);
        add(Box.createVerticalStrut(30));
        add(itemBtn);
        add(Box.createVerticalStrut(30));
        add(settingBtn);
        add(Box.createVerticalStrut(30));
        add(saveBtn);
        add(Box.createVerticalGlue());
        
        JButton prevBtn = new JButton();
        prevBtn.setForeground(Color.red);
        prevBtn.setFont(loadFont(16f));
        prevBtn.setSize(25, 5);
        prevBtn.setPreferredSize(new Dimension(25, 5));
        prevBtn.setLocation(0, 0);
        prevBtn.setFocusPainted(false);
        prevBtn.setContentAreaFilled(false);
        prevBtn.setBackground(Color.LIGHT_GRAY);
        add(prevBtn);
        
        JButton nextBtn = new JButton();
        nextBtn.setForeground(Color.red);
        nextBtn.setFont(loadFont(16f));
        nextBtn.setSize(100, 50);
        nextBtn.setPreferredSize(new Dimension(100, 50));
        nextBtn.setLocation(getWidth() - 25, 0);
        nextBtn.setFocusPainted(false);
        nextBtn.setBackground(Color.LIGHT_GRAY);
        add(nextBtn);
        
        partyBtn.addActionListener(e -> {
            System.out.println("party button clicked");
            MyPokemon.menuController.showPartyPanel();
//            MyPokemon.menuPanel.requestFocusInWindow();

        });
        itemBtn.addActionListener(e -> {
            System.out.println("item button clicked");
            MyPokemon.menuPanel.requestFocusInWindow();

        });
        settingBtn.addActionListener(e -> {
            System.out.println("setting button clicked");
            MyPokemon.menuPanel.requestFocusInWindow();

        });
        saveBtn.addActionListener(e -> {
            System.out.println("save button clicked");
            MyPokemon.iDB.saveCurrentParty();
            MyPokemon.iDB.saveCoordData();
            MyPokemon.iDB.saveUserData();
            MyPokemon.menuPanel.requestFocusInWindow();

        });
    }
    
    public Font loadFont(float size) {
        Font f = null;
        try {
            InputStream fontStream = getClass().getResourceAsStream("/mypokemon/fonts/Orange Kid.otf");
            f = Font.createFont(Font.TRUETYPE_FONT, fontStream).deriveFont(size);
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
