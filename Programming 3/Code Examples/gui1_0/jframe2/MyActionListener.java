
package jframe2;

import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
import java.util.Date;

class MyActionListener implements ActionListener {
  JTextField t;
  public MyActionListener(JTextField tt) { t = tt;}
  public void actionPerformed(ActionEvent ae) {
    if (ae.getActionCommand().equals("date")) {
      t.setText((new Date()).toString());
    }
 }
}

