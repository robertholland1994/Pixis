package pixis.decoders.netpbm;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;

import java.awt.image.BufferedImage;

import javax.imageio.IIOException;

public class PPMDecoder
{
    private final String path;
    private BufferedImage image;
    private BufferedInputStream stream;

    private static final int MAX_DIMENSION = 8192;

    public PPMDecoder(String path)
    {
        this.path = path;
    }

    private void open() throws IOException
    {
        this.stream = new BufferedInputStream(new FileInputStream(path));
    }

    public void decode() throws IOException
    {
        this.open();
        String format = this.next();

        if (format.equals("P3"))
            decodeP3();
        else if (format.equals("P6"))
            decodeP6();
        else
            throw new IIOException("Unsupported PPM format: " + format);
        
        stream.close();
    }

    private void decodeP3() throws IOException
    {
        int width, height, max;
        
        width = this.nextInt();
        if (width <= 0 || width > MAX_DIMENSION)
            throw new IIOException("Invalid header: image width " + width + " is outside the permitted range (1 - " + MAX_DIMENSION + ")");

        height = this.nextInt();
        if (height <= 0 || height > MAX_DIMENSION)
            throw new IIOException("Invalid header: image height " + height + " is outside the permitted range (1 - " + MAX_DIMENSION + ")");
        
        max = this.nextInt();
        if (max <= 0 || max >= 65536)
            this.throwInvalidHeader();
        
        image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        
        for (int h = 0; h < height; h++)
        {
            for (int w = 0; w < width; w++)
            {
                image.setRGB(w, h, this.getRGB(max, "P3"));
            }
        }
    }

    private void decodeP6() throws IOException
    {
        int width, height, max;
        
        width = this.nextInt();
        if (width <= 0 || width > MAX_DIMENSION)
            throw new IIOException("Invalid header: image width " + width + " is outside the permitted range (1 - " + MAX_DIMENSION + ")");

        height = this.nextInt();
        if (height <= 0 || height > MAX_DIMENSION)
            throw new IIOException("Invalid header: image height " + height + " is outside the permitted range (1 - " + MAX_DIMENSION + ")");
        
        max = this.nextInt();
        if (max <= 0 || max >= 65536)
            this.throwInvalidHeader();
        
        image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

        for (int h = 0; h < height; h++)
        {
            for (int w = 0; w < width; w++)
            {
                image.setRGB(w, h, this.getRGB(max, "P6"));
            }
        }
    }

    private void throwInvalidHeader() throws IIOException
    {
        throw new IIOException("Invalid PPM header");
    }

    private String next() throws IOException
    {
        String token = "";

        int data;
        while ((data = stream.read()) != -1)
        {
            if (data == 35)
            {
                this.skipComment();
                
                if (token.length() > 0)
                    return token;
                
                continue;
            }
            
            if (this.isWhiteSpace(data) && token.length() > 0)
                return token;
            if (this.isWhiteSpace(data))
                continue;

            token += (char) data;
        }

        if (token.length() > 0)
            return token;

        return null;
    }

    private int readSample(int max) throws IOException
    {
        int b1, b2;
        b1 = stream.read();
        if (b1 == -1)
            throw new IIOException("Unexpected EOF in PPM file");
        if (max <= 255)
            return b1;
            
        b2 = stream.read();
        if (b2 == -1)
            throw new IIOException("Unexpected EOF in PPM file");
        
        return (b1 << 8) | b2;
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
                throw new IIOException("Unexpected character in PPM file");
            
            next = appendDigit(next, data);
        }
        
        if (next != -1)
            return next;
        
        throw new IIOException("Unexpected EOF in PPM file");
    }

    private void skipComment() throws IOException
    {
        int data;
        while((data = stream.read()) != -1)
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

    private int getRGB(int max, String format) throws IOException
    {
        if (!(format.equals("P3") || format.equals("P6")))
            throw new IIOException("Unsupported PPM format: " + format);

        int r, g, b;
        if (format.equals("P3"))
        {
            r = this.nextInt();
            g = this.nextInt();
            b = this.nextInt();
        }
        else
        {
            r = this.readSample(max);
            g = this.readSample(max);
            b = this.readSample(max);
        }

        if (r > max || g > max || b > max)
            throw new IIOException("RGB value greater than MaxVal");
        
        if (max < 255 || max > 255)
        {
            r = scaleColorSample(r, max);
            g = scaleColorSample(g, max);
            b = scaleColorSample(b, max);
        } 

        return (r << 16) | (g << 8) | b;
    }

    private int scaleColorSample(int sample, int max)
    {
        double scaled = ((double) sample / max) * 255;
        return (int) Math.round(scaled);
    }

    public BufferedImage getImage()
    {
        return image;
    }
}