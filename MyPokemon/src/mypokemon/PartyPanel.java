package mypokemon;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.InputStream;
import javax.swing.border.BevelBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.EtchedBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.MatteBorder;
import javax.swing.plaf.basic.BasicTabbedPaneUI;

public class PartyPanel extends JTabbedPane {
    
    private static final int partyCount = 3;
    private static JPanel[] monster = new JPanel[partyCount];
    private static MonsterImageLoader[] monsterImage = new MonsterImageLoader[partyCount];
    private static JLabel[] monsterSpeciesNameLabel = new JLabel[partyCount];
    private static JLabel[] monsterNickNameLabel = new JLabel[partyCount];
    private static JLabel[] statusLabel = new JLabel[partyCount];
    private static JLabel[] hpLabel = new JLabel[partyCount];
    private static JLabel[] levelLabel = new JLabel[partyCount];
    private static JLabel[] expLabel = new JLabel[partyCount];
    
    private static JLabel[] totalIVLabel = new JLabel[partyCount];
    private static JLabel[] hpIVLabel = new JLabel[partyCount];
    private static JLabel[] atkIVLabel = new JLabel[partyCount];
    private static JLabel[] defIVLabel = new JLabel[partyCount];
    private static JLabel[] spdIVLabel = new JLabel[partyCount];
    
    private static JLabel[] totalEVLabel = new JLabel[partyCount];
    private static JLabel[] hpEVLabel = new JLabel[partyCount];
    private static JLabel[] atkEVLabel = new JLabel[partyCount];
    private static JLabel[] defEVLabel = new JLabel[partyCount];
    private static JLabel[] spdEVLabel = new JLabel[partyCount];
    
    private static JLabel[] totalBaseStatsLabel = new JLabel[partyCount];
    private static JLabel[] hpBaseStatsLabel = new JLabel[partyCount];
    private static JLabel[] atkBaseStatsLabel = new JLabel[partyCount];
    private static JLabel[] defBaseStatsLabel = new JLabel[partyCount];
    private static JLabel[] spdBaseStatsLabel = new JLabel[partyCount];
    
    private static JPanel emptySlot = new JPanel();
    
