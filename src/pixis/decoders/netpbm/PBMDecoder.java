package pixis.decoders.netpbm;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;

import java.awt.image.BufferedImage;

import javax.imageio.IIOException;

public class PBMDecoder
{
    private final String path;
    private BufferedImage image;
    private BufferedInputStream stream;

    private static final int MAX_DIMENSION = 8192;

    public PBMDecoder(String path)
    {
        this.path = path;
    }

    private void open() throws IOException
    {
        this.stream = new BufferedInputStream(new FileInputStream(path));
    }

    public BufferedImage decode() throws IOException
    {
        this.open();
        String format = this.next();

        if (format.equals("P1"))
            decodeP1();
        else if (format.equals("P4"))
            decodeP4();
        else
            throw new IIOException("Unsupported PBM format: " + format);

        stream.close();
        return image;
    }

    private void decodeP1() throws IOException
    {
        int width, height;
        
        width = this.nextInt();
        if (width <= 0 || width > MAX_DIMENSION)
            throw new IIOException("Invalid header: image width " + width + " is outside the permitted range (1 - " + MAX_DIMENSION + ")");

        height = this.nextInt();
        if (height <= 0 || height > MAX_DIMENSION)
            throw new IIOException("Invalid header: image height " + height + " is outside the permitted range (1 - " + MAX_DIMENSION + ")");
        
        image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

        for (int h = 0; h < height; h++)
        {
            for (int w = 0; w < width; w++)
            {
                image.setRGB(w, h, this.getRGB("P1"));
            }
        }
    }

    private void decodeP4() throws IOException
    {
        throw new IIOException("P4 decoding is not yet supported");
    }

    private String next() throws IOException
    {
        String token = "";

        int data;
        while ((data = stream.read()) != -1)
        {
            if (this.isWhiteSpace(data) && token.length() > 0)
                return token;
            if (this.isWhiteSpace(data))
                continue;
                
            if (data == 35)
            {
                this.skipComment();
                
                if (token.length() > 0)
                    return token;
                
                continue;
            }

            token += (char) data;
        }

        if (token.length() > 0)
            return token;

        throw new IIOException("Unexpected EOF in PBM file");
    }

    private int nextInt() throws IOException
    {
        int next = -1;
        int data;
        while ((data = stream.read()) != -1)
        {
            if (this.isWhiteSpace(data) && next == -1)
                continue;
            if (this.isWhiteSpace(data))
                return next;

            if (data == 35)
            {
                this.skipComment();

                if (next != -1)
                    return next;
                
                continue;
            }

            if (data < '0' || data > '9')
                throw new IIOException("Unexpected character in PBM file");
            
            next = appendDigit(next, data);
        }
        
        if (next != -1)
            return next;
        
        throw new IIOException("Unexpected EOF in PBM file");
    }

    private int readAsciiBit() throws IOException
    {
        int data;
        while ((data = stream.read()) != -1)
        {
            if (this.isWhiteSpace(data))
                continue;
            
            if (data == 35)
            {
                this.skipComment();
                continue;
            }

            if (data < '0' || data > '1')
                throw new IIOException("Unexpected character in PBM file");

            return (data - '0');
        }

        throw new IIOException("Unexpected EOF in PBM file");
    }

    private void skipComment() throws IOException
    {
        int data;
        while ((data = stream.read()) != -1)
        {
            if (this.isLineBreak(data))
                return;
        }
    }

    private int appendDigit(int value, int data) throws IIOException
    {
        if (value == -1)
            value = 0;
        if (value > (Integer.MAX_VALUE - (data - '0')) / 10)
            throw new IIOException("Integer overflow");

        return value * 10 + (data - '0');
    }

    private boolean isLineBreak(int data)
    {
        return (data == 10 || data == 13); 
    }

    private boolean isWhiteSpace(int data)
    {
        return (this.isLineBreak(data) || data == 9 ||data == 11 || data == 12 ||data == 32);
    }

    private int getRGB(String format) throws IOException
    {
        if (!(format.equals("P1")))
            throw new IIOException("Unsupported PBM format: " + format);
        
        int rgb = 0;
        if (format.equals("P1"))
            rgb = 0xFFFFFF * (1 - this.readAsciiBit());
        
        return rgb;
    }
}