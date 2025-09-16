package Views;

import Models.Student;

import javax.swing.*;
import java.awt.event.ActionListener;

public class StudentGUI extends JFrame {
    private JPanel panel1;
    private JList<Student> StudentList;
    private JPanel StudentInput;
    private JLabel LabelFirstName;
    private JTextField InputFirstName;
    private JLabel LabelLastName;
    private JTextField InputLastName;
    private JLabel LabelStudentID;
    private JTextField InputStudentID;
    private JPanel StudentActions;
    private JButton ButtonAddStudent;
    private JButton ButtonRemoveStudent;
    private JButton ButtonClear;
    private DefaultListModel<Student> studentData;

    public StudentGUI(){
        setContentPane(panel1);
        setSize(500, 500);
        setTitle("Student List");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        studentData = new DefaultListModel<>();
        StudentList.setModel(studentData);
    }

    public String getFirstName(){
        return InputFirstName.getText();
    }

    public String getLastName(){
        return InputLastName.getText();
    }

    public String getStudentID(){
        return InputStudentID.getText();
    }

    public Student getSelectedStudent(){
        return StudentList.getSelectedValue();
    }

    public void addStudent(Student student){
        studentData.addElement(student);
    }

    public void removeStudent(Student student){
        studentData.removeElement(student);
    }

    public void clearForm(){
        InputFirstName.setText("");
        InputLastName.setText("");
        InputStudentID.setText("");
    }

    public void setAddStudentListener(ActionListener listener){
        ButtonAddStudent.addActionListener(listener);
    }

    public void setRemoveStudentListener(ActionListener listener){
        ButtonRemoveStudent.addActionListener(listener);
    }

    public void setClearListener(ActionListener listener){
        ButtonClear.addActionListener(listener);
    }

    public void showError(String error){
        JOptionPane.showMessageDialog(null, error);
    }
}
