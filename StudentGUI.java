import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

class Student {
    String name;
    int roll;
    String grade;

    public Student(String name, int roll, String grade) {
        this.name = name;
        this.roll = roll;
        this.grade = grade;
    }

    public String toString() {
        return "Roll: " + roll + ", Name: " + name + ", Grade: " + grade;
    }
}

public class StudentGUI extends JFrame implements ActionListener {

    JTextField nameField, rollField, gradeField;
    JTextArea displayArea;
    JButton addBtn, deleteBtn, searchBtn, displayBtn;

    ArrayList<Student> students = new ArrayList<>();

    public StudentGUI() {
        setTitle("Student Management System");
        setSize(500, 500);
        setLayout(new FlowLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        add(new JLabel("Name:"));
        nameField = new JTextField(15);
        add(nameField);

        add(new JLabel("Roll No:"));
        rollField = new JTextField(15);
        add(rollField);

        add(new JLabel("Grade:"));
        gradeField = new JTextField(15);
        add(gradeField);

        addBtn = new JButton("Add");
        deleteBtn = new JButton("Delete");
        searchBtn = new JButton("Search");
        displayBtn = new JButton("Display All");

        add(addBtn);
        add(deleteBtn);
        add(searchBtn);
        add(displayBtn);

        displayArea = new JTextArea(15, 40);
        displayArea.setEditable(false);
        add(new JScrollPane(displayArea));

        addBtn.addActionListener(this);
        deleteBtn.addActionListener(this);
        searchBtn.addActionListener(this);
        displayBtn.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        String name = nameField.getText();
        String rollText = rollField.getText();
        String grade = gradeField.getText();

        if (rollText.isEmpty() || name.isEmpty() || grade.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required!");
            return;
        }

        int roll;
        try {
            roll = Integer.parseInt(rollText);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Roll must be a number!");
            return;
        }

        if (e.getSource() == addBtn) {
            students.add(new Student(name, roll, grade));
            JOptionPane.showMessageDialog(this, "Student Added!");
        }

        else if (e.getSource() == deleteBtn) {
            students.removeIf(s -> s.roll == roll);
            JOptionPane.showMessageDialog(this, "Student Deleted!");
        }

        else if (e.getSource() == searchBtn) {
            for (Student s : students) {
                if (s.roll == roll) {
                    displayArea.setText("Found:\n" + s);
                    return;
                }
            }
            displayArea.setText("Student not found!");
        }

        else if (e.getSource() == displayBtn) {
            displayArea.setText("");
            for (Student s : students) {
                displayArea.append(s + "\n");
            }
        }

        nameField.setText("");
        rollField.setText("");
        gradeField.setText("");
    }

    public static void main(String[] args) {
        new StudentGUI();
    }
}