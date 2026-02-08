package asteoid;

import javax.swing.*;

/**
 * Grafikus megvalósítása a teleportkapunak
 */
public class GStargate implements IView {


    /**
     * Updates the picture of the stargate.
     */
    @Override
    public void Update(){ View.asteroidPanel.add(image); }

    /**
     * JLabel that represents the stargate
     */
    private JLabel image;

    /**
     * Constructor of the graphic stargate.
     * @param x - X coordinate of the stargate.
     * @param y - Y coordinate of the stargate.
     */
    public GStargate(int x, int y) {
        ImageIcon pic = new ImageIcon("images/teleport.png");
        pic = Main.scaleImage(pic, 35, 35);
        image = new JLabel(pic);
        image.setBounds(x, y+20, 35, 35);
    }

    /**
     * Updates the stargate when it explodes. It removes it from the game.
     */
    public void UpdateWhenAsteroidExplodes(){
        View.asteroidPanel.remove(image);
    }

    /**
     * Updates the stargate when it gets hit by a sunstorm. It transfers it to a neightbour asteroid.
     * @param x - The new X coordinate of the stargate.
     * @param y - The new Y coordinate of the stargate.
     */
    public void UpdateWhenSunstormHits(int x, int y){
        View.asteroidPanel.remove(image);

        ImageIcon pic = new ImageIcon("images/teleport.png");
        pic = Main.scaleImage(pic, 35, 35);
        image = new JLabel(pic);
        image.setBounds(x, y+20, 35, 35);
        View.asteroidPanel.add(image);
    }

}
