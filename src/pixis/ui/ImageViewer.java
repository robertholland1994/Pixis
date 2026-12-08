package pixis.ui;

import pixis.decoders.netpbm.PPMDecoder;
import pixis.ui.components.ImageComponent;

import java.io.FileNotFoundException;
import java.io.IOException;

import javax.swing.JFrame;
import javax.swing.ImageIcon;
import javax.imageio.IIOException;

public class ImageViewer
{
    public static void launch(String[] args) throws IOException, IIOException
    {
        if (args.length == 0)
            throw new IllegalArgumentException("No image path provided");
        
        PPMDecoder decoder = new PPMDecoder(args[0]);
        decoder.decode();

        JFrame frame = new JFrame();
        frame.setIconImage(new ImageIcon("assets/pixis_icon.png").getImage());
        frame.setTitle("Pixis Image Viewer");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        ImageComponent component = new ImageComponent(decoder.getImage());
        frame.add(component);
        frame.pack();
        
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}