package asteoid;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Grafikus megvalósítása az aszteroidának
 */
public class GAsteroid extends JButton implements IView {

    /**
     * Coordinates of the asteroid
     */
    private int x, y;

    /**
     * ImageIcon that we give to the JLabel constructor
     */
    private ImageIcon image;

    /**
     * The asteroid that needs to be shown.
     */
    Asteroid asteroid;

    /**
     * Constructor that creates the image of an asteroid at given coordinates
     * @param x - X coordinate of the asteroid
     * @param y - Y coordinate of the asteroid
     * @param a - the given asteroid that needs to be shown
     */
    public GAsteroid(int x, int y, Asteroid a) {
        this.x=x;
        this.y=y;
        image = new ImageIcon("images/asteroid.png");
        image = Main.scaleImage(image,30,30);
        asteroid = a;
        this.setBackground(new Color(1,1,1,0));
        this.setBorderPainted(false);
        this.setIcon(image);
        this.setBounds(x,y, 30,30);
        this.setRolloverEnabled(false);
        this.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                View.activeSettler.Move(asteroid);
            }
        });
    }

    /**
     * Returns the X coordinate of an asteroid
     * @return X coordinate of asteroid
     */
    public int GetX() {return x;}

    /**
     * Returns the Y coordinate of an asteroid
     * @return Y coordinate of asteroid
     */
    public int GetY() {return y;}


    /**
     * Refreshes the image of the asteroid
     */
    @Override
    public void Update(){
        image = new ImageIcon("images/asteroid.png");
        image = Main.scaleImage(image,30,30);
        this.setBackground(new Color(1,1,1,0));
        this.setBorderPainted(false);
        this.setIcon(image);
        this.setBounds(x,y, 30,30);
        this.setRolloverEnabled(false);
        View.asteroidPanel.remove(this);
        View.asteroidPanel.add(this);
    }

    /***
     * Refreshes the asteroid, if it becomes close to sun. (it becomes red)
     */
    public void UpdateIfCloseToSun(){
        image = new ImageIcon("images/asteroid_closetosun.png");
        image = Main.scaleImage(image,30,30);
        this.setBackground(new Color(1,1,1,0));
        this.setBorderPainted(false);
        this.setIcon(image);
        this.setBounds(x,y, 30,30);
        this.setRolloverEnabled(false);
        View.asteroidPanel.remove(this);
        View.asteroidPanel.add(this);
    }

    /***
     * Connects two neighbour with a line.
     * @param a
     */
    public void DrawNeighbour(Asteroid a) {
        int x1 = getX()+15;
        int y1 = getY()+15;
        int x2 = a.GAst.GetX()+15;
        int y2 = a.GAst.GetY()+15;
        View.neighbourComponent.addLine(x1,y1,x2,y2);
    }

    /***
     * If an asteroid explodes we call this method. It removes the given asteroid, and the line(s) between the neighbours
     * @param a - The asteroid that needs to be removed
     */
    public void UpdateIfExploded(Asteroid a) {
        for(Asteroid asteroid : a.GetNeighbours()){
            int x1 = getX()+15;
            int y1 = getY()+15;
            int x2 = asteroid.GAst.GetX()+15;
            int y2 = asteroid.GAst.GetY()+15;
            View.neighbourComponent.removeLine(x1, y1, x2, y2);

        }

        View.asteroidPanel.remove(this);

    }

}
