/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mypokemon;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author suzuk
 */
public class AutoSave implements Runnable{
    initDB iDB = new initDB();
    @Override
    public void run(){
        while(true){
            iDB.saveCurrentParty();
            iDB.saveCoordData();
            iDB.saveUserData();
            System.out.println("saved?");
            try {
                Thread.sleep(30000);
            } catch (InterruptedException ex) {
                Logger.getLogger(AutoSave.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }
}