    public PartyPanel() {
        setSize(300, 225);
        setFont(loadFont(16f));
        
        initAllLabels();
        
        int i;
        for(i = 0; i < partyCount; i++){
            monster[i] = setUpTab(i);
            
            
            JPanel leftDiv = new JPanel();
            leftDiv.setLayout(null);
            leftDiv.setSize((int)((double)monster[i].getWidth() * 0.4), monster[i].getHeight());
            leftDiv.setLocation(0,0);
            leftDiv.setBackground(Color.BLACK);
            monster[i].add(leftDiv);
            
            monsterImage[i] = new MonsterImageLoader();
//            monsterImage[i].loadImage("/mypokemon/images/monster-sprite/16.png");
            monsterImage[i].setBorder(new MatteBorder(2, 2, 2, 2, Color.WHITE));
            monsterImage[i].setBackground(Color.WHITE);
            monsterImage[i].setSize(leftDiv.getWidth() - 10, leftDiv.getWidth() - 10);
//            monsterImage[i].setLocation((leftDiv.getWidth() - monsterImage[i].getWidth()) / 2, (leftDiv.getHeight()- monsterImage[i].getHeight()) / 2);
            monsterImage[i].setLocation((leftDiv.getWidth() - monsterImage[i].getWidth()) / 2, 20 + 5);
            monsterImage[i].setVisible(true);
            leftDiv.add(monsterImage[i]);

//            monsterSpeciesNameLabel[i].setText("Feathered Birdsssssssssssssss");
            monsterSpeciesNameLabel[i].setVisible(true);
            monsterSpeciesNameLabel[i].setSize(monsterImage[i].getWidth(), 20);
            monsterSpeciesNameLabel[i].setLocation(monsterImage[i].getX(), 5);
            monsterSpeciesNameLabel[i].setForeground(Color.WHITE);
            leftDiv.add(monsterSpeciesNameLabel[i]);
            
            
            JPanel rightDiv = new JPanel();
            CardLayout cardLayout = new CardLayout();
            rightDiv.setLayout(cardLayout);
            rightDiv.setSize(monster[i].getWidth() - leftDiv.getWidth(), monster[i].getHeight() - 40);
            rightDiv.setLocation(leftDiv.getWidth(), 0);
            monster[i].add(rightDiv);
            
            
            JPanel bioInfoWrapper = new JPanel();
            bioInfoWrapper.setLayout(new BorderLayout());
            bioInfoWrapper.setBorder(new EmptyBorder(0,10,10,10));
            rightDiv.add(bioInfoWrapper, "bioInfoPage");
            
            JPanel bioInfoPanel = new JPanel();
            bioInfoPanel.setLayout(new GridLayout(5,2,0,0));
            setUpBioInfoPanel(bioInfoPanel, i);
            bioInfoWrapper.add(bioInfoPanel, BorderLayout.CENTER);
            
            
            JPanel IVPanelWrapper = new JPanel();
            IVPanelWrapper.setLayout(new BorderLayout());
            IVPanelWrapper.setBorder(new EmptyBorder(0, 10, 10, 10));
            rightDiv.add(IVPanelWrapper, "IVPanelPage");
            
            JPanel IVPanel = new JPanel();
            IVPanel.setLayout(new GridLayout(5, 2, 0, 0));
            setUpIVPanel(IVPanel, i);
            IVPanelWrapper.add(IVPanel, BorderLayout.CENTER);
            
            
            JPanel EVPanelWrapper = new JPanel();
            EVPanelWrapper.setLayout(new BorderLayout());
            EVPanelWrapper.setBorder(new EmptyBorder(0, 10, 10, 10));
            rightDiv.add(EVPanelWrapper, "EVPanelPage");
            
            JPanel EVPanel = new JPanel();
            EVPanel.setLayout(new GridLayout(5, 2, 0, 0));
            setUpEVPanel(EVPanel, i);
            EVPanelWrapper.add(EVPanel, BorderLayout.CENTER);
            
            
            JPanel baseStatsPanelWrapper = new JPanel();
            baseStatsPanelWrapper.setLayout(new BorderLayout());
            baseStatsPanelWrapper.setBorder(new EmptyBorder(0, 10, 10, 10));
            rightDiv.add(baseStatsPanelWrapper, "baseStatsPage");
            
            JPanel baseStatsPanel = new JPanel();
            baseStatsPanel.setLayout(new GridLayout(5, 2, 0, 0));
            setUpBaseStatsPanel(baseStatsPanel, i);
            baseStatsPanelWrapper.add(baseStatsPanel, BorderLayout.CENTER);
            
            
            JPanel btnPanel = new JPanel();
            btnPanel.setLayout(null);
            btnPanel.setSize(rightDiv.getWidth(), 40);
            btnPanel.setLocation(leftDiv.getWidth(), rightDiv.getHeight());
//            btnPanel.setBackground(Color.red);
            monster[i].add(btnPanel);
            
            JPanel prevBtn = new JPanel();
            prevBtn.setSize(50, 31);
            prevBtn.setLocation(5,0);
            prevBtn.setBackground(Color.LIGHT_GRAY);
            prevBtn.setBorder(BorderFactory.createLineBorder(Color.BLACK));
            prevBtn.setLayout(null);
            btnPanel.add(prevBtn);
            
            JLabel prevLabel = new JLabel("<", SwingConstants.CENTER);
            prevLabel.setFont(loadFont(28f));
            prevLabel.setSize(25,25);
            prevLabel.setLocation((50 - 25) / 2, (31-25) / 2 - 3);
            prevLabel.setForeground(Color.BLACK);
            prevBtn.add(prevLabel, BorderLayout.CENTER);
            
            prevBtn.addMouseListener(new MouseAdapter() {
                @Override
                public void mousePressed(MouseEvent e) {
                    prevBtn.setBackground(Color.GRAY);
                    prevBtn.setBorder(new BevelBorder(BevelBorder.LOWERED, Color.WHITE, Color.LIGHT_GRAY));
                    prevLabel.setForeground(Color.WHITE);
                }
                
                @Override
                public void mouseClicked(MouseEvent e){
                    System.out.println("Panel clicked!");
                    prevBtn.setBackground(Color.LIGHT_GRAY);
                    prevBtn.setBorder(BorderFactory.createLineBorder(Color.BLACK));
                    prevLabel.setForeground(Color.BLACK);
                    cardLayout.previous(rightDiv);
                }

                @Override
                public void mouseEntered(MouseEvent e) {
//                    prevBtn.setBackground(Color.lightGray);
                    prevBtn.setBorder(new BevelBorder(BevelBorder.RAISED, Color.GRAY, Color.DARK_GRAY));
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    prevBtn.setBackground(Color.LIGHT_GRAY);
                    prevBtn.setBorder(BorderFactory.createLineBorder(Color.BLACK));
                    prevLabel.setForeground(Color.BLACK);
                }
            });
            
            JPanel nextBtn = new JPanel();
            nextBtn.setSize(50, 31);
            nextBtn.setLocation(btnPanel.getWidth() - 50 - 5 - 5, 0);
            nextBtn.setBackground(Color.LIGHT_GRAY);
            nextBtn.setBorder(BorderFactory.createLineBorder(Color.BLACK));
            nextBtn.setLayout(null);
            btnPanel.add(nextBtn);

            JLabel nextLabel = new JLabel(">", SwingConstants.CENTER);
            nextLabel.setFont(loadFont(28f));
            nextLabel.setSize(25, 25);
            nextLabel.setLocation((50 - 25) / 2, (31 - 25) / 2 - 3);
            nextLabel.setForeground(Color.BLACK);
            nextBtn.add(nextLabel, BorderLayout.CENTER);

            nextBtn.addMouseListener(new MouseAdapter() {
                @Override
                public void mousePressed(MouseEvent e) {
                    nextBtn.setBackground(Color.GRAY);
                    nextBtn.setBorder(new BevelBorder(BevelBorder.LOWERED, Color.WHITE, Color.LIGHT_GRAY));
                    nextLabel.setForeground(Color.WHITE);
                }

                @Override
                public void mouseClicked(MouseEvent e) {
                    System.out.println("Panel clicked!");
                    nextBtn.setBackground(Color.LIGHT_GRAY);
                    nextBtn.setBorder(BorderFactory.createLineBorder(Color.BLACK));
                    nextLabel.setForeground(Color.BLACK);
                    cardLayout.next(rightDiv);
                }

                @Override
                public void mouseEntered(MouseEvent e) {
//                    prevBtn.setBackground(Color.lightGray);
                    nextBtn.setBorder(new BevelBorder(BevelBorder.RAISED, Color.GRAY, Color.DARK_GRAY));
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    nextBtn.setBackground(Color.LIGHT_GRAY);
                    nextBtn.setBorder(BorderFactory.createLineBorder(Color.BLACK));
                    nextLabel.setForeground(Color.BLACK);
                }
            });
        }
    }
    private void initAllLabels(){
        int i;
        for(i = 0; i < partyCount; i++){
            monsterSpeciesNameLabel[i] = new JLabel();
            monsterNickNameLabel[i] = new JLabel();
            levelLabel[i] = new JLabel();
            expLabel[i] = new JLabel();
            hpLabel[i] = new JLabel();
            statusLabel[i] = new JLabel();
            
            totalIVLabel[i] = new JLabel();
            hpIVLabel[i] = new JLabel();
            atkIVLabel[i] = new JLabel();
            defIVLabel[i] = new JLabel();
            spdIVLabel[i] = new JLabel();
            
            totalEVLabel[i] = new JLabel();
            hpEVLabel[i] = new JLabel();
            atkEVLabel[i] = new JLabel();
            defEVLabel[i] = new JLabel();
            spdEVLabel[i] = new JLabel();
            
            totalBaseStatsLabel[i] = new JLabel();
            hpBaseStatsLabel[i] = new JLabel();
            atkBaseStatsLabel[i] = new JLabel();
            defBaseStatsLabel[i] = new JLabel();
            spdBaseStatsLabel[i] = new JLabel();
            
            monsterSpeciesNameLabel[i].setFont(loadFont(16f));
            monsterNickNameLabel[i].setFont(loadFont(16f));
            levelLabel[i].setFont(loadFont(16f));
            expLabel[i].setFont(loadFont(16f));
            hpLabel[i].setFont(loadFont(16f));
            statusLabel[i].setFont(loadFont(16f));
            
            totalIVLabel[i].setFont(loadFont(16f));
            hpIVLabel[i].setFont(loadFont(16f));
            atkIVLabel[i].setFont(loadFont(16f));
            defIVLabel[i].setFont(loadFont(16f));
            spdIVLabel[i].setFont(loadFont(16f));
            
            totalEVLabel[i].setFont(loadFont(16f));
            hpEVLabel[i].setFont(loadFont(16f));
            atkEVLabel[i].setFont(loadFont(16f));
            defEVLabel[i].setFont(loadFont(16f));
            spdEVLabel[i].setFont(loadFont(16f));
            
            totalBaseStatsLabel[i].setFont(loadFont(16f));
            hpBaseStatsLabel[i].setFont(loadFont(16f));
            atkBaseStatsLabel[i].setFont(loadFont(16f));
            defBaseStatsLabel[i].setFont(loadFont(16f));
            spdBaseStatsLabel[i].setFont(loadFont(16f));
            
            monsterSpeciesNameLabel[i].setHorizontalAlignment(SwingConstants.LEFT);
            monsterNickNameLabel[i].setHorizontalAlignment(SwingConstants.RIGHT);
            levelLabel[i].setHorizontalAlignment(SwingConstants.RIGHT);
            expLabel[i].setHorizontalAlignment(SwingConstants.RIGHT);
            hpLabel[i].setHorizontalAlignment(SwingConstants.RIGHT);
            statusLabel[i].setHorizontalAlignment(SwingConstants.RIGHT);

            totalIVLabel[i].setHorizontalAlignment(SwingConstants.RIGHT);
            hpIVLabel[i].setHorizontalAlignment(SwingConstants.RIGHT);
            atkIVLabel[i].setHorizontalAlignment(SwingConstants.RIGHT);
            defIVLabel[i].setHorizontalAlignment(SwingConstants.RIGHT);
            spdIVLabel[i].setHorizontalAlignment(SwingConstants.RIGHT);

            totalEVLabel[i].setHorizontalAlignment(SwingConstants.RIGHT);
            hpEVLabel[i].setHorizontalAlignment(SwingConstants.RIGHT);
            atkEVLabel[i].setHorizontalAlignment(SwingConstants.RIGHT);
            defEVLabel[i].setHorizontalAlignment(SwingConstants.RIGHT);
            spdEVLabel[i].setHorizontalAlignment(SwingConstants.RIGHT);
            
            totalBaseStatsLabel[i].setHorizontalAlignment(SwingConstants.RIGHT);
            hpBaseStatsLabel[i].setHorizontalAlignment(SwingConstants.RIGHT);
            atkBaseStatsLabel[i].setHorizontalAlignment(SwingConstants.RIGHT);
            defBaseStatsLabel[i].setHorizontalAlignment(SwingConstants.RIGHT);
            spdBaseStatsLabel[i].setHorizontalAlignment(SwingConstants.RIGHT);
            
            monsterSpeciesNameLabel[i].setToolTipText(monsterSpeciesNameLabel[i].getText());
            monsterNickNameLabel[i].setToolTipText(monsterNickNameLabel[i].getText());
            
            monsterNickNameLabel[i].setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
            
        }
    }
    private JPanel setUpTab(int i) {
        JPanel panel = new JPanel();
        addTab("Slot " + (i + 1), panel);
        panel.setLayout(null);
        panel.setBounds(0, 0, this.getWidth(), this.getHeight() - this.getBoundsAt(0).height);
        panel.setBackground(Color.GRAY);
        return panel;
    }
    private void setUpBioInfoPanel(JPanel bioInfoPanel, int i){
            JLabel namePrefix = new JLabel("Name: ");
            namePrefix.setFont(loadFont(16f));
            namePrefix.setHorizontalAlignment(SwingConstants.LEFT);
            bioInfoPanel.add(namePrefix);
            bioInfoPanel.add(monsterNickNameLabel[i]);
            
            JLabel statusPrefix = new JLabel("Status: ");
            statusPrefix.setFont(loadFont(16f));
            statusPrefix.setHorizontalAlignment(SwingConstants.LEFT);
            bioInfoPanel.add(statusPrefix);
            bioInfoPanel.add(statusLabel[i]);
            
            JLabel hpPrefix = new JLabel("HP: ");
            hpPrefix.setFont(loadFont(16f));
            hpPrefix.setHorizontalAlignment(SwingConstants.LEFT);
            bioInfoPanel.add(hpPrefix);
            bioInfoPanel.add(hpLabel[i]);
            
            JLabel levelPrefix = new JLabel("Lv: ");
            levelPrefix.setFont(loadFont(16f));
            levelPrefix.setHorizontalAlignment(SwingConstants.LEFT);
            bioInfoPanel.add(levelPrefix);
            bioInfoPanel.add(levelLabel[i]);
            
            JLabel expPrefix = new JLabel("Exp: ");
            expPrefix.setFont(loadFont(16f));
            expPrefix.setHorizontalAlignment(SwingConstants.LEFT);
            bioInfoPanel.add(expPrefix);
            bioInfoPanel.add(expLabel[i]);
    }
    private void setUpIVPanel(JPanel IVPanel, int i) {
        JLabel totalIVPrefix = new JLabel("Total IV: ");
        totalIVPrefix.setFont(loadFont(16f));
        totalIVPrefix.setHorizontalAlignment(SwingConstants.LEFT);
        IVPanel.add(totalIVPrefix);
        IVPanel.add(totalIVLabel[i]);

        JLabel hpIVPrefix = new JLabel("HP IV: ");
        hpIVPrefix.setFont(loadFont(16f));
        hpIVPrefix.setHorizontalAlignment(SwingConstants.LEFT);
        IVPanel.add(hpIVPrefix);
        IVPanel.add(hpIVLabel[i]);

        JLabel atkIVPrefix = new JLabel("Atk IV: ");
        atkIVPrefix.setFont(loadFont(16f));
        atkIVPrefix.setHorizontalAlignment(SwingConstants.LEFT);
        IVPanel.add(atkIVPrefix);
        IVPanel.add(atkIVLabel[i]);

        JLabel defIVPrefix = new JLabel("Def IV: ");
        defIVPrefix.setFont(loadFont(16f));
        defIVPrefix.setHorizontalAlignment(SwingConstants.LEFT);
        IVPanel.add(defIVPrefix);
        IVPanel.add(defIVLabel[i]);

        JLabel spdIVPrefix = new JLabel("Spd IV: ");
        spdIVPrefix.setFont(loadFont(16f));
        spdIVPrefix.setHorizontalAlignment(SwingConstants.LEFT);
        IVPanel.add(spdIVPrefix);
        IVPanel.add(spdIVLabel[i]);
    }
    private void setUpEVPanel(JPanel EVPanel, int i) {
        JLabel totalEVPrefix = new JLabel("Total EV: ");
        totalEVPrefix.setFont(loadFont(16f));
        totalEVPrefix.setHorizontalAlignment(SwingConstants.LEFT);
        EVPanel.add(totalEVPrefix);
        EVPanel.add(totalEVLabel[i]);

        JLabel hpEVPrefix = new JLabel("HP EV: ");
        hpEVPrefix.setFont(loadFont(16f));
        hpEVPrefix.setHorizontalAlignment(SwingConstants.LEFT);
        EVPanel.add(hpEVPrefix);
        EVPanel.add(hpEVLabel[i]);

        JLabel atkEVPrefix = new JLabel("Atk EV: ");
        atkEVPrefix.setFont(loadFont(16f));
        atkEVPrefix.setHorizontalAlignment(SwingConstants.LEFT);
        EVPanel.add(atkEVPrefix);
        EVPanel.add(atkEVLabel[i]);

        JLabel defEVPrefix = new JLabel("Def EV: ");
        defEVPrefix.setFont(loadFont(16f));
        defEVPrefix.setHorizontalAlignment(SwingConstants.LEFT);
        EVPanel.add(defEVPrefix);
        EVPanel.add(defEVLabel[i]);

        JLabel spdEVPrefix = new JLabel("Spd EV: ");
        spdEVPrefix.setFont(loadFont(16f));
        spdEVPrefix.setHorizontalAlignment(SwingConstants.LEFT);
        EVPanel.add(spdEVPrefix);
        EVPanel.add(spdEVLabel[i]);
    }
    private void setUpBaseStatsPanel(JPanel baseStatsPanel, int i) {
        JLabel totalBaseStatsPrefix = new JLabel("Total Stats: ");
        totalBaseStatsPrefix.setFont(loadFont(16f));
        totalBaseStatsPrefix.setHorizontalAlignment(SwingConstants.LEFT);
        baseStatsPanel.add(totalBaseStatsPrefix);
        baseStatsPanel.add(totalBaseStatsLabel[i]);

        JLabel hpBaseStatsPrefix = new JLabel("HP Base: ");
        hpBaseStatsPrefix.setFont(loadFont(16f));
        hpBaseStatsPrefix.setHorizontalAlignment(SwingConstants.LEFT);
        baseStatsPanel.add(hpBaseStatsPrefix);
        baseStatsPanel.add(hpBaseStatsLabel[i]);

        JLabel atkBaseStatsPrefix = new JLabel("Atk Base: ");
        atkBaseStatsPrefix.setFont(loadFont(16f));
        atkBaseStatsPrefix.setHorizontalAlignment(SwingConstants.LEFT);
        baseStatsPanel.add(atkBaseStatsPrefix);
        baseStatsPanel.add(atkBaseStatsLabel[i]);

        JLabel defBaseStatsPrefix = new JLabel("Def Base: ");
        defBaseStatsPrefix.setFont(loadFont(16f));
        defBaseStatsPrefix.setHorizontalAlignment(SwingConstants.LEFT);
        baseStatsPanel.add(defBaseStatsPrefix);
        baseStatsPanel.add(defBaseStatsLabel[i]);

        JLabel spdBaseStatsPrefix = new JLabel("Spd Base: ");
        spdBaseStatsPrefix.setFont(loadFont(16f));
        spdBaseStatsPrefix.setHorizontalAlignment(SwingConstants.LEFT);
        baseStatsPanel.add(spdBaseStatsPrefix);
        baseStatsPanel.add(spdBaseStatsLabel[i]);
    }

