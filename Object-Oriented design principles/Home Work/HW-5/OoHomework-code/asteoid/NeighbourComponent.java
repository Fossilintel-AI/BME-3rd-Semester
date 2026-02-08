package asteoid;

import javax.swing.*;
import java.awt.*;
import java.util.LinkedList;

/**
 * Az aszteroidák szomszédságának ábrázolásához szükséges osztály
 */
public class NeighbourComponent extends JComponent {

    private static class Line {
        /**
         * x1 koordináta
         */
        int x1;
        /**
         * y1 koordináta
         */
        int y1;

        /**
         * x2 koordináta
         */
        int x2;

        /**
         * y2 koordináta
         */
        int y2;

        /**
         * Basic constructor for the line
         * @param x1 x1 coord
         * @param y1 y1 coord
         * @param x2 x2 coord
         * @param y2 y2 coord
         */
        public Line(int x1, int y1, int x2, int y2) {
            this.x1 = x1;
            this.y1 = y1;
            this.x2 = x2;
            this.y2 = y2;
        }

        /**
         * Equality inspection of two lines
         * @param l the line
         * @return the answer
         */
        public boolean Equals(Line l) {
            return (x1 == l.x1 && x2 == l.x2 && y1 == l.y1 && y2 == l.y2) || (x2 == l.x1 && x1 == l.x2 && y1 == l.y2 && y2 == l.y1);
        }
    }

    /**
     * A vonalakat tároló lista
     */
    private LinkedList<Line> lines = new LinkedList<>();

    /**
     * Adding a line to the list
     * @param x1 x1 coord
     * @param y1 y1 coord
     * @param x2 x2 coord
     * @param y2 y2 coord
     */
    public void addLine(int x1, int y1, int x2, int y2) {
        Line l = new Line(x1, y1, x2, y2);
        for(Line line : lines) {
            if(line.Equals(l)) return;
        }
        lines.add(l);
    }


    /**
     * Removing a line from the list
     * @param x1 x1 coord
     * @param y1 y1 coord
     * @param x2 x2 coord
     * @param y2 y2 coord
     */
    public void removeLine(int x1, int y1, int x2, int y2){
        Line l = new Line(x1, y1, x2, y2);
        LinkedList<Line> newList = new LinkedList<Line>();
        for(Line line : lines){
            if (!line.Equals(l)){
                newList.add(line);
            }
        }
        lines = newList;
    }


    /**
     * Painting the component to the window
     * @param g graphics
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        int db =0;
        for (Line line : lines) {
            g.setColor(Color.BLACK);
            g.drawLine(line.x1, line.y1, line.x2, line.y2);
            db++;
        }
        System.out.println("rajzolt db: " + db);
    }
}
