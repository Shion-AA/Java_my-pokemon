package mypokemon;

import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.Random;
import javax.swing.JPanel;
import javax.swing.Timer;

public class MainMapController extends KeyAdapter {
    
    private static int mainMapMatrix[][] = new int[39][26];
    private static int x = 6;
    private static int y = 21;
    private final int MAX_X = 38;
    private final int MAX_Y = 25;
    
    private Timer moveTimer;
    private boolean isAnimating = false;
    private int animationFrames = 4;
    private int frameDelay = 50;
    private boolean movable = false;
    private double change_x = 0;
    private double change_y = 0;
    private int facing = 0;
    private Random rand = new Random();
    
    public MainMapController(int a, int b) {
        MyPokemon.mainMap.addKeyListener(this);
        initMapMatrix();
        x = a;
        y = b;
        MyPokemon.mainMap.setZoomArea(x,y,0,0);
    }

//    @Override
//    public void keyPressed(KeyEvent e) {
//        int keyCode = e.getKeyCode();
//        switch (keyCode) {
//            case KeyEvent.VK_W -> this.upPressed();
//            case KeyEvent.VK_S -> this.downPressed();
//            case KeyEvent.VK_A -> this.leftPressed();
//            case KeyEvent.VK_D -> this.rightPressed();
//            case KeyEvent.VK_ESCAPE -> this.escPressed();
//            default -> System.out.println("Error");
//        }
//    }
    
    @Override
    public void keyPressed(KeyEvent e) {
        int keyCode = e.getKeyCode();
        if (isAnimating) {
            return;
        }
        switch (keyCode) {
            case KeyEvent.VK_W -> startAnimation(() -> this.upPressed());
            case KeyEvent.VK_S -> startAnimation(() -> this.downPressed());
            case KeyEvent.VK_A -> startAnimation(() -> this.leftPressed());
            case KeyEvent.VK_D -> startAnimation(() -> this.rightPressed());
            case KeyEvent.VK_ESCAPE -> this.escPressed();
            default -> System.out.println("Error");
        }
    }
    
