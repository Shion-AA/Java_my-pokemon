/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mypokemon;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.InputStream;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.border.Border;
import javax.swing.border.LineBorder;

/**
 *
 * @author suzuk
 */
public class CombatActionButtons extends JPanel{
    
    private CombatPanelController combatPanelController;
    
    private JButton attackBtn;
    private JButton specialBtn;
    private JButton swapBtn;
    private JButton catchBtn;
    private JButton runBtn;
            
    public CombatActionButtons() {
        setSize(600, 100);
        setLayout(new BoxLayout(this, BoxLayout.X_AXIS));
        setBackground(Color.GRAY);
        Border border = BorderFactory.createLineBorder(Color.BLACK, 2);
        setBorder(border);

        attackBtn = styleButton("Attack");
        specialBtn = styleButton("Special");
        swapBtn = styleButton("Swap");
        catchBtn = styleButton("Catch");
        runBtn = styleButton("Run");

        attackBtn.setAlignmentY(Component.CENTER_ALIGNMENT);
        specialBtn.setAlignmentY(Component.CENTER_ALIGNMENT);
        swapBtn.setAlignmentY(Component.CENTER_ALIGNMENT);
        catchBtn.setAlignmentY(Component.CENTER_ALIGNMENT);
        runBtn.setAlignmentY(Component.CENTER_ALIGNMENT);

        add(Box.createHorizontalGlue());
        add(attackBtn);
        add(Box.createHorizontalStrut(30));
        add(specialBtn);
        add(Box.createHorizontalStrut(30));
        add(swapBtn);
        add(Box.createHorizontalStrut(30));
        add(catchBtn);
        add(Box.createHorizontalStrut(30));
        add(runBtn);
        add(Box.createHorizontalGlue());

        attackBtn.addActionListener(e -> {
            System.out.println("attack button clicked");
            setBtnDisable();
            attackBtn.setForeground(Color.red);
            attackBtn.setBorder(new LineBorder(Color.RED, 3));
            MyPokemon.combatPanelController.attackClicked();
            MyPokemon.combatAreaPanel.requestFocusInWindow();
        });
        specialBtn.addActionListener(e -> {
            System.out.println("special button clicked");
            setBtnDisable();
            specialBtn.setForeground(Color.red);
            specialBtn.setBorder(new LineBorder(Color.RED, 3));
            MyPokemon.combatPanelController.specialClicked();
            MyPokemon.combatAreaPanel.requestFocusInWindow();
        });
        swapBtn.addActionListener(e -> {
            System.out.println("swap button clicked");
            setBtnDisable();
            swapBtn.setForeground(Color.red);
            swapBtn.setBorder(new LineBorder(Color.RED, 3));
            MyPokemon.combatPanelController.swapClicked();
            MyPokemon.combatAreaPanel.requestFocusInWindow();
        });
        catchBtn.addActionListener(e -> {
            System.out.println("catch button clicked");
            setBtnDisable();
            catchBtn.setForeground(Color.red);
            catchBtn.setBorder(new LineBorder(Color.RED, 3));
            MyPokemon.combatPanelController.catchClicked();
            MyPokemon.combatAreaPanel.requestFocusInWindow();
        });
        runBtn.addActionListener(e -> {
            System.out.println("run button clicked");
            setBtnDisable();
            runBtn.setForeground(Color.red);
            runBtn.setBorder(new LineBorder(Color.RED, 3));
            MyPokemon.combatPanelController.runClicked();
            MyPokemon.combatAreaPanel.requestFocusInWindow();
        });
    }
    
    public void setBtnDisable(){
        attackBtn.setEnabled(false);
        specialBtn.setEnabled(false);
        swapBtn.setEnabled(false);
        catchBtn.setEnabled(false);
        runBtn.setEnabled(false);
    }
    
    public void setBtnEnable(){
        attackBtn.setEnabled(true);
        specialBtn.setEnabled(true);
        swapBtn.setEnabled(true);
        catchBtn.setEnabled(true);
        runBtn.setEnabled(true);
    }
    
    public JButton styleButton(String text) {
        JButton button = new JButton(text);
        button.setPreferredSize(new Dimension(80,10));
                
        button.setBackground(new Color(192,192,192));
        button.setFont(loadFont(22f));
        button.setForeground(Color.BLACK);
        button.setBorder(new LineBorder(new Color(32,32,32), 2));
//        button.setIcon(null);
        button.setFocusPainted(false);
        button.setContentAreaFilled(false);
//        button.setBorderPainted(false);
        button.setOpaque(true);

        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setForeground(Color.YELLOW);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setForeground(Color.BLACK);
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                button.setForeground(Color.ORANGE);
            }
        });

        return button;
    }
    
    public void resetActionBtn(){
        setBtnEnable();
        attackBtn.setBorder(new LineBorder(new Color(32,32,32), 2));
        specialBtn.setBorder(new LineBorder(new Color(32,32,32), 2));
        swapBtn.setBorder(new LineBorder(new Color(32,32,32), 2));
        catchBtn.setBorder(new LineBorder(new Color(32,32,32), 2));
        runBtn.setBorder(new LineBorder(new Color(32,32,32), 2));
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
