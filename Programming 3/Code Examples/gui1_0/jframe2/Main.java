
package jframe2;

import javax.swing.*;
import java.awt.event.*;
import java.awt.*;


public class Main {
	public static void main(String[] args) {
		JFrame f = new JFrame("Swing Example");
		JPanel p = new JPanel();
		JButton b = new JButton("Click Me!");
		JTextField t = new JTextField("Type here!");

		b.setActionCommand("date");
		ActionListener al = new MyActionListener(t);
		b.addActionListener(al);


		p.add(b);
		p.add(t);
		f.add(p, BorderLayout.NORTH);

		f.pack();
		f.setDefaultCloseOperation(f.EXIT_ON_CLOSE);
		f.setVisible(true);
	}
}