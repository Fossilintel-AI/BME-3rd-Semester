package swingmvclab;

import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import java.util.Iterator;
import java.util.List;

/*
 * Stores student data
 */
public class StudentData extends AbstractTableModel {

    /*
     * This attribute stores the student data.
     * Each item of List<> is an Object array of length 4. 
     * Each of these Object arrays stores the data corresponding
     * to a student in the following order:
     *   Name       (String)
     *   Neptun     (String)
     *   Signature  (Boolean)
     *   Mark       (Integer)
     * 
     * E.g. if the neptun code of the third student is required,
     * it can be accessed as follows:
     *   (String)students.get(2)[1]
     * 
     * DO NOT MODIFY THIS ATTRIBUTE!
     */
    public List<Object[]> students;

    @Override
    public int getRowCount() {
        return students.size();
    }

    @Override
    public int getColumnCount() {
        return 4;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        return students.get(rowIndex)[columnIndex];
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return columnIndex == 3;
    }

    @Override
    public void setValueAt(Object aValue, int rowIndex, int columnIndex) {
        if(columnIndex == 3){
            students.get(rowIndex)[columnIndex] = aValue;
            fireTableCellUpdated(rowIndex,columnIndex);
        }
    }

    @Override
    public String getColumnName(int column) {
        switch (column) {
            case 0:
                return "Name";
            case 1:
                return "Neptun";
            case 2:
                return "Signature";
            case 3:
                return "Mark";
            default:
                return super.getColumnName(column);
        }
    }

    @Override
    public Class<?> getColumnClass(int columnIndex) {
       if(columnIndex == 2)
       {
          return Boolean.class;

       }
       else if(columnIndex == 3)
       {
          return Integer.class;
       }
       else{
           return Object.class;
       }
    }

    public void addStudent(String name, String neptun){
        Object[] newStudent = { name, neptun, false, 0 };
        students.add(newStudent);
        int newRow = students.size() - 1;
        fireTableRowsInserted(newRow, newRow);
    }

    public void deleteStudent(String name) {
        // Use an iterator to safely remove items while iterating
        Iterator<Object[]> iterator = students.iterator();
        int rowIndex = 0;

        while (iterator.hasNext()) {
            Object[] student = iterator.next();

            if (name.equals(student[0])) {
                iterator.remove(); // Remove the student from the list
                fireTableRowsDeleted(rowIndex, rowIndex); // Notify table of row deletion
                return; // Exit the loop after deleting the student
            }
            rowIndex++;
        }
    }

}
