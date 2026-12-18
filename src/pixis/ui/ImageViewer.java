package pixis.ui;

import pixis.ui.components.ImageComponent;

import java.io.FileNotFoundException;
import java.io.IOException;

import javax.swing.JFrame;
import javax.swing.ImageIcon;
import javax.imageio.IIOException;

import java.awt.image.BufferedImage;

public class ImageViewer
{
    public static void launch(BufferedImage image) throws IOException, IIOException
    {   
        JFrame frame = new JFrame();
        frame.setIconImage(new ImageIcon("assets/pixis_icon.png").getImage());
        frame.setTitle("Pixis Image Viewer");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        ImageComponent component = new ImageComponent(image);
        frame.add(component);
        frame.pack();
        
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}