    public void showPartyPanel(){
        updatePartyPanel();
        setVisible(true);
        MyPokemon.mainLayeredPane.moveToFront(this);
        this.requestFocusInWindow();
    }
    public void updatePartyPanel() {
        MonsterData[] monsters = MyPokemon.party;
        for (int i = 0; i < 3; i++) {
            MonsterData monster = monsters[i];
            if (monster.is_exist) {
                monsterSpeciesNameLabel[i].setText("" + monster.name);
                monsterImage[i].loadImage(monster.imgPath);
                monsterNickNameLabel[i].setText("" + ((monster.nickName != null) ? monster.nickName : monster.name));
                String status = (monster.HP > 0) ? "ALIVE" : "FAINTED";
                statusLabel[i].setText("" + status);
                hpLabel[i].setText("" + monster.HP);
                levelLabel[i].setText("" + monster.level);
                expLabel[i].setText("" + monster.exp);

                totalIVLabel[i].setText("" + (monster.IVHp + monster.IVAtk + monster.IVDef + monster.IVSpd));
                hpIVLabel[i].setText("" + monster.IVHp);
                atkIVLabel[i].setText("" + monster.IVAtk);
                defIVLabel[i].setText("" + monster.IVDef);
                spdIVLabel[i].setText("" + monster.IVSpd);

                totalEVLabel[i].setText("" + (monster.EVHp + monster.EVAtk + monster.EVDef + monster.EVSpd));
                hpEVLabel[i].setText("" + monster.EVHp);
                atkEVLabel[i].setText("" + monster.EVAtk);
                defEVLabel[i].setText("" + monster.EVDef);
                spdEVLabel[i].setText("" + monster.EVSpd);

                totalBaseStatsLabel[i].setText("" + (monster.baseHp + monster.baseAtk + monster.baseDef + monster.baseSpd));
                hpBaseStatsLabel[i].setText("" + monster.baseHp);
                atkBaseStatsLabel[i].setText("" + monster.baseAtk);
                defBaseStatsLabel[i].setText("" + monster.baseDef);
                spdBaseStatsLabel[i].setText("" + monster.baseSpd);
            } else {
                System.out.println("monster doenst exist. add empty panel");
            }
        }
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
