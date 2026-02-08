package asteoid;

import javax.swing.*;

/**
 * Grafikus megvalósítása a robotnak
 */
public class GRobot implements IView {


    @Override
    public void Update(){View.asteroidPanel.add(image);}


    /**
     * The JLabel where we store the image of the robot.
     */
    private JLabel image;

    /**
     * Constructor of GRobot. Sets the JLabel's image to the robot's image.
     * @param x - X coordinate, that the robot needs to be shown on.
     * @param y - Y coordinate, that the robot needs to be shown on.
     */
    public GRobot(int x, int y){
        ImageIcon pic = new ImageIcon("images/robot.png");
        pic = Main.scaleImage(pic, 35, 35);
        image = new JLabel(pic);
        image.setBounds(x, y, 35, 35);
    }

    /**
     * It updates a robot when it moves. Replaces its image.
     * @param x - X coordinate, that the robot needs to be shown on.
     * @param y - Y coordinate, that the robot needs to be shown on.
     */
    public void UpdateWhenMoved(int x, int y){
        image.setBounds(x, y, 35, 35);
        View.asteroidPanel.add(image);

    }

    /**
     * It updates a robot when it dies. It removes the image of the robot from the game.
     */
    public void UpdateWhenDied() {
        View.asteroidPanel.remove(image);
    }


}
