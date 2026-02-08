package mypokemon;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;
import javax.swing.JPanel;

public class BallSprite extends JPanel {

    private BufferedImage spriteSheet;
    private final int frameWidth = 200; // Width of a single frame
    private final int frameHeight = 200; // Height of a single frame
    private int frameIndex = 0; // Current frame index (0, 1, 2)
    private int scaledWidth = 20;
    private int scaledHeight = 20;

    public BallSprite() {
        try {
            spriteSheet = ImageIO.read(MyPokemon.class.getResource("/mypokemon/images/pokeBallScaled.png"));
        } catch (Exception e) {
            e.printStackTrace();
        }
        setVisible(false);
        setOpaque(false);
        setLayout(null);
        setSize(scaledWidth, scaledHeight);
    }


    public void setFrame(int frameIndex) {
        this.frameIndex = frameIndex % 3;
        revalidate();
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (spriteSheet != null) {
            BufferedImage currentFrame = spriteSheet.getSubimage(frameIndex * frameWidth, 0, frameWidth, frameHeight);

            Image resizedImg = currentFrame.getScaledInstance(scaledWidth, scaledHeight, Image.SCALE_SMOOTH);
            g.drawImage(resizedImg, 0, 0, this);
        }
    }
}
