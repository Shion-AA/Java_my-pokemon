package mypokemon;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;
import javax.swing.JPanel;

public class MCSprite extends JPanel {

    private BufferedImage spriteSheet;
    private final int width = 400; // Width of a single sprite
    private final int height = 599; // Height of a single sprite
    private int facing = 0; // 0,1,2,3 = down, up, left, right
    private int state = 0;
    private int imageWidth = 24 * 3;
    private int imageHeight = (int)(24 * 3 * 1.5);

    public MCSprite() {
        try {
//            String MCSpritePath = "/mypokemon/images/player_sprite.png";
            spriteSheet = ImageIO.read(MyPokemon.class.getResource("/mypokemon/images/player_sprite.png"));
        } catch (Exception e) {
            e.printStackTrace();
        }
        setOpaque(false);
        setLayout(null);
        setSize(imageWidth, imageHeight);
    }

    public void setFacing(int facing, int state) {
        this.facing = facing;
        this.state = state;
        revalidate();
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
            if(facing == 3){
                state += 1;
            }
            state %= 4;
//            System.out.println("state: " + state + "\nfacing: " + facing);
            BufferedImage currentFrame = spriteSheet.getSubimage(state * width, facing * height, width, height);
            Image resizedImg = currentFrame.getScaledInstance(imageWidth, imageHeight, Image.SCALE_SMOOTH);
            g.drawImage(resizedImg, 0, 0, this);
        }
    }