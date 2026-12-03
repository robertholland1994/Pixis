package pixis.ui.components;

import javax.swing.JComponent;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Dimension;

import java.awt.image.BufferedImage;

public class ImageComponent extends JComponent
{
    private final BufferedImage image;

    public ImageComponent(BufferedImage image)
    {
        this.image = image;
        this.setPreferredSize(new Dimension(image.getWidth(), image.getHeight()));
    }

    public void paintComponent(Graphics g)
    {
        BufferedImage img = image;
        g.drawImage(img, 0, 0, null);
    }
}