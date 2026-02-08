package asteoid;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Játék grafikája
 */
public class View {
    /**
     * A frame amiben dolgozunk
     */
    public static JFrame jf;

    /**
     * Az adatokat megjelenítő panel
     */
    public static JPanel asteroidPanel;

    /**
     * Ablakméretek
     */
    public static int windowX = 1280;
    public static int windowY = 720;

    /**
     * A kiválasztott tárgy indexei.
     */
    static int selectedInventoryIndex=-1;
    static int selectedStargateIndex=-1;


    /**
     * Az inventory listák.
     */
    public static Settler activeSettler;
    static JLabel activeSettlerName;
    static JList<String> activeSettlerInventory;
    static DefaultListModel<String> dfmSettler;
    static JList<String> activeSettlerSgInventory;
    static DefaultListModel<String> dfmStargate;

    /**
     * Egyes adatokat tároló Label-ek.
     */
    static JLabel asteroidLayer;
    static JLabel asteroidResource;
    static JLabel sunstormLabel;
    static JList<String> asteroidInventory;
    static  DefaultListModel<String> dfmAsteroid;

    /**
     * A vezérlőgombok.
     */
    static JButton mineBtn;
    static JButton drillBtn;
    static JButton teleportBtn;
    static JButton craftRobotBtn;
    static JButton craftTeleportBtn;
    static JButton dumpInsideBtn;
    static JButton dumpOutsideBtn;
    static JButton placeTeleportBtn;


    public static NeighbourComponent neighbourComponent;