    private void startAnimation(Runnable action) {
        isAnimating = true;
        action.run();
        if(movable){
            runTileMoveAnim(0);
        }
        runMCWalkAnim(0);
        moveTimer = new Timer(frameDelay, new ActionListener() {
            private int frameCount = 1;

            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("" + movable);
                if(movable){
                    runTileMoveAnim(frameCount);
                }
                runMCWalkAnim(frameCount);

                frameCount++;
                if (frameCount >= animationFrames) {
                    movable = false;
                    x += change_x;
                    y += change_y;
                    change_x = 0;
                    change_y = 0;
                    moveTimer.stop();
                    isAnimating = false;
                    activateTile(moveToTile(x,y));
                }
            }
        });
        moveTimer.setDelay(50);
        moveTimer.start();
    }
    
    // 0,1,2,3 = down, up, left, right
    public void downPressed() {
        System.out.println("Down is pressed!");
        facing = 0;
        if (y + 1 <= MAX_Y && isMovableTile(x, y + 1)) {
            change_y = 1;
            movable = true;
        }

    }
    public void upPressed(){
        System.out.println("Up is pressed!!");
        facing = 1;
        if(y - 1 >= 0 && isMovableTile(x, y - 1)){
            change_y = -1;
            movable = true;
        }
    }
    public void leftPressed() {
        System.out.println("Left is pressed!");
        facing = 2;
        if (x - 1 >= 0 && isMovableTile(x - 1, y)) {
            change_x = -1;
            movable = true;
        }
    }
    public void rightPressed() {
        System.out.println("Right is pressed!");
        facing = 3;
        if (x + 1 <= MAX_X && isMovableTile(x + 1, y)) {
            change_x = 1;
            movable = true;
        }
    }
    public static void escPressed() {
        System.out.println("Esc is pressed! by MainMap");
        MyPokemon.grayHollow.setVisible(true);
        MyPokemon.mainLayeredPane.moveToFront(MyPokemon.grayHollow);
        MyPokemon.menuPanel.setVisible(true);
        MyPokemon.mainLayeredPane.moveToFront(MyPokemon.menuPanel);
        MyPokemon.menuPanel.requestFocusInWindow();
    }
    
    public boolean isMovableTile(int x, int y){
        boolean ret = true;
        if(mainMapMatrix[x][y] == 1){
            ret = false;
        }
        return ret;
    }
    
    public int moveToTile(int x, int y){
         MyPokemon.mainMap.setZoomArea(x,y,0,0);
         MyPokemon.mainMap.repaint();
         return mainMapMatrix[x][y];
    }
    
    public void activateTile(int tile){
        System.out.println("Stepped: " + tile);
        switch(tile){
            case 2:
            case 3:
            case 4:
                if(rand.nextInt(8) == 0){
                    System.out.println("Monster Appearred");
//                    MyPokemon.combatAreaPanel.showPanel();
                    MyPokemon.combatPanelController.startCombat(tile - 1);
                }
                break;
            case 5:
                break;
        }
    }
    
    public void runTileMoveAnim(int frameCount){
        double xOffset = (change_x != 0) ? change_x / (animationFrames - 1) * (frameCount + 1) : 0;
        double yOffset = (change_y != 0) ? change_y / (animationFrames - 1) * (frameCount + 1) : 0;
        MyPokemon.mainMap.setZoomArea(x, y, xOffset, yOffset);
        System.out.println("frameCount: " + frameCount);
        MyPokemon.mainMap.revalidate();
        MyPokemon.mainMap.repaint();
    }
    public void runMCWalkAnim(int frameCount){
        MyPokemon.mainCharSprite.setFacing(facing, frameCount + 1);
        MyPokemon.mainLayeredPane.moveToFront(MyPokemon.mainCharSprite);
    }
    public int getX(){
        return x;
    }
     public int getY(){
        return y;
    }
    
    public void toHome(){
        x = 6;
        y = 20;
        facing = 0;
        MyPokemon.mainCharSprite.setFacing(facing, 0);
        MyPokemon.mainLayeredPane.moveToFront(MyPokemon.mainCharSprite);
        MyPokemon.mainMap.setZoomArea(x, y, 0, 0);
        MyPokemon.mainMap.repaint();
        MyPokemon.mainMap.requestFocusInWindow();
    }
     
    private void initMapMatrix(){
//        0 = nothing
//        1 = obstructed
//        2 = grass 1
//        3 = grass 2
//        4 = grass 3
//        5 = door
        int i, j;   //i = x; j = y
        
        for(i = 0; i <= 38; i++){
            for(j = 0;j <= 25; j++){
                mainMapMatrix[i][j] = 0;
            }
        }
        
        for(i = 0; i <= 38; i++){
            for(j = 0;j <= 0; j++){
                mainMapMatrix[i][j] = 1;
            }
        }
        for(i = 0; i <= 38; i++){
            for(j = 25;j <= 25; j++){
                mainMapMatrix[i][j] = 1;
            }
        }
        for(i = 0; i <= 0; i++){
            for(j = 0;j <= 25; j++){
                mainMapMatrix[i][j] = 1;
            }
        }
        for(i = 38; i <= 38; i++){
            for(j = 0;j <= 25; j++){
                mainMapMatrix[i][j] = 1;
            }
        }
        for(i = 0; i <= 28; i++){
            for(j = 13;j <= 13; j++){
                mainMapMatrix[i][j] = 1;
            }
        }
        for(i = 5; i <= 8; i++){
            for(j = 19;j <= 20; j++){
                mainMapMatrix[i][j] = 1;
            }
        }
        mainMapMatrix[19][2] = 1;   //chicken
        mainMapMatrix[6][20] = 5;   //house door
        
//        Grass patch 3
        for(i = 2; i <= 7; i++){
            for(j = 6;j <= 11; j++){
                mainMapMatrix[i][j] = 4;
            }
        }
        
//        Grass patch 2
        for(i = 30; i <= 35; i++){
            for(j = 3;j <= 8; j++){
                mainMapMatrix[i][j] = 3;
            }
        }
        
//        Grass patch 1
        for(i = 28; i <= 33; i++){
            for(j = 15;j <= 20; j++){
                mainMapMatrix[i][j] = 2;
            }
        }
    }
    
}