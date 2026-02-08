package swingmvclab;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.List;

import javax.swing.*;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;

/*
 * The main window.
 */
public class StudentFrame extends JFrame {
    
    /*
     * This object stores the student data.
     * When the program is started it loads the data from the file,
     * when it is closed, it saves the data.
     * 
     * DO NOT MODIFY THIS ATTRIBUTE!
     */
    private StudentData data;
    /*
     * This function should create the components of the window.
     * E.g. table, labels, text fields, etc.
     */
    private void initComponents() {
        JTable table = new JTable(data);


        // creating a row sorter
        TableRowSorter<StudentData> sorter = new TableRowSorter<>(data);
        table.setRowSorter(sorter); // Set the sorter for the JTable


        //creating a scroller for the table and adding it in the frame
        table.setFillsViewportHeight(true);
        JScrollPane scroller = new JScrollPane(table);
        add(scroller,BorderLayout.CENTER);

        //creating widgets
       JLabel nameLabel = new JLabel("Name");
       JLabel neptunLable = new JLabel("Neptun");
       JTextField nameText = new JTextField(20);
       JTextField neptunText = new JTextField(6);
       JButton button = new JButton("New Student");

       //delete function
        JLabel nameDelete = new JLabel("Name");
        JTextField nameTextfield = new JTextField(26);
        JButton deleteButton = new JButton("Delete");

       //creating a panel and adding all the widgets innit
       JPanel adderPanel = new JPanel();
       adderPanel.add(nameLabel);
       adderPanel.add(nameText);
       adderPanel.add(neptunLable);
       adderPanel.add(neptunText);
       adderPanel.add(button);

       //adding delete features
        adderPanel.add(nameDelete);
        adderPanel.add(nameTextfield);
        adderPanel.add(deleteButton);


       //adding the panel in the frame in the south location
       add(adderPanel,BorderLayout.SOUTH);


       //creating a button listener to
        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String Name = nameText.getText();
                String neptun = neptunText.getText();

                if(Name.length() != 0 || neptun.length() != 0){
                   data.addStudent(Name,neptun);
                }

            }
        });

        deleteButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String Name = nameTextfield.getText();


                if(Name.length() != 0){

                    data.deleteStudent(Name);
                }

            }
        });


    }

    
    /*
     * Constructor of the window.
     * 
     * DO NOT MODIFY THIS CONSTRUCTOR!
     */
    @SuppressWarnings("unchecked")
    public StudentFrame() {
        super("Student administration");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        
        // Load data at startup:
        try {
            data = new StudentData();
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream("students.dat"));
            data.students = (List<Object[]>)ois.readObject();
            ois.close();
        } catch(Exception ex) {
            ex.printStackTrace();
        }
        
        // Save data at shutdown:
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                try {
                    ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("students.dat"));
                    oos.writeObject(data.students);
                    oos.close();
                } catch(Exception ex) {
                    ex.printStackTrace();
                }
            }
        });

        // Build the window:
        setMinimumSize(new Dimension(400, 300));
        initComponents();
        pack();
    }

    /*
     * Entry point of the program.
     * 
     * DO NOT MODIFY THIS FUNCTION!
     */
    public static void main(String[] args) {
        // Show the window:
        StudentFrame sf = new StudentFrame();
        sf.setVisible(true);
    }
    
}
