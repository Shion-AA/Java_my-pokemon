/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mypokemon;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.imageio.ImageIO;
import javax.swing.JPanel;

class MainMap extends JPanel {
        private BufferedImage image;
        private int zoomX, zoomY, zoomWidth, zoomHeight;
        private final int tileSize = 24;
        private final double zoom = 3.0;
        private final int wTileNum = 11;
        private final int hTileNum = 7;
        private final int width = (int)(tileSize * wTileNum * zoom);
        private final int height = (int)(tileSize * hTileNum * zoom);

        public MainMap() {
            BufferedImage mainMap = null;
            try {
                mainMap = ImageIO.read(MyPokemon.class.getResource("/mypokemon/images/mapFinal.png"));
            } catch (IOException ex) {
                Logger.getLogger(MainFrame.class.getName()).log(Level.SEVERE, null, ex);
            }
            this.image = mainMap;
            this.zoomWidth = image.getWidth();
            this.zoomHeight = image.getHeight();
            this.setBackground(Color.WHITE);
            this.setFocusable(true);
        }

        public void setZoomArea(int x, int y, double xOffset, double yOffset) {
            this.zoomX = ((x - 6) * tileSize) + (int)(xOffset * (double)tileSize);
            this.zoomY = ((y - 4) * tileSize) + (int)(yOffset * (double)tileSize);
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            
            g2d.scale(zoom, zoom);
            g2d.drawImage(image, 0, 0, width, height, zoomX, zoomY, zoomX + width, zoomY + height, null);
        }

        @Override
        public Dimension getPreferredSize() {
            return new Dimension((int) (width * zoom), (int) (height * zoom));
        }
    }
