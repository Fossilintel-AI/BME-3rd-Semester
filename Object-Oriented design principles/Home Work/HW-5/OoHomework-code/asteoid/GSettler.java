package asteoid;

import javax.swing.*;

/**
 * Grafikus megvalósítása a telepesnek
 */
public class GSettler implements IView {

    /**
     * JLabel in which we store the image of a settler. Changes upon game state.
     */
    private JLabel image;
    /**
     * ImageIcon that we give to the JLabel constructor
     */
    private ImageIcon pic;


    /**
     * A telepes grafikus megjelenítése
     * @param x - koordináta
     * @param y - koordináta
     */
    public GSettler(int x, int y) {
        pic = new ImageIcon("images/settler.png");
        pic = Main.scaleImage(pic, 35, 35);
        image = new JLabel(pic);
        image.setBounds(x, y, 35, 35);
    }

    @Override
    public void Update() {
        View.asteroidPanel.add(image);
    }

    /**
     * Ha a telepes mozog, frissítjük a képet
     * @param x koordináta
     * @param y koordináta
     */
    public void UpdateWhenMoved(int x, int y){
        image.setBounds(x, y, 35, 35);
        View.asteroidPanel.add(image);

    }

    /**
     * Beállítja a képet
     * @param newimage
     */
    public void setImage(JLabel newimage) {
        //Enélkül mindig egy újat hozzáadna és egymáson lenne nagyon sok kép
        View.asteroidPanel.remove(image);
        this.image = newimage;
    }

    /**
     * Ha a telepes meghal, letörüljük a képét
     */
    public void UpdateWhenDied() {
        View.asteroidPanel.remove(image);
    }
}