    /**
     * Initializing the view, placing the buttons, drawing the map
     */
    public View() {
        jf = new JFrame("Asteroid");
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jf.setSize(new Dimension(windowX,windowY));
        asteroidPanel = new JPanel();
        asteroidPanel.setLayout(null);

        dfmSettler = new DefaultListModel<>();
        dfmAsteroid = new DefaultListModel<>();
        dfmStargate = new DefaultListModel<>();

        asteroidLayer = new JLabel();
        asteroidResource = new JLabel();

        sunstormLabel = new JLabel();
        sunstormLabel.setBounds(50, 5, 150, 30);
        asteroidPanel.add(sunstormLabel);

        mineBtn = new JButton("Mine");
        mineBtn.setBounds(1000,30,150,30);
        drillBtn = new JButton("Drill");
        drillBtn.setBounds(1000,70,150,30);
        teleportBtn = new JButton("Use teleport");
        teleportBtn.setBounds(1000,110,150,30);
        craftRobotBtn = new JButton("Craft robot");
        craftRobotBtn.setBounds(1000,150,150,30);
        craftTeleportBtn = new JButton("Craft teleport");
        craftTeleportBtn.setBounds(1000,190,150,30);
        dumpInsideBtn = new JButton("Dump inside");
        dumpInsideBtn.setBounds(1000,230,150,30);
        dumpOutsideBtn = new JButton("Dump outside");
        dumpOutsideBtn.setBounds(1000,270,150,30);
        placeTeleportBtn = new JButton("Place teleport");
        placeTeleportBtn.setBounds(1000,310,150,30);


        mineBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                activeSettler.Mine();
            }
        });
        drillBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                activeSettler.Drill();

            }
        });
        teleportBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                activeSettler.UseTeleport();
            }
        });
        craftRobotBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                activeSettler.CraftRobot();
            }
        });
        craftTeleportBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                activeSettler.CraftStargate();
            }
        });
        dumpOutsideBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(selectedInventoryIndex!=-1) activeSettler.DumpOutside(activeSettler.GetResourceByIndex(selectedInventoryIndex));
                selectedInventoryIndex = -1;
            }
        });
        dumpInsideBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(selectedInventoryIndex!=-1)activeSettler.DumpInside(activeSettler.GetResourceByIndex(selectedInventoryIndex));
                selectedInventoryIndex = -1;
            }
        });
        placeTeleportBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(selectedStargateIndex!=-1) activeSettler.PlaceStargate(activeSettler.GetStargate(selectedStargateIndex));
                selectedStargateIndex = -1;
            }
        });

        activeSettlerName = new JLabel("settler");
        activeSettlerInventory =new JList<String>();

        asteroidPanel.add(activeSettlerName);
        activeSettlerName.setBounds(1000,0,150,30);

        asteroidPanel.add(mineBtn);
        asteroidPanel.add(drillBtn);
        asteroidPanel.add(teleportBtn);
        asteroidPanel.add(craftRobotBtn);
        asteroidPanel.add(craftTeleportBtn);
        asteroidPanel.add(dumpInsideBtn);
        asteroidPanel.add(dumpOutsideBtn);
        asteroidPanel.add(placeTeleportBtn);

        neighbourComponent = new NeighbourComponent();
        neighbourComponent.setBounds(0,0,windowX,windowY);
        asteroidPanel.add(neighbourComponent);
        jf.add(asteroidPanel);


        jf.setVisible(true);

    }

    /**
     * Wait for an action on the current settler, the perform that action
     * @param s the current settler
     */
    public static void WaitForAction(Settler s) {
        activeSettler = s;
        activeSettlerName.setText(s.GetSettlerName());

        setupInventory(s);
        setupStargates(s);
        setupAsteroids(s);

        configureUIComponents();

        changeActiveSettlerImage("images/activesettler.png");

        waitForActionCompletion();

        changeActiveSettlerImage("images/settler.png");
        activeSettler.setActionDone(false);
    }

    private static void setupInventory(Settler s) {
        dfmSettler.clear();
        s.WriteInventory();
        activeSettlerInventory = new JList<>(dfmSettler);
        activeSettlerInventory.addListSelectionListener(e -> selectedInventoryIndex = e.getFirstIndex());
    }

    private static void setupStargates(Settler s) {
        dfmStargate.clear();
        s.WriteStargates();
        activeSettlerSgInventory = new JList<>(dfmStargate);
        activeSettlerSgInventory.addListSelectionListener(e -> selectedStargateIndex = e.getFirstIndex());
    }

    private static void setupAsteroids(Settler s) {
        dfmAsteroid.clear();
        s.WriteAsteroid();
        asteroidInventory = new JList<>(dfmAsteroid);
    }

    private static void configureUIComponents() {
        asteroidLayer.setBounds(1000, 520, 150, 20);
        asteroidResource.setBounds(1000, 540, 150, 20);

        JScrollPane inventoryScroll = createScrollPane(activeSettlerInventory, 1000, 400, 70, 100);
        JScrollPane asteroidScroll = createScrollPane(asteroidInventory, 1000, 560, 150, 100);
        JScrollPane stargateScroll = createScrollPane(activeSettlerSgInventory, 1080, 400, 70, 100);

        asteroidPanel.add(inventoryScroll);
        asteroidPanel.add(asteroidLayer);
        asteroidPanel.add(asteroidResource);
        asteroidPanel.add(asteroidScroll);
        asteroidPanel.add(stargateScroll);
    }

    private static JScrollPane createScrollPane(JList<?> list, int x, int y, int width, int height) {
        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setViewportView(list);
        scrollPane.setBounds(x, y, width, height);
        return scrollPane;
    }

    private static void waitForActionCompletion() {
        while (!activeSettler.isActionDone()) {
            // Busy wait, consider adding a sleep or yielding for better performance
        }
    }


    /**
     * Changes the active settlers image to the green image
     * @param filepath the path to the image
     */
    private static void changeActiveSettlerImage(String filepath){
        //Vissza az alap képre mert már nem aktív
        ImageIcon pic = new ImageIcon(filepath);
        pic = Main.scaleImage(pic, 35, 35);
        JLabel image = new JLabel(pic);
        image.setBounds(activeSettler.asteroid.GAst.getX(), activeSettler.asteroid.GAst.getY(), 35, 35);

        activeSettler.GSet.setImage(image);

        activeSettler.UpdateView();
        activeSettler.asteroid.UpdateView();
        View.jf.invalidate();
        View.jf.revalidate();
        View.jf.repaint();
    }

}
