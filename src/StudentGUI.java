import javax.lang.model.element.Element;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StudentGUI extends JFrame {
    private JPanel panel1;
    private JList<String> StudentList;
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

    public StudentGUI(){
        setContentPane(panel1);
        setSize(500, 500);
        setTitle("Student List");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        DefaultListModel<String> studentListData = new DefaultListModel<>();

        ButtonAddStudent.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String firstName = InputFirstName.getText();
                String lastName = InputLastName.getText();
                String studentID = InputStudentID.getText();

                if(firstName.isBlank() || lastName.isBlank() || studentID.isBlank()){
                    return;
                }

                String element = String.format("%s %s (%s)", firstName, lastName, studentID);
                studentListData.addElement(element);
                StudentList.setModel(studentListData);

                InputFirstName.setText("");
                InputLastName.setText("");
                InputStudentID.setText("");

                InputFirstName.grabFocus();
            }
        });
        ButtonRemoveStudent.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int studentIndex = StudentList.getSelectedIndex();

                if(studentIndex < 0){ // try to do negative checks like this so there is less nested loops
                    return;
                }

                studentListData.remove(studentIndex);
                StudentList.setModel(studentListData); // reloading the list after removing something
            }
        });
    }
}
