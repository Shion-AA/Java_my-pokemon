/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mypokemon;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.InputStream;
import java.util.LinkedList;
import java.util.Queue;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.BorderFactory;
import javax.swing.JLayeredPane;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.border.LineBorder;

public class CombatAreaPanel extends JPanel {
    private static MonsterImageLoader monster1Panel;
    private static MonsterImageLoader monster2Panel;
    private static BallSprite pokeball;
    private static combatBackGroundPanel combatBG;
    
    private static JLayeredPane combatLayeredPane;
    private static JPanel dialogBox;
    private static JTextArea dialog;
    private static CombatActionButtons combatActionButtons;
    private static CombatStatusPanel combatWildStatusPanel;
    private static CombatStatusPanel combatUserStatusPanel;
    
    public CombatAreaPanel(){
        setSize(600, 500);
        setLayout(null);
        setOpaque(false);

        combatLayeredPane = new JLayeredPane();
        combatLayeredPane.setBounds(0, 0, this.getWidth(), this.getHeight());
        combatLayeredPane.setLayout(null);
        this.add(combatLayeredPane);

        combatBG = new combatBackGroundPanel();
        combatBG.setLocation(0, 0);
        combatLayeredPane.add(combatBG, 1);

        monster1Panel = new MonsterImageLoader();
        monster2Panel = new MonsterImageLoader();

        monster1Panel.setLocation(65, 170);
//        init: 535-107, 0 - height
//        after anim: 165-107
        monster2Panel.setLocation(535-107, 0 - 107);

        combatLayeredPane.add(monster1Panel, 4);
        combatLayeredPane.add(monster2Panel, 4);

        pokeball = new BallSprite();
        pokeball.setVisible(false);
        combatLayeredPane.add(pokeball, 4);

        dialogBox = new JPanel();
        dialogBox.setLayout(null);
        dialogBox.setBackground(new Color(224,224,224));
        dialogBox.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(Color.BLACK, 3),
            new LineBorder(Color.BLACK, 2)
        ));
