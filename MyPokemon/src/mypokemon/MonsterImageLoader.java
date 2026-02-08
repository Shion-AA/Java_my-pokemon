/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mypokemon;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class MonsterImageLoader extends JPanel {

    private BufferedImage image;  // Declare the image

    public MonsterImageLoader() {
        setSize(107, 107);  //900 600 - 160 160 in original: 600 400 - 107 107
        setPreferredSize(new Dimension(160, 160));
        setVisible(false);
        setOpaque(false);
    }

    public void loadImage(String path) {
        System.out.println("loading image: " + path);
        try {
            image = ImageIO.read(getClass().getResource(path));
            repaint();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (image != null) {
            g.drawImage(image, 0, 0, getWidth(), getHeight(), this);
        }
    }
}
