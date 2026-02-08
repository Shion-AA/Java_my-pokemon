package mypokemon;

import java.util.Random;

public class CombatPanelController {

    public class Monster {
        public boolean is_exist;
        public boolean is_alive;
        public int MaxHP;
        public int HP;
        public int atk;
        public int def;
        public int spd;
        public int status;
        public boolean is_joinedFight;
    }

    private static MonsterData wildMonsterData;
    private static Monster wildMonsterStats;
    private static MonsterData[] userMonstersData = new MonsterData[3];
    private static Monster[] userMonstersStats = new Monster[3];
    int currentMonster;

    private Random rand = new Random();
    CombatAreaPanel combatAreaPanel = MyPokemon.combatAreaPanel;

    private int userAction; // 1:atk 2:spe 3:swap 4:catch
    private int wildAction; // 1:atk 2:spe

    public void startCombat(int grassPatch) {
        initUserMonsters();
//        calcUserMonsterStats();
        initWildMonster(grassPatch);
//        calcWildMonsterStats();
        printMonsterStats();

        if (!is_ended()) {
            currentMonster = firstAliveMonster();
            combatAreaPanel.loadWildMonsterImage(wildMonsterData.imgPath);
            combatAreaPanel.loadPlayerMonsterImage(userMonstersData[currentMonster].imgPath);
            combatAreaPanel.updateWildStatusPanel(wildMonsterData.name, wildMonsterData.level, wildMonsterStats.HP, wildMonsterStats.MaxHP);
            combatAreaPanel.updateUserStatusPanel(userMonstersData[currentMonster].nickName, userMonstersData[currentMonster].level, userMonstersStats[currentMonster].HP, userMonstersStats[currentMonster].MaxHP);
            combatAreaPanel.showPanel();
            combatAreaPanel.enqueueAnim(
                    () -> combatAreaPanel.pauseForAnim(1000)
            );
            loadWildMonsterAnim();
            combatAreaPanel.enqueueAnim(
                    () -> combatAreaPanel.showDialog("Wild " + wildMonsterData.name + " has appeared!!"),
                    () -> combatAreaPanel.showDialog("Go " + userMonstersData[currentMonster].nickName + "!!")
            );
            loadUserMonsterAnim();
            newTurn();
        } else {
            
            endBattle();
        }

    }

    private int firstAliveMonster() {    //return first alive Monster
        int i;
        for (i = 0; i < 3 && !userMonstersStats[i].is_alive; i++) {
        }
        return i;
    }
    private boolean currUserMonsterAlive(){
        if(userMonstersStats[currentMonster].is_alive){
            return true;
        } else {
            return false;
        }
    }
    private boolean wildMonsterAlive(){
        if(wildMonsterStats.is_alive){
            return true;
        } else {
            return false;
        }
    }
    private int getNextMonster(){
        int i, x = currentMonster;
        for(i = 0; i < 2 && userMonstersStats[++x % 3].is_alive; i++){}
        System.out.println("next alive monter: " + x % 3);
        return x % 3;
    }
    private boolean is_ended() {     //if closing condition is met
        if (wildMonsterStats.is_alive && is_partyAlive()) {
            return false;
        } else {
            return true;
        }
    }
    private boolean is_swappable() {     //if atleast 1 except currentMonster is alive
        boolean ret = false;
        for (int i = 0; i != currentMonster && userMonstersStats[i].is_alive; i++) {
            ret = true;
        }
        return ret;
    }
    private boolean is_partyAlive() {    //if atleast one is alive
        if (userMonstersStats[0].is_alive || userMonstersStats[1].is_alive || userMonstersStats[2].is_alive) {
            return true;
        } else {
            return false;
        }
    }

