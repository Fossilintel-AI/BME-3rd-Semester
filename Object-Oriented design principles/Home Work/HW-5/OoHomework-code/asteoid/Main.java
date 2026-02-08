package asteoid;

import javax.swing.*;
import java.awt.*;

/**
 * Main osztály
 */
public class Main {

    /**
     * Játék
     */
    static Game game;
    /**
     * A játék pályája
     */
    static Map map;
    /**
     * Grafikus megjelenítés
     */
    static View view;


    /**
     * resize the original image
     * @param im
     * @return
     */
    public static ImageIcon scaleImage(ImageIcon im, int width, int height) {
        Image i = im.getImage();
        i = i.getScaledInstance(width,height, Image.SCALE_SMOOTH);
        return new ImageIcon(i);
    }

    /**
     * Method for initializing map
     */
    private static void initmap(int a, int s, int u){
        game = new Game();
        map = new Map(game);
        map.GenerateMap(a, s, u);
    }

    /**
     * A program belépési pontja
     * @param args
     */
    public static void main(String[] args) {
        view = new View();
        initmap(30,5,3);
        game.StartGame(map);
        map.UpdateViews();

    }



}