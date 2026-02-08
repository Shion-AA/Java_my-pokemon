/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mypokemon;

/**
 *
 * @author suzuk
 */
public class MonsterData {
    public boolean is_exist = false;
    public int specieId;
    public String name;
    public int baseHp;
    public int baseAtk;
    public int baseDef;
    public int baseSpd;
    public int baseCoin;
    public int baseExp;
    public int EVType; // 1:hp 2:atk 3:defence 4:speed
    public int EVAmount; // 5 or 10
    public int catchRate; //base 10
    public int type; // 1:fire 2:water 3:grass
    public String imgPath; 
    
    public int id;
    public int level = 1;
    public int exp = 0;
    public String nickName; // = name
    public int IVHp;
    public int IVAtk;
    public int IVDef;
    public int IVSpd;
    public int EVHp = 0;
    public int EVAtk = 0;
    public int EVDef = 0;
    public int EVSpd = 0;
    public int HP;
            
}