    public void initWildMonster(int grassPatch) {
        int monsterCount = MyPokemon.species.length;
        int x = rand.nextInt(300);
        wildMonsterData = MyPokemon.species[x % (monsterCount - 1)];
        if (x == 299) {
            System.err.println("SUPER LUCKY! RARE MONSTER!");
            wildMonsterData = MyPokemon.species[monsterCount];
        }
        wildMonsterData.IVHp = rand.nextInt(16);
        wildMonsterData.IVAtk = rand.nextInt(16);
        wildMonsterData.IVDef = rand.nextInt(16);
        wildMonsterData.IVSpd = rand.nextInt(16);

        int partyAve = (int) (userMonstersData[0].level + userMonstersData[1].level + userMonstersData[2].level) / 3;
        if(partyAve > 100){
            partyAve = 100;
        }
        
        double randomValue = rand.nextDouble();
        double weightedValue = Math.pow(randomValue, 2);  // Quadratic weighting
        int finalValue = (int) (weightedValue * 21);  // Scale to 0-20. 0:11% 10:4% 20:3%
        
        System.out.println("Grass Patch scaler: " + grassPatch);
        wildMonsterData.level = (grassPatch - 1) * 2 + (finalValue + (int)partyAve / 5) * grassPatch;
        
        if (wildMonsterData.level > 120) {
            wildMonsterData.level = 120;
        } else if (wildMonsterData.level < 1) {
            wildMonsterData.level = 1;
        }

        wildMonsterData.baseHp += wildMonsterData.IVHp;
        wildMonsterData.baseAtk += wildMonsterData.IVAtk;
        wildMonsterData.baseDef += wildMonsterData.IVDef;
        wildMonsterData.baseSpd += wildMonsterData.IVSpd;

        wildMonsterStats = new Monster();
        wildMonsterStats.is_exist = true;
        wildMonsterStats.is_alive = true;

        int level = wildMonsterData.level;

        double bHP = wildMonsterData.baseHp;
        double bAtk = wildMonsterData.baseAtk;
        double bDef = wildMonsterData.baseDef;
        double bSpd = wildMonsterData.baseSpd;

        double iHP = wildMonsterData.IVHp;
        double iAtk = wildMonsterData.IVAtk;
        double iDef = wildMonsterData.IVDef;
        double iSpd = wildMonsterData.IVSpd;

        bHP += iHP;
        bAtk += iAtk;
        bDef += iDef;
        bSpd += iSpd;

        wildMonsterStats.MaxHP = calcMaxHP(bHP, level);
        wildMonsterStats.HP = wildMonsterStats.MaxHP;
        wildMonsterStats.atk = calcAtk(bAtk, level);
        wildMonsterStats.def = calcDef(bDef, level);
        wildMonsterStats.spd = calcSpd(bSpd, level);

        wildMonsterStats.status = 0;

        System.out.println("initWildMonster complete.\nName: " + wildMonsterData.name);
    }

    public void initUserMonsters() {
        userMonstersData = MyPokemon.party;
        int i;
        for (i = 0; i < 3; i++) {
            userMonstersStats[i] = new Monster();
            if (userMonstersData[i].is_exist) {
                int level = userMonstersData[i].level;
                double bHP = userMonstersData[i].baseHp;
                double bAtk = userMonstersData[i].baseAtk;
                double bDef = userMonstersData[i].baseDef;
                double bSpd = userMonstersData[i].baseSpd;

                double iHP = userMonstersData[i].IVHp;
                double iAtk = userMonstersData[i].IVAtk;
                double iDef = userMonstersData[i].IVDef;
                double iSpd = userMonstersData[i].IVSpd;

                double eHP = userMonstersData[i].EVHp;
                double eAtk = userMonstersData[i].EVAtk;
                double eDef = userMonstersData[i].EVDef;
                double eSpd = userMonstersData[i].EVSpd;

                int HP = userMonstersData[i].HP;

                bHP += iHP + (eHP / 5);
                bAtk += iAtk + (eAtk / 5);
                bDef += iDef + (eDef / 5);
                bSpd += iSpd + (eSpd / 5);

                userMonstersStats[i].is_exist = true;
                userMonstersStats[i].is_alive = HP > 0 ? true : false;

                userMonstersStats[i].MaxHP = calcMaxHP(bHP, level);
                userMonstersStats[i].HP = HP > userMonstersStats[i].MaxHP ? userMonstersStats[i].MaxHP : HP;
                userMonstersStats[i].atk = calcAtk(bAtk, level);
                userMonstersStats[i].def = calcDef(bDef, level);
                userMonstersStats[i].spd = calcSpd(bSpd, level);
                userMonstersStats[i].status = 0;
            } else {
                userMonstersStats[i].is_exist = false;
                userMonstersStats[i].is_alive = false;
            }
        }
    }

