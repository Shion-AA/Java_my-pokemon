/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mypokemon;

import javax.swing.JPanel;
import javax.swing.JLabel;

/**
 *
 * @author suzuk
 */
public class UserPanel extends JPanel{
    
    public UserPanel(int id, String name, int money, int ball, int heal){
        
        JLabel idField = new JLabel("id: " + id);
        JLabel nameField = new JLabel("name: " + name);
        JLabel moneyField = new JLabel("money: " + money);
        JLabel ballField = new JLabel("ball: " + ball);
        JLabel healField = new JLabel("heal: " + heal);
        
        this.add(idField);
        this.add(nameField);
        this.add(moneyField);
        this.add(ballField);
        this.add(healField);
        
        setSize(150, 50);
        setVisible(true);
    }
}
