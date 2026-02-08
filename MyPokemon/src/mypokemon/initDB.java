/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mypokemon;
import java.sql.*;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author suzuk
 */
public class initDB {
    
    private final String url = "jdbc:mysql://localhost:3306/mypokemon";
    private final String dbUsername = "root";
    private final String dbPassword = "";
    public Connection conn;
    public static int currentSessionUser;
    
    public initDB(){
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            conn = DriverManager.getConnection(url, dbUsername, dbPassword);

        } catch (SQLException ex) {
            Logger.getLogger(initDB.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(initDB.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public int checkLogin(String username, String password) {
        int ret = -1;
//        -1 = failed
//        0 = user
//        1 = admin
        try {
            String query = "SELECT * FROM users WHERE user_name = ? AND password = ?";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, username);
            stmt.setString(2, password);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                System.out.println("Login successful!");
                currentSessionUser = rs.getInt("id");
                System.out.println("" + currentSessionUser);
                if(rs.getBoolean("is_admin")){
                    ret = 1;
                } else {
                    ret = 0;
                }
                rs.close();
                stmt.close();
                return ret;
            } else {
                System.out.println("Invalid credentials!");
                rs.close();
                stmt.close();
                return ret;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ret;
    }
    
    public ResultSet getUsersInBatches(int batchSize, int offset) {
        ResultSet rs = null;
        try {

            String query = "SELECT * FROM users LIMIT " + batchSize + " OFFSET " + offset;
            PreparedStatement stmt = conn.prepareStatement(query);

            rs = stmt.executeQuery(query);


        } catch (Exception e) {
            e.printStackTrace();
        }
        return rs;
    }
    
    public void saveCoordData(){
        System.out.println("Data save executed");
        try {
            String query = "UPDATE users SET x = ?, y = ? WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setInt(1, MyPokemon.mainMapController.getX());
            stmt.setInt(2, MyPokemon.mainMapController.getY());
            stmt.setInt(3, currentSessionUser);
            stmt.executeUpdate();
            stmt.close();
            System.out.println("x: " + MyPokemon.mainMapController.getX());
            System.out.println("y: " + MyPokemon.mainMapController.getY());
            System.out.println("user_id: " + currentSessionUser);
        } catch (SQLException ex) {
            Logger.getLogger(initDB.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public void saveCurrentParty(){
        int i;
        for(i = 0; i < 3; i++){
            if(MyPokemon.party[i].is_exist){
                try {
                    String query = "UPDATE monsters SET "
                            + "level = ?, "
                            + "exp = ?, "
                            + "HP = ?, "
                            + "nick_name = ?, "
                            + "IV_hp = ?, "
                            
                            + "IV_atk = ?, "
                            + "IV_defense = ?, "
                            + "IV_speed = ?, "
                            + "EV_hp = ?, "
                            + "EV_atk = ?, "
                            
                            + "EV_defense = ?, "
                            + "EV_speed = ? "
                            + "WHERE id = ?";
                    
                    PreparedStatement stmt = conn.prepareStatement(query);
                    
                    stmt.setInt(1, MyPokemon.party[i].level);
                    stmt.setInt(2, (int)MyPokemon.party[i].exp);
                    stmt.setInt(3, MyPokemon.party[i].HP);
                    stmt.setString(4, MyPokemon.party[i].nickName);
                    stmt.setInt(5, MyPokemon.party[i].IVHp);
                    
                    stmt.setInt(6, MyPokemon.party[i].IVAtk);
                    stmt.setInt(7, MyPokemon.party[i].IVDef);
                    stmt.setInt(8, MyPokemon.party[i].IVSpd);
                    stmt.setInt(9, MyPokemon.party[i].EVHp);
                    stmt.setInt(10, MyPokemon.party[i].EVAtk);
                    
                    stmt.setInt(11, MyPokemon.party[i].EVDef);
                    stmt.setInt(12, MyPokemon.party[i].EVSpd);
                    stmt.setInt(13, MyPokemon.party[i].id);
                    
                    stmt.executeUpdate();
                    stmt.close();
                    System.out.println("Party updated successfully for ID: " + currentSessionUser);
                } catch (SQLException ex) {
                    Logger.getLogger(initDB.class.getName()).log(Level.SEVERE, null, ex);
                }
            } else {
                System.out.println("Empty slot: [" + i + "]");
            }
        }
    }
    
    public void insertNewMonster(MonsterData newMonster) {
        try {
            String query = "INSERT INTO monsters ("
                    + "level, exp, HP, nick_name, "
                    + "IV_hp, IV_atk, IV_defense, IV_speed, "
                    + "EV_hp, EV_atk, EV_defense, EV_speed, monster_specie_id, user_id"
                    + ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement stmt = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);

            stmt.setInt(1, newMonster.level);
            stmt.setInt(2, (int) newMonster.exp);
            stmt.setInt(3, newMonster.HP);
            stmt.setString(4, newMonster.name);

            stmt.setInt(5, newMonster.IVHp);
            stmt.setInt(6, newMonster.IVAtk);
            stmt.setInt(7, newMonster.IVDef);
            stmt.setInt(8, newMonster.IVSpd);

            stmt.setInt(9, newMonster.EVHp);
            stmt.setInt(10, newMonster.EVAtk);
            stmt.setInt(11, newMonster.EVDef);
            stmt.setInt(12, newMonster.EVSpd);
            stmt.setInt(13, newMonster.specieId);
            stmt.setInt(14, currentSessionUser);

            int affectedRows = stmt.executeUpdate();
            if (affectedRows > 0) {
                // Retrieve the generated key
                ResultSet generatedKeys = stmt.getGeneratedKeys();
                if (generatedKeys.next()) {
                    int autoGeneratedId = generatedKeys.getInt(1);
                    System.out.println("New monster inserted with ID: " + autoGeneratedId);
                }
                generatedKeys.close();
            } else {
                System.out.println("Inserting the monster failed, no ID obtained.");
            }

            stmt.close();
        } catch (SQLException ex) {
            Logger.getLogger(initDB.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void saveUserData(){
        try {
            String query = "UPDATE users SET "
                    + "x = ?, "
                    + "y = ?, "
                    + "money = ?, "
                    + "ball = ? "
                    + "WHERE id = ?";

            PreparedStatement stmt = conn.prepareStatement(query);

            stmt.setInt(1, MyPokemon.mainMapController.getX());
            stmt.setInt(2, MyPokemon.mainMapController.getY());
            stmt.setInt(3, MyPokemon.money);
            stmt.setInt(4, MyPokemon.ball);
            stmt.setInt(5, currentSessionUser);

            stmt.executeUpdate();
            stmt.close();
            System.out.println("User data updated successfully for ID: " + currentSessionUser);
        } catch (SQLException ex) {
            Logger.getLogger(initDB.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public void getUserData() {
        try {
            String query = "SELECT * FROM users WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setInt(1, currentSessionUser);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                MyPokemon.coordX = rs.getInt("x");
                MyPokemon.coordY = rs.getInt("y");
                MyPokemon.money = rs.getInt("money");
                MyPokemon.ball = rs.getInt("ball");

                System.out.println("User data retrieved for ID: " + currentSessionUser);
            } else {
                System.err.print("No user found with ID: " + currentSessionUser);
            }

            rs.close();
            stmt.close();
        } catch (SQLException ex) {
            Logger.getLogger(initDB.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public int[] getSavedCoord() {
        ResultSet rs = null;
        int arr[] = new int[2];

        try {
            String query = "SELECT * FROM users WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setInt(1, currentSessionUser);

            rs = stmt.executeQuery();

            if (rs.next()) {
                arr[0] = rs.getInt("x");
                arr[1] = rs.getInt("y");
            } else {
                // handle case when no rows are returned for the given user id
                // set default values or throw an exception
            }
        } catch (SQLException ex) {
            Logger.getLogger(initDB.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                if (rs != null) {
                    rs.close();
                }
            } catch (SQLException ex) {
                Logger.getLogger(initDB.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return arr;
    }
    
    public void banUser(int id){
        if (JOptionPane.showConfirmDialog(null, "Are you sure you want to delete row with ID " + id + "?") == JOptionPane.YES_OPTION) {
            try {
                Statement stmt = conn.createStatement();
                stmt.executeUpdate("DELETE FROM mytable WHERE ID=" + id);
            } catch (SQLException ex) {
                System.out.println("Error: Could not delete row with ID " + id);
            }
        }
    }
    
    public MonsterData[] getBasicSpecies() {
        ArrayList<MonsterData> speciesList = new ArrayList<>();
        try {
            String query = "SELECT * FROM monster_species";
            PreparedStatement stmt = conn.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                MonsterData stats = new MonsterData();
                stats.is_exist = true;
                stats.specieId = rs.getInt("id");
                stats.name = rs.getString("name");
                stats.baseHp = rs.getInt("base_hp");
                stats.baseAtk = rs.getInt("base_atk");
                stats.baseDef = rs.getInt("base_defense");
                stats.baseSpd = rs.getInt("base_speed");
                stats.baseCoin = rs.getInt("base_coin");
                stats.baseExp = rs.getInt("base_exp");
                stats.EVType = rs.getInt("EV_type");
                stats.EVAmount = rs.getInt("EV_amount");
                stats.catchRate = rs.getInt("catch_rate");
                stats.type = rs.getInt("type");
                stats.imgPath = rs.getString("img_path");
                speciesList.add(stats);
            }
            rs.close();
            stmt.close();
        } catch (SQLException ex) {
            Logger.getLogger(initDB.class.getName()).log(Level.SEVERE, null, ex);
        }
        return speciesList.toArray(new MonsterData[0]);
    }
    
    public MonsterData[] getSpecialSpecies() {
        ArrayList<MonsterData> speciesList = new ArrayList<>();
        try {
            String query = "SELECT * FROM monster_species WHERE is_special = 1";
            PreparedStatement stmt = conn.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                MonsterData stats = new MonsterData();
                stats.is_exist = true;
                stats.specieId = rs.getInt("id");
                stats.name = rs.getString("name");
                stats.baseHp = rs.getInt("base_hp");
                stats.baseAtk = rs.getInt("base_atk");
                stats.baseDef = rs.getInt("base_defense");
                stats.baseSpd = rs.getInt("base_speed");
                stats.baseCoin = rs.getInt("base_coin");
                stats.baseExp = rs.getInt("base_exp");
                stats.EVType = rs.getInt("EV_type");
                stats.EVAmount = rs.getInt("EV_amount");
                stats.catchRate = rs.getInt("catch_rate");
                stats.type = rs.getInt("type");
                stats.imgPath = rs.getString("img_path");
                speciesList.add(stats);
            }
            rs.close();
            stmt.close();
        } catch (SQLException ex) {
            Logger.getLogger(initDB.class.getName()).log(Level.SEVERE, null, ex);
        }
        return speciesList.toArray(new MonsterData[0]);
    }
    
    public MonsterData[] getCurrentParty() {    //fix and adapt to new db structure
        ArrayList<MonsterData> partyList = new ArrayList<>();
        int partyCount = 0;
        try {
            String query = "SELECT m.*, ms.id AS ms_id, ms.* FROM monsters m "
                    + "JOIN monster_species ms ON m.monster_specie_id = ms.id "
                    + "WHERE m.user_id = ? "
                    + "ORDER BY m.id DESC "
                    + "LIMIT 3";
//            String query = "SELECT m.*, ms.id as ms_id, ms.* FROM monsters m "
//                    + "JOIN monster_species ms ON m.monster_specie_id = ms.id "
//                    + "JOIN users ON "

            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setInt(1, currentSessionUser);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                partyCount++;
                MonsterData stats = new MonsterData();
                stats.is_exist = true;
                stats.id = rs.getInt("id");
                stats.HP = rs.getInt("HP");
                stats.nickName = rs.getString("nick_name");
                stats.level = rs.getInt("level");
                stats.exp = rs.getInt("exp");
                stats.IVHp = rs.getInt("IV_hp");
                stats.IVAtk = rs.getInt("IV_atk");
                stats.IVDef = rs.getInt("IV_defense");
                stats.IVSpd = rs.getInt("IV_speed");
                stats.EVHp = rs.getInt("EV_hp");
                stats.EVAtk = rs.getInt("EV_atk");
                stats.EVDef = rs.getInt("EV_defense");
                stats.EVSpd = rs.getInt("EV_speed");

                stats.specieId = rs.getInt("ms_id");
                stats.name = rs.getString("name");
                stats.baseHp = rs.getInt("base_hp");
                stats.baseAtk = rs.getInt("base_atk");
                stats.baseDef = rs.getInt("base_defense");
                stats.baseSpd = rs.getInt("base_speed");
                stats.baseCoin = rs.getInt("base_coin");
                stats.baseExp = rs.getInt("base_exp");
                stats.EVType = rs.getInt("EV_type");
                stats.EVAmount = rs.getInt("EV_amount");
                stats.catchRate = rs.getInt("catch_rate");
                stats.type = rs.getInt("type");
                stats.imgPath = rs.getString("img_path");
                partyList.add(stats);
            }
            rs.close();
            stmt.close();
        } catch (SQLException ex) {
            Logger.getLogger(initDB.class.getName()).log(Level.SEVERE, null, ex);
        }
        int i;
        for(i = partyCount; i < 3; i++){
            MonsterData stats = new MonsterData();
            stats.is_exist = false;
            stats.level = 0;
            partyList.add(stats);            
        }
        return partyList.toArray(new MonsterData[0]);
    }
}