    public void loadUserMonsterAnim(){
        combatAreaPanel.enqueueAnim(
                () -> combatAreaPanel.appearUserMonster()
        );
    }    
    public void loadWildMonsterAnim(){
        combatAreaPanel.enqueueAnim(
                () -> combatAreaPanel.appearWildMonster()
        );
    }
    
    public void printMonsterStats() {   // for debug
        Monster monster = wildMonsterStats;
        System.out.println("Wild Monster:");
        System.out.println("  Name: " + wildMonsterData.name);
        System.out.println("  Level: " + wildMonsterData.level);
        System.out.println("  HP: " + monster.HP + "/" + monster.MaxHP);
        System.out.println("  Attack: " + monster.atk);
        System.out.println("  Defense: " + monster.def);
        System.out.println("  Speed: " + monster.spd);
        System.out.println("  Status: " + monster.status);
        System.out.println("  Alive: " + (monster.is_alive ? "Yes" : "No"));
        System.out.println("  IVs - HP: " + wildMonsterData.IVHp + ", Atk: " + wildMonsterData.IVAtk
                + ", Def: " + wildMonsterData.IVDef + ", Spd: " + wildMonsterData.IVSpd);
        System.out.println("  EVs - HP: " + wildMonsterData.EVHp + ", Atk: " + wildMonsterData.EVAtk
                + ", Def: " + wildMonsterData.EVDef + ", Spd: " + wildMonsterData.EVSpd);
        System.out.println("----------------------------");

        for (int i = 0; i < 3; i++) {
            monster = userMonstersStats[i];
            if (monster.is_exist) {
                System.out.println("Monster " + (i + 1) + ":");
                System.out.println("  Nickname: " + userMonstersData[i].nickName);
                System.out.println("  Level: " + userMonstersData[i].level);
                System.out.println("  HP: " + monster.HP + "/" + monster.MaxHP);
                System.out.println("  Attack: " + monster.atk);
                System.out.println("  Defense: " + monster.def);
                System.out.println("  Speed: " + monster.spd);
                System.out.println("  Status: " + monster.status);
                System.out.println("  Alive: " + (monster.is_alive ? "Yes" : "No"));
                System.out.println("  IVs - HP: " + userMonstersData[i].IVHp + ", Atk: " + userMonstersData[i].IVAtk
                        + ", Def: " + userMonstersData[i].IVDef + ", Spd: " + userMonstersData[i].IVSpd);
                System.out.println("  EVs - HP: " + userMonstersData[i].EVHp + ", Atk: " + userMonstersData[i].EVAtk
                        + ", Def: " + userMonstersData[i].EVDef + ", Spd: " + userMonstersData[i].EVSpd);
                System.out.println("----------------------------");
            } else {
                System.out.println("Monster " + (i + 1) + " is not available.");
                System.out.println("----------------------------");
            }
        }
    }

    public void attackClicked() {
        System.out.println("atk");
        userAction = 1;
        executeTurn();
    }

    public void specialClicked() {
        System.out.println("spe");
        combatAreaPanel.hidePanel();    //debug
        userAction = 2;
//        executeTurn();
    }

    public void swapClicked() {
        System.out.println("swp");
        userAction = 3;
        if(is_swappable()){
            executeTurn();
        } else {
            combatAreaPanel.enqueueAnim(
                    () -> combatAreaPanel.showDialog("You dont have any other monster to swap with..."),
                    () -> newTurn()
            );
            combatAreaPanel.executeAnim();
        }
    }

