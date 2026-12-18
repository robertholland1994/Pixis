package pixis;

import pixis.ui.ImageViewer;
import java.io.IOException;
import java.awt.image.BufferedImage;

public class Pixis
{
    public static void main(String[] args) throws IOException
    {
        if (args.length == 0)
            throw new IllegalArgumentException("Invalid file path: No path provided");

        BufferedImage image = new ImageLoader().load(args[0]);
        ImageViewer.launch(image);
    }
}