package asteoid;

import javax.swing.*;

/**
 * Grafikus megvalósítása az ufo-nak
 */
public class GUFO implements IView {

    /**
     * Updates the image of UFO.
     */
    @Override
    public void Update(){View.asteroidPanel.add(image);}

    /**
     * JLabel that represents the UFO.
     */
    private JLabel image;

    /**
     * Constructor of GUFO.
     * @param x - X coordinate of the UFO.
     * @param y - Y coordinate of the UFO.
     */
    public GUFO(int x, int y) {
        ImageIcon pic = new ImageIcon("images/ufo.png");
        pic = Main.scaleImage(pic, 50, 50);
        image = new JLabel(pic);
        image.setBounds(x, y, 35, 35);
    }

    /**
     * Updates the GUFO when the UFO moves.
     * @param x - The new X coordinate of the UFO.
     * @param y - The new Y coordinate of the UFO.
     */
    public void UpdateWhenMoved(int x, int y){
        image.setBounds(x, y, 35, 35);
        View.asteroidPanel.add(image);

    }


}