    public void catchClicked() {
        System.out.println("cth");
        int partyAve = (int) (userMonstersData[0].level + userMonstersData[1].level + userMonstersData[2].level) / 3;
        if (partyAve > 100) partyAve = 100;
        System.err.println("Party Average: " + partyAve);
        if (wildMonsterData.level <= partyAve + 20) {
            System.out.println("Catchable PartyAve: " + partyAve + " wildMons Level: " + wildMonsterData.level);
            userAction = 4;
            executeTurn();
        } else {
            combatAreaPanel.enqueueAnim(
                () -> combatAreaPanel.showDialog("This enemy is too strong to catch! Try again with stronger party!"),
                () -> newTurn()
            );
            combatAreaPanel.executeAnim();
        }
    }

    public void runClicked() {
        System.out.println("run");
//        endCombat();
        combatAreaPanel.enqueueAnim(
            () -> combatAreaPanel.showDialog("You fled..."),
            () -> combatAreaPanel.hidePanel()
        );
        combatAreaPanel.executeAnim();
    }

    public void executeTurn() {
        
        if (wildMonsterStats.spd > userMonstersStats[currentMonster].spd && (userAction != 3 && userAction != 4)) {
            System.out.println("Wild attacked first.");
            wildMonsterAction();
            userMonsterAction();
        } else {
            System.out.println("User attacked first.");
            userMonsterAction();
            wildMonsterAction();
        }
        
        if(!is_ended()){
            newTurn();
        } else {
            endBattle();
        }
        
    }

    public void wildMonsterAction() {
        if(wildMonsterAlive()){
            wildAction = rand.nextInt(2) + 1;
            wildAction = 1;
            switch (wildAction) {
                case 1:
                    wildMonsterAttack();
                    break;
                case 2:
                    break;
                default:
                    break;
            }
        }
    }

    public void wildMonsterAttack() {
        combatAreaPanel.enqueueAnim(
            () -> combatAreaPanel.showDialog("" + wildMonsterData.name + "'s attack!")
        );
        if(!wildMonsterSlagOff()){
            if(!attackMissed()){
                double atk = wildMonsterStats.atk;
                double enemyDef = userMonstersStats[currentMonster].def;
                double typeDmgAmp = checkTypeAmp(wildMonsterData, userMonstersData[currentMonster]);
                int rawDmg = calcDmg(atk, enemyDef, typeDmgAmp);
                int dmg;
                if (rawDmg < 1) {
                    dmg = 1;
                } else {
                    dmg = rawDmg;
                }
                
                int userStartHP = userMonstersStats[currentMonster].HP;
                userMonstersStats[currentMonster].HP -= (int)dmg;
                if (userMonstersStats[currentMonster].HP < 1) {
                    userMonstersStats[currentMonster].HP = 0;
                    userMonstersStats[currentMonster].is_alive = false;
                }
                
                combatAreaPanel.enqueueAnim(
                        () -> combatAreaPanel.wildToUserAttack(),
                        () -> combatAreaPanel.dmgDealtToUserAnim(userStartHP, dmg, userMonstersStats[currentMonster].HP, userMonstersStats[currentMonster].MaxHP)
                );
            } else {
                combatAreaPanel.enqueueAnim(
                        () -> combatAreaPanel.showDialog("" + wildMonsterData.name + "'s attack missed...")
                );
            }
        } else {
            combatAreaPanel.enqueueAnim(
                    () -> combatAreaPanel.showDialog("Never mind, " + wildMonsterData.name + " decided to slag off instead...")
            );
        }
    }
    
    public boolean wildMonsterSlagOff() {
        boolean ret = false;
        int randValue = rand.nextInt(100);
        double level = wildMonsterData.level;
        if (level > 100) {
            level = 100;
        }
        if (randValue < (30 * ((100 - level) / 100))) { // 20% at level 1, 0% at levl 100
            ret = true;
        }
        return ret;
    }
    
    public boolean attackMissed(){
        boolean ret = false;
        int randValue = rand.nextInt(100);
        double level = wildMonsterData.level;
        if (level > 100) {
            level = 100;
        }
        if (randValue < (10 * ((100 - level) / 100))) { // 10% at level 1, 0% at levl 100
            ret = true;
        }
        return ret;
    }
    
    public double checkTypeAmp(MonsterData m1, MonsterData m2) {
        if (m1.type == ((m2.type + 1) % 3)) {
            combatAreaPanel.enqueueAnim(
                    () -> combatAreaPanel.showDialog("It's super effective!")
            );
            return 1.5;
        } else if (m2.type == ((m1.type + 1) % 3)) {
            combatAreaPanel.enqueueAnim(
                    () -> combatAreaPanel.showDialog("It's not very effective...")
            );
            return 0.67;
        } else {
            return 1.0;
        }
    }
    
    public void userMonsterAction(){
        if(currUserMonsterAlive()){
            switch (userAction) {
                case 1:
                    userMonsterAttack();
                    break;
                case 2:
                    break;
                case 3:
                    swapMonster();
                    break;
                case 4:
                    tryCatch();
                    break;
                default:
                    break;
            }
        }
    }
    
    public void userMonsterAttack(){
        combatAreaPanel.enqueueAnim(
                () -> combatAreaPanel.showDialog("" + userMonstersData[currentMonster].name + "'s attack!")
        );

        if (!attackMissed()) {
            damageWildMonster();
            
            
        } else {
            combatAreaPanel.enqueueAnim(
                    () -> combatAreaPanel.showDialog("" + userMonstersData[currentMonster].name + "'s attack missed...")
            );
        }

    }
    
    public void damageUserMonster(int index, double dmg){
        
    }
    public void damageWildMonster(){
        double atk = userMonstersStats[currentMonster].atk;
        double enemyDef = wildMonsterStats.def;
        double typeDmgAmp = checkTypeAmp(userMonstersData[currentMonster], wildMonsterData);
        int rawDmg = calcDmg(atk, enemyDef, typeDmgAmp);
        int dmg;
        if (rawDmg < 1) {
            dmg = 1;
        } else {
            dmg = rawDmg;
        }
        int wildStartHP = wildMonsterStats.HP;
        wildMonsterStats.HP -= (int) dmg;
        
        if (wildMonsterStats.HP < 1) {
            wildMonsterStats.HP = 0;
            wildMonsterStats.is_alive = false;
        }
        System.out.println("After user attack of: " + dmg + "\nHP: " + wildMonsterStats.HP);

        combatAreaPanel.enqueueAnim(
                () -> combatAreaPanel.userToWildAttack(),
                () -> combatAreaPanel.dmgDealtToWildAnim(wildStartHP, dmg, wildMonsterStats.HP, wildMonsterStats.MaxHP)
        );
        if (!wildMonsterAlive()) {    //is dead
            combatAreaPanel.enqueueAnim(
                    () -> combatAreaPanel.showDialog("Wild " + wildMonsterData.name + " fainted!")
//                    () -> combatAreaPanel.wildMonsterFaintAnim()    //make this
            );
        }
    } 
    
    public void tryCatch(){
        
        double catchRate = ((double)wildMonsterData.catchRate * 1) * (((double)1 - (double)wildMonsterData.level /100) + 0.1);
        catchRate = catchRate + (catchRate * ((double)wildMonsterStats.HP / (double)wildMonsterStats.MaxHP));
        double x = (double)rand.nextInt(51);      //101
        System.out.println("Catch rate: " + catchRate);
        System.out.println("rand x: " + x);
        if(x < catchRate){
            combatAreaPanel.enqueueAnim(
                () -> combatAreaPanel.catchEnemySuccessAnim(),
                () -> combatAreaPanel.showDialog("Yay! You caught " + wildMonsterData.name +"!!!")
//                () -> MyPokemon.menuController.showPartyPanelClickable()
            );
        } else {
            combatAreaPanel.enqueueAnim(
                    () -> combatAreaPanel.catchEnemyFailAnim(),
                    () -> combatAreaPanel.showDialog("Oh no! wild " + wildMonsterData.name +" got out!"),
                    () -> newTurn()
            );
        }
    }
    
    public void addCaughtMonster(int index){
        wildMonsterData.HP = wildMonsterStats.HP;
        MyPokemon.party[index] = wildMonsterData;
        MyPokemon.party[index].is_exist = true;
        MyPokemon.iDB.insertNewMonster(wildMonsterData);
        combatAreaPanel.clearAnimQueue();
//        MyPokemon.partyPanelController.hidePartyPanel();
        combatAreaPanel.enqueueAnim(
                () -> combatAreaPanel.pauseForAnim(1000),
                () -> winBattle()
                );
        combatAreaPanel.executeAnim();
    }
    
    public void swapMonster(){
        currentMonster = getNextMonster();
        combatAreaPanel.loadPlayerMonsterImage(userMonstersData[currentMonster].imgPath);
        combatAreaPanel.updateUserStatusPanel(userMonstersData[currentMonster].nickName, userMonstersData[currentMonster].level, userMonstersStats[currentMonster].HP, userMonstersStats[currentMonster].MaxHP);
    }
    
    public void newTurn(){
        combatAreaPanel.enqueueAnim(
            () -> combatAreaPanel.showDialog("What should " + userMonstersData[currentMonster].nickName + " do?"),
            () -> {
                combatAreaPanel.hideDialogBox();
                combatAreaPanel.resetCombatActionButtons();
                combatAreaPanel.showCombatActionButtons();
                combatAreaPanel.clearAnimQueue();
            });
        combatAreaPanel.executeAnim();
    }
    
    public void endBattle() {
        System.err.println("Battle Ended");
        if(is_partyAlive()){    //win
            
            for (int i = 0; i < 3; i++) {
                String userName = userMonstersData[i].nickName;
                int userLevel = userMonstersData[i].level;
                int wildLevel = wildMonsterData.level;

                if (userMonstersStats[i].is_joinedFight && userMonstersStats[i].is_exist) { //reward for monsters that fought
                    if(userMonstersData[i].level < 100){    //exp
                        combatAreaPanel.enqueueAnim(
                                () -> combatAreaPanel.showDialog(userName + "gained" + (wildMonsterData.baseExp * wildLevel) + "exp!")
                        );
                        double requiredExp = Math.pow((4.0 * userLevel), 3) / 5;
                        if ((userMonstersData[i].exp += (wildMonsterData.baseExp * wildLevel)) >= requiredExp) {    //level up
                            userMonstersData[i].exp -= requiredExp;
                            userMonstersData[i].level++;
                            combatAreaPanel.enqueueAnim(
                                    () -> combatAreaPanel.showDialog(userName + " leveled up to level " + userLevel + "!")
                            );
                        }
                    }
                    getEV(i);
                }
                userMonstersData[i].HP = userMonstersStats[i].HP;
                 
                MyPokemon.party[i] = userMonstersData[i];
            }
            
            int moneyReward = wildMonsterData.baseCoin * wildMonsterData.level;
            combatAreaPanel.enqueueAnim(
                    () -> combatAreaPanel.showDialog("You won! You earned " + moneyReward + " money!"),
                    () -> combatAreaPanel.hidePanel()
            );
            MyPokemon.money += moneyReward;
            
        } else {    //lose
            
            for(int i = 0; i < 3; i++){
                if(userMonstersStats[i].is_exist){
                    userMonstersData[i].HP = userMonstersStats[i].MaxHP;
                }
                MyPokemon.party[i] = userMonstersData[i];
            }
            combatAreaPanel.enqueueAnim(
                () -> combatAreaPanel.showDialog("All your monsters are fainted... You lost the battle..."),
                () -> combatAreaPanel.showDialog("You lost " + (MyPokemon.money /= 2) + " money and returned home..."),
                () -> {
                    combatAreaPanel.hidePanel();
                    MyPokemon.mainMap.requestFocusInWindow();
                    MyPokemon.mainMapController.toHome();
                }
            );
        }
        
        MyPokemon.iDB.saveCurrentParty();
        MyPokemon.iDB.saveCoordData();
        MyPokemon.iDB.saveUserData();
        combatAreaPanel.executeAnim();
    }
    
    private void winBattle(){       //delete?
        for (int i = 0; i < 3; i++) {
            String userName = userMonstersData[i].nickName;
            int userLevel = userMonstersData[i].level;
            int wildLevel = wildMonsterData.level;

            if (userMonstersStats[i].is_joinedFight && userMonstersStats[i].is_exist) { //reward for monsters
                if (userMonstersData[i].level < 100) {    //exp
                    double requiredExp = Math.pow((4.0 * userLevel), 3) / 5;
                    if ((userMonstersData[i].exp += (wildMonsterData.baseExp * wildLevel)) >= requiredExp) {
                        userMonstersData[i].exp -= requiredExp;
                        userMonstersData[i].level++;
                        combatAreaPanel.enqueueAnim(
                                () -> combatAreaPanel.showDialog(userName + "gained" + (wildMonsterData.baseExp * wildLevel) + "exp!"),
                                () -> combatAreaPanel.showDialog(userName + " leveled up to level " + userLevel + "!")
                        );
                    }
                }
                getEV(i);
            }
            userMonstersData[i].HP = userMonstersStats[i].HP;

            MyPokemon.party[i] = userMonstersData[i];
        }

        int moneyReward = wildMonsterData.baseCoin * wildMonsterData.level;
        combatAreaPanel.enqueueAnim(
                () -> combatAreaPanel.showDialog("You won! You earned " + moneyReward + " money!"),
                () -> combatAreaPanel.hidePanel()
        );
        MyPokemon.money += moneyReward;

        MyPokemon.iDB.saveCurrentParty ();

        MyPokemon.iDB.saveCoordData ();

        MyPokemon.iDB.saveUserData ();

        combatAreaPanel.executeAnim ();
    }
    
    private void getEV(int index){
        int totalUserEV = userMonstersData[index].EVHp + userMonstersData[index].EVAtk + userMonstersData[index].EVDef + userMonstersData[index].EVSpd;
        if(totalUserEV < 256){
            switch(wildMonsterData.EVType){
                case 1:
                    userMonstersData[index].EVHp += wildMonsterData.EVAmount;
                    break;
                case 2:
                    userMonstersData[index].EVAtk += wildMonsterData.EVAmount;
                    break;
                case 3:
                    userMonstersData[index].EVDef += wildMonsterData.EVAmount;
                    break;
                case 4:
                    userMonstersData[index].EVSpd += wildMonsterData.EVAmount;
                    break;
            }
        }
        if (userMonstersData[index].EVHp > 255) {
            userMonstersData[index].EVHp = 255;
        }

        if (userMonstersData[index].EVAtk > 255) {
            userMonstersData[index].EVAtk = 255;
        }

        if (userMonstersData[index].EVDef > 255) {
            userMonstersData[index].EVDef = 255;
        }

        if (userMonstersData[index].EVSpd > 255) {
            userMonstersData[index].EVSpd = 255;
        }
    }
    
    private int calcDmg(double atk, double enemyDef, double typeDmgAmp){
        return (int) (((atk * 1.5) * (1.2 - (enemyDef / (enemyDef + 100))) - (enemyDef * 0.5)) * typeDmgAmp);
    }
    private int calcMaxHP(double bHP, int level){
        return 1 + (int) ((bHP / 5) + ((bHP / 100) * level));
    }
    private int calcAtk(double bAtk, int level){
        return 1+ (int) ((bAtk / 5) + ((bAtk / 100) * level));
    }
    private int calcDef(double bDef, int level){
        return 5 + (int) ((bDef / 5) + ((bDef / 100) * level));
    }
    private int calcSpd(double bSpd, int level){
        return 5 + (int) ((bSpd / 5) + ((bSpd / 100) * level));
    }
    
}