//        dialogBox.setBorder(new BevelBorder(BevelBorder.RAISED, Color.BLACK, Color.GRAY));
        dialogBox.setBounds(5, 305, 600 - 10, 100 - 10);
        dialogBox.setVisible(false);

        combatLayeredPane.add(dialogBox, 10);

        dialog = new JTextArea();
        dialog.setLayout(null);
        dialog.setBounds(10,5, dialogBox.getWidth() - 20, dialogBox.getHeight() - 10);
        dialog.setOpaque(false);
        dialog.setEditable(false);
        dialog.setFocusable(false);
        dialog.setLineWrap(true);
        dialog.setWrapStyleWord(true);
        dialog.setFont(loadFont());
        dialog.setText("");
        dialog.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent e) {
                System.out.println("skipped");
                cancelCurrentDialog();
            }
        });
        dialogBox.add(dialog);

        combatActionButtons = new CombatActionButtons();
        combatActionButtons.setLocation(0, combatBG.getHeight());
        combatActionButtons.setVisible(false);
        combatLayeredPane.add(combatActionButtons, 6);

        combatUserStatusPanel = new CombatStatusPanel();
        combatUserStatusPanel.setLocation(10,108);
        combatLayeredPane.add(combatUserStatusPanel, 3);

        combatWildStatusPanel = new CombatStatusPanel();
        combatWildStatusPanel.setLocation(600-10-combatUserStatusPanel.getWidth(), 2);
        combatLayeredPane.add(combatWildStatusPanel, 2);

    }

    public void showWildStatusPanel(){
        combatWildStatusPanel.setVisible(true);
        combatLayeredPane.moveToFront(combatWildStatusPanel);
    }
    public void showUserStatusPanel(){
        combatUserStatusPanel.setVisible(true);
        combatLayeredPane.moveToFront(combatUserStatusPanel);
    }
    public void hideWildStatusPanel(){
        combatWildStatusPanel.setVisible(false);
    }
    public void hideUserStatusPanel(){
        combatUserStatusPanel.setVisible(false);
    }

    public void updateWildStatusPanel(String name, int level, int maxHP, int hp){
       combatWildStatusPanel.setStatus(name,level,hp,maxHP);
        combatWildStatusPanel.revalidate();
        combatWildStatusPanel.repaint();
    }
    public void updateUserStatusPanel(String name, int level, int maxHP, int hp) {
        combatUserStatusPanel.setStatus(name, level, hp, maxHP);
        combatUserStatusPanel.revalidate();
        combatUserStatusPanel.repaint();
    }

    public Font loadFont(){
        Font f = null;
        try {
            InputStream fontStream = getClass().getResourceAsStream("/mypokemon/fonts/Orange Kid.otf");
            f = Font.createFont(Font.TRUETYPE_FONT, fontStream).deriveFont(22f);
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Error loading font");
        }

        if (f == null) {
            f = new Font("Arial", Font.PLAIN, 16);
        }

        return f;
    }

    public JPanel getDialogBox(){
        return dialogBox;
    }
    public JLayeredPane getLayeredPane(){
        return combatLayeredPane;
    }

    public void showPanel(){
        MyPokemon.grayHollow.setVisible(true);
        MyPokemon.mainLayeredPane.moveToFront(MyPokemon.grayHollow);
        this.setVisible(true);
        MyPokemon.mainLayeredPane.moveToFront(this);
        this.requestFocusInWindow();
    }
    public void hidePanel(){
        this.setVisible(false);
        MyPokemon.grayHollow.setVisible(false);

        cancelCurrentDialog();
        clearAnimQueue();
        resetPanel();
        MyPokemon.mainMap.requestFocusInWindow();
    }
    private void resetPanel() {
        monster1Panel.setLocation(65, 170);
        monster2Panel.setLocation(535 - 107, 0 - 107);
        monster1Panel.setSize(107, 107);
        monster2Panel.setSize(107, 107);
        monster1Panel.setVisible(false);
        monster2Panel.setVisible(false);

        pokeball.setVisible(false);

        dialogBox.setBounds(5, 305, 600 - 10, 100 - 10);
        dialogBox.setVisible(false);

        dialog.setBounds(10, 5, dialogBox.getWidth() - 20, dialogBox.getHeight() - 10);
        dialog.setText("");
        
        combatActionButtons.setLocation(0, combatBG.getHeight());
        combatActionButtons.setVisible(false);

        combatUserStatusPanel.setLocation(10, 108);
        combatUserStatusPanel.setVisible(false);
        combatWildStatusPanel.setLocation(600 - 10 - combatUserStatusPanel.getWidth(), 2);
        combatWildStatusPanel.setVisible(false);
        
        resetCombatActionButtons();
        hideCombatActionButtons();
    }

    public void loadWildMonsterImage(String path){
        System.out.println("loading wild  monster: " + path);
        monster2Panel.loadImage("" + path);
        combatLayeredPane.moveToFront(monster2Panel);        
    }
    public void loadPlayerMonsterImage(String path){
        System.out.println("loading player monster: " + path);
        monster1Panel.loadImage("" + path);
        combatLayeredPane.moveToFront(monster1Panel);
    }
    
    public void showDialogBox() {
        dialog.setText("");
        dialogBox.setVisible(true);
        combatLayeredPane.moveToFront(dialogBox);
    }

    public void hideDialogBox() {
        dialogBox.setVisible(false);
    }

    private final Queue<Runnable> animQueue = new LinkedList<>();

    public synchronized void enqueueAnim(Runnable... tasks) {
        for (Runnable task : tasks) {
            animQueue.add(task);
        }
    }
    public synchronized void executeAnim() {
        if (!animQueue.isEmpty()) {
            System.out.println("executing anim");
            Runnable task = animQueue.poll();
            if (task != null) {
                task.run();
            }
        }
    }
    public synchronized void clearAnimQueue() {
        animQueue.clear();
    }

    public void pauseForAnim(int dur){
        System.out.println("pause triggered: " + dur + "ms");
        Thread tempPause = new Thread(() -> {
            try {
                Thread.sleep(dur);
            } catch (InterruptedException ex) {
                Logger.getLogger(CombatAreaPanel.class.getName()).log(Level.SEVERE, null, ex);
            }
            executeAnim();
        });
        tempPause.start();
    }

    public void appearUserMonster(){
        Thread appearUser = new Thread(() -> {
            int totalFrame, duration;

            totalFrame = 20;
            duration = 200;
            int destX = monster1Panel.getX() + monster1Panel.getWidth() / 2;
            int destY = monster1Panel.getY() + monster1Panel.getHeight();
            destX -= pokeball.getWidth() / 2;
            destY -= pokeball.getHeight();
            movePokeball(totalFrame, duration, -1, combatBG.getHeight() /2, destX, destY);
            
            try {
                Thread.sleep(100);
                pokeball.setFrame(1);
                Thread.sleep(100);
                pokeball.setFrame(2);
                Thread.sleep(200);
            } catch (InterruptedException ex) {
                Logger.getLogger(CombatAreaPanel.class.getName()).log(Level.SEVERE, null, ex);
            }
            
            totalFrame = 20;
            duration = 200;
            expandMonster(monster1Panel, totalFrame, duration);
            pokeball.setVisible(false);
            pokeball.setFrame(0);
            showUserStatusPanel();
            try {
                Thread.sleep(200);
            } catch (InterruptedException ex) {
                Logger.getLogger(CombatAreaPanel.class.getName()).log(Level.SEVERE, null, ex);
            }
            executeAnim();
        });
        appearUser.start();
    }

    public void movePokeball(int totalFrame, int duration, int sourceX, int sourceY, int destX, int destY){
        int distanceX = destX - sourceX;
        int distanceY = destY - sourceY;
        double aveHopX = (double) distanceX / totalFrame;
        double aveHopY = (double) distanceY / totalFrame;
        double currX = sourceX;
        double currY = sourceY;
        
        pokeball.setLocation(sourceX, sourceY);
        pokeball.setVisible(true);
        combatLayeredPane.moveToFront(pokeball);
        
        for (int currFrame = 0; currFrame < totalFrame; currFrame++) {
            pokeball.setLocation(
                    (int) (currX += (aveHopX * 2 * ((double) currFrame / totalFrame))),
                    (int) (currY += (aveHopY * 2 * ((double) currFrame / totalFrame)))
            );
            try {
                Thread.sleep(duration / totalFrame);
            } catch (InterruptedException ex) {
                Logger.getLogger(CombatAreaPanel.class.getName()).log(Level.SEVERE, null, ex);
            }
            pokeball.setLocation(destX, destY);
        }
    }

    public void expandMonster(MonsterImageLoader monsterPanel, int totalFrame, int duration) {
        double origX = (double) monsterPanel.getX();
        double origY = (double) monsterPanel.getY();
        double origWidth = (double) monsterPanel.getWidth();
        double origHeight = (double) monsterPanel.getHeight();

        double currX = origX + origWidth / 2;
        double currY = origY + origHeight;
        double perHopX = ((origWidth / 2) / totalFrame);
        double perHopY = (origHeight / totalFrame);

        double currWidth = 0;
        double currHeight = 0;
        double perHopWidth = origWidth / totalFrame;
        double perHopHeight = origHeight / totalFrame;

        monsterPanel.setSize(0,0);
        monsterPanel.setVisible(true);
        combatLayeredPane.moveToFront(monsterPanel);
        
        for (int currFrame = 0; currFrame < totalFrame; currFrame++) {
            currX -= perHopX;
            if (currX < origX) {
                currX = origX;
            }
            currY -= perHopY;
            if (currY < origY) {
                currY = origY;
            }
            monsterPanel.setLocation((int) currX, (int) currY);

            currWidth += perHopWidth;
            if (currWidth > origWidth) {
                currWidth = origWidth;
            }
            currHeight += perHopHeight;
            if (currHeight > origHeight) {
                currHeight = origHeight;
            }
            monsterPanel.setSize((int) currWidth, (int) currHeight);
            try {
                Thread.sleep(duration / totalFrame);
            } catch (InterruptedException ex) {
                Logger.getLogger(CombatAreaPanel.class.getName()).log(Level.SEVERE, null, ex);
            }
            monsterPanel.setLocation((int) origX, (int) origY);
            monsterPanel.setSize((int) origWidth, (int) origHeight);
        }
    }

    public void appearWildMonster(){
        Thread appearWild = new Thread(() -> {
            monster2Panel.setVisible(true);
            combatLayeredPane.moveToFront(monster2Panel);
            int totalFrame, duration;
            totalFrame = 20;
            duration = 100;
            moveMonsterPanelAnim(monster2Panel, totalFrame, duration, monster2Panel.getX(), 165 - 107);
            totalFrame = 3;
            duration = 100;
            shakeAnim(monster2Panel, totalFrame, duration, 10);
            showWildStatusPanel();
            try {
                Thread.sleep(200);
            } catch (InterruptedException ex) {
                Logger.getLogger(CombatAreaPanel.class.getName()).log(Level.SEVERE, null, ex);
            }
            executeAnim();
        });
        appearWild.start();
    }

    public void resetWildMonsterPanelLocation(){
        monster2Panel.setLocation(535 - 107, 0 - monster2Panel.getHeight());
    }

    public void userToWildAttack(){
        Thread attackAnim = new Thread(() -> {
            int totalFrame, duration;
            int m1OrigX = monster1Panel.getX();
            int m1OrigY = monster1Panel.getY();
            int m2OrigX = monster2Panel.getX();
            int m2OrigY = monster2Panel.getY();
            
            totalFrame = 10;
            duration = 100;
            int destX = m2OrigX - 50;
            int destY = m2OrigY + 30;
            moveMonsterPanelAnim(monster1Panel, totalFrame, duration, destX, destY);
            
            totalFrame = 6;
            duration = 200;
            int xOffSet = 30;
            shakeAnim(monster2Panel, totalFrame, duration, xOffSet);
            
            try {
                Thread.sleep(200);
            } catch (InterruptedException ex) {
                Logger.getLogger(CombatAreaPanel.class.getName()).log(Level.SEVERE, null, ex);
            }
            monster1Panel.setLocation(m1OrigX, m1OrigY);
            monster2Panel.setLocation(m2OrigX, m2OrigY);
            executeAnim();
        });
        attackAnim.start();
    }

    public void wildToUserAttack() {
        Thread attackAnim = new Thread(() -> {
            int totalFrame, duration;
            int m1OrigX = monster1Panel.getX();
            int m1OrigY = monster1Panel.getY();
            int m2OrigX = monster2Panel.getX();
            int m2OrigY = monster2Panel.getY();

            totalFrame = 10;
            duration = 100;
            int destX = m1OrigX + 50;
            int destY = m1OrigY - 30;
            moveMonsterPanelAnim(monster2Panel, totalFrame, duration, destX, destY);

            totalFrame = 6;
            duration = 200;
            int xOffSet = 30;
            shakeAnim(monster1Panel, totalFrame, duration, xOffSet);

            try {
                Thread.sleep(200);
            } catch (InterruptedException ex) {
                Logger.getLogger(CombatAreaPanel.class.getName()).log(Level.SEVERE, null, ex);
            }
            monster1Panel.setLocation(m1OrigX, m1OrigY);
            monster2Panel.setLocation(m2OrigX, m2OrigY);
            executeAnim();
        });
        attackAnim.start();
    }

    public void moveMonsterPanelAnim(MonsterImageLoader monsterPanel, int totalFrame, int duration, int destX, int destY){
        combatLayeredPane.moveToFront(monsterPanel);
        int origX = monsterPanel.getX();
        int origY = monsterPanel.getY();
        int distanceX = destX - origX;
        int distanceY = destY - origY;
        double aveHopX = (double)distanceX / totalFrame;
        double aveHopY = (double) distanceY / totalFrame;
        double currX = origX;
        double currY = origY;
        for (int currFrame = 0; currFrame < totalFrame; currFrame++) {
//        System.out.println("moving monster panel X: " + origX + "Y: " + origY);
            monsterPanel.setLocation(
                    (int) (currX += (aveHopX * 2 * ((double) currFrame / totalFrame))),
                    (int) (currY += (aveHopY * 2 * ((double) currFrame / totalFrame)))
            );
            try {
                Thread.sleep(duration / totalFrame);
            } catch (InterruptedException ex) {
                Logger.getLogger(CombatAreaPanel.class.getName()).log(Level.SEVERE, null, ex);
            }
            monsterPanel.setLocation(destX, destY);
        }
    }

    public void shakeAnim(MonsterImageLoader monsterPanel, int totalFrame, int duration, int xShakeOffset){
        int origX = monsterPanel.getX();
        int origY = monsterPanel.getY();
        for (int currFrame = 0; currFrame < totalFrame; currFrame++) {
            monsterPanel.setLocation(origX + (xShakeOffset - (currFrame * (xShakeOffset / totalFrame))) * (int) Math.pow(-1, currFrame), origY);
            try {
                Thread.sleep(duration / totalFrame);
            } catch (InterruptedException ex) {
                Logger.getLogger(CombatAreaPanel.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        monsterPanel.setLocation(origX, origY);
    }

    public void dmgDealtToWildAnim(int startHP, int dmg, int resultHP, int maxHP) {
        
        Thread dmgDealt = new Thread(() -> {
            int totalFrame, duration;
            totalFrame = 100;
            duration = 1500;

            double currentHP = (double) startHP;
            double hopHP = (double) dmg / totalFrame;
            double scalar;
            
            int currFrame;
            for (currFrame = 0; currFrame < totalFrame; currFrame++) {
                scalar = 1 - ((double) currFrame / totalFrame);
                currentHP -= hopHP * scalar * 2;

                if (currentHP < resultHP) {
                    currentHP = resultHP;
                }

                combatWildStatusPanel.setHP((int) currentHP, maxHP);

                sleep(duration / totalFrame);
            }
            combatWildStatusPanel.setHP(resultHP, maxHP);
            executeAnim();
        });
        dmgDealt.start();
    }

    public void dmgDealtToUserAnim(int startHP, int dmg, int resultHP, int maxHP) {
        Thread dmgDealt = new Thread(() -> {
            int totalFrame, duration;
            totalFrame = 100;
            duration = 1500;

            double currentHP = (double) startHP;
            double hopHP = (double) dmg / totalFrame;
            double scalar;
            
            int currFrame;
            for (currFrame = 0; currFrame < totalFrame; currFrame++) {
                scalar = 1 - ((double) currFrame / totalFrame);
                currentHP -= hopHP * scalar * 2;
                
                if (currentHP < resultHP) {
                    currentHP = resultHP;
                }
                
                combatUserStatusPanel.setHP((int) currentHP, maxHP);
                
                sleep(duration/totalFrame);
            }
            combatUserStatusPanel.setHP(resultHP, maxHP);
            executeAnim();
        });
        dmgDealt.start();
    }

    private Thread currentDialogThread = null;
    private volatile boolean cancelDialog = false;

    public void showDialog(String txt) {
        currentDialogThread = new Thread(() -> {
            showDialogBox();

            String str = "";
            cancelDialog = false;

            for (int i = 0; i < txt.length(); i++) {
                if (cancelDialog) {
                    dialog.setText(txt);
                    break;
                }

                str += txt.charAt(i);
                dialog.setText(str);

                dialogBox.revalidate();
                dialogBox.repaint();

                try {
                    Thread.sleep(30);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            
            try {
                Thread.sleep(500);
                if(!cancelDialog) Thread.sleep(500);
            } catch (InterruptedException ex) {
                Logger.getLogger(CombatAreaPanel.class.getName()).log(Level.SEVERE, null, ex);
            }
//            if (method != null) method.run();
            executeAnim();
            //instead of hiding here, lets just hide it manually
        });

        currentDialogThread.start();
    }

    public void cancelCurrentDialog() {
        if (currentDialogThread != null && currentDialogThread.isAlive()) {
            cancelDialog = true;  // Set the cancel flag to true
        }
    }

    public void showCombatActionButtons(){
        combatActionButtons.setVisible(true);
        combatLayeredPane.moveToFront(combatActionButtons);
    }

    public void resetCombatActionButtons(){
        combatActionButtons.setEnabled(true);
        combatActionButtons.resetActionBtn();
    }

    public void hideCombatActionButtons(){
        combatActionButtons.setVisible(false);
    }

    public void catchEnemyFailAnim(){
        Thread catchFail = new Thread(() -> {
            int totalFrame, duration;
            int origX = monster2Panel.getX();
            int origY = monster2Panel.getY();
            int origW = monster2Panel.getWidth();
            int origH = monster2Panel.getHeight();
            
            totalFrame = 20;
            duration = 200;
            int destX = monster2Panel.getX() + monster2Panel.getWidth() / 2;
            int destY = monster2Panel.getY();
            destX -= pokeball.getWidth() / 2;
            destY -= pokeball.getHeight();
            movePokeball(totalFrame, duration, -1, combatBG.getHeight() /2, destX, destY);

            sleep(100);
            pokeball.setFrame(1);
            sleep(100);
            pokeball.setFrame(2);
            sleep(200);

            totalFrame = 20;
            duration = 200;
            destX = pokeball.getX() + pokeball.getWidth() / 2;
            destY = pokeball.getY() + pokeball.getHeight() / 2;
            shrinkMonster(monster2Panel, totalFrame, duration, destX, destY);

            sleep(100);
            pokeball.setFrame(1);
            sleep(100);
            pokeball.setFrame(0);
            sleep(200);
            
            totalFrame = 20;
            duration = 200;
            int startX = pokeball.getX();
            int startY = pokeball.getY();
            destX = origX + origW / 2;
            destY = origY + origH - pokeball.getHeight();
            movePokeball(totalFrame, duration, startX, startY, destX, destY);
            
            sleep(1000);
            
            totalFrame = 20;
            duration = 200;
            expandMonster(monster2Panel, totalFrame, duration);
            pokeball.setVisible(false);
            pokeball.setFrame(0);

            sleep(200);
            monster2Panel.setLocation(origX, origY);
            monster2Panel.setSize(origW, origH);
            executeAnim();
        });
        catchFail.start();
    }
    
    public void catchEnemySuccessAnim() {
        Thread catchFail = new Thread(() -> {
            int totalFrame, duration;
            int origX = monster2Panel.getX();
            int origY = monster2Panel.getY();
            int origW = monster2Panel.getWidth();
            int origH = monster2Panel.getHeight();

            totalFrame = 20;
            duration = 200;
            int destX = monster2Panel.getX() + monster2Panel.getWidth() / 2;
            int destY = monster2Panel.getY();
            destX -= pokeball.getWidth() / 2;
            destY -= pokeball.getHeight();
            movePokeball(totalFrame, duration, -1, combatBG.getHeight() /2, destX, destY);

            sleep(100);
            pokeball.setFrame(1);
            sleep(100);
            pokeball.setFrame(2);
            sleep(200);

            totalFrame = 20;
            duration = 200;
            destX = pokeball.getX() + pokeball.getWidth() / 2;
            destY = pokeball.getY() + pokeball.getHeight() / 2;
            shrinkMonster(monster2Panel, totalFrame, duration, destX, destY);

            sleep(100);
            pokeball.setFrame(1);
            sleep(100);
            pokeball.setFrame(0);
            sleep(200);

            totalFrame = 20;
            duration = 200;
            int startX = pokeball.getX();
            int startY = pokeball.getY();
            destX = origX + origW / 2;
            destY = origY + origH - pokeball.getHeight();
            movePokeball(totalFrame, duration, startX, startY, destX, destY);
            
            sleep(2000);
            executeAnim();
        });
        catchFail.start();
    }
    
    public void shrinkMonster(MonsterImageLoader monsterPanel, int totalFrame, int duration, int anchorX, int anchorY) {
        int origX = monsterPanel.getX();
        int origY = monsterPanel.getY();
        int origWidth = monsterPanel.getWidth();
        int origHeight = monsterPanel.getHeight();
        
        double aveShrinkWidth = (double)origWidth / (double)totalFrame;
        double aveShrinkHeight = (double)origHeight / (double)totalFrame;
        double currWidth = (double)origWidth;
        double currHeight = (double)origHeight;
        
        double distanceX = anchorX - origX;
        double distanceY = anchorY - origY;
        double aveHopX = (double)distanceX / (double)totalFrame;
        double aveHopY = (double)distanceY / (double)totalFrame;
        double currX = (double)origX;
        double currY = (double)origY;
        
        for(int currFrame = 0; currFrame < totalFrame; currFrame++){
            currWidth -= aveShrinkWidth;
            currHeight -= aveShrinkHeight;
            monsterPanel.setSize((int)currWidth, (int)currHeight);
            currX += aveHopX;
            currY += aveHopY;
            monsterPanel.setLocation((int)currX, (int)currY);
            
            sleep(duration / totalFrame);
        }
        

        monsterPanel.setBounds(anchorX, anchorY, 0, 0);
    }
    
    private void sleep(int ms){
        try {
            Thread.sleep(ms);
        } catch (InterruptedException ex) {
            Logger.getLogger(CombatAreaPanel.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
