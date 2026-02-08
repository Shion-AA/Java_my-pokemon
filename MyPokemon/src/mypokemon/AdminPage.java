/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mypokemon;
import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import mypokemon.initDB;

public class AdminPage extends JFrame{
        private int batchSize = 10;
        private int offset = 0;
    
    private static initDB iDB;
    
    public AdminPage(initDB a) {
        iDB = a;
        setSize(600, 400);
        setVisible(true);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getBatch();
    }
    
    public void getBatch(){
        ResultSet rs = iDB.getUsersInBatches(batchSize, offset);
        offset += batchSize;
        
        String[] columnNames = {"ID", "Name", "Money", "Ball", "Heal"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0);
        
        try {
            while(rs.next()){
                model.addRow(new Object[]{rs.getInt("id"), rs.getString("name"), rs.getInt("money"), rs.getInt("ball"), rs.getInt("heal")});
                JButton button = new JButton("Click");
                button.setVisible(true);
                button.setSize(20,30);
                button.addActionListener(new ButtonClickListener(rs.getInt("id")));
            }
            add(new JScrollPane(new JTable(model)));
        } catch (SQLException ex) {
            Logger.getLogger(AdminPage.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}

class ButtonClickListener implements ActionListener {
    private int id;
    private static initDB iDB;

    public ButtonClickListener(int id) {
        this.id = id;
        iDB = new initDB();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        iDB.banUser(id);
        System.out.println("Button clicked for ID: " + id);
    }
}
