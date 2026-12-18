package pixis;

import pixis.decoders.netpbm.PPMDecoder;
import pixis.decoders.netpbm.PBMDecoder;

import java.nio.file.Path;
import java.io.IOException;
import java.awt.image.BufferedImage;


public class ImageLoader
{
    public BufferedImage load(String path) throws IOException
    {
        String extension = this.getFileExtension(path);

        if (extension.equals("ppm"))
            return new PPMDecoder(path).decode();
        else if (extension.equals("pbm"))
            return new PBMDecoder(path).decode(); 
        else
            throw new IllegalArgumentException("Unsupported file extension: " + extension);
    }

    private String getFileExtension(String path) throws IOException
    {
        Path file = Path.of(path).getFileName();
        if (file == null)
            throw new IllegalArgumentException("Invalid file path: No file name");
        String name = file.toString();

        int extensionIndex = name.lastIndexOf(".");

        if (extensionIndex == -1 || extensionIndex == path.length() - 1)
            throw new IllegalArgumentException("Invalid file path: No file extension");
        if (extensionIndex == 0)
            throw new IllegalArgumentException("Invalid file path: No file name before extension");
        
        return name.substring(extensionIndex + 1).toLowerCase();

    }
}