package edu.mu.observer.courseenrollment;

import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class EnrollmentView
        extends JFrame
        implements CourseObserver {

    private static final long serialVersionUID = 1L;

    private JTextField studentField;

    private JButton enrollButton;
    private JButton dropButton;

    private JLabel seatsLabel;
    private JLabel messageLabel;

    private JTextArea enrolledArea;

    public EnrollmentView() {

        setTitle("Course Enrollment");

        setSize(500, 420);

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE);

        setLayout(null);


        JLabel studentLabel =
                new JLabel("Student:");

        studentLabel.setBounds(
                20, 30, 80, 25);

        add(studentLabel);


        studentField =
                new JTextField();

        studentField.setBounds(
                100, 30, 180, 25);

        add(studentField);


        enrollButton =
                new JButton("Enroll");

        enrollButton.setBounds(
                300, 30, 80, 25);

        add(enrollButton);


        dropButton =
                new JButton("Drop");

        dropButton.setBounds(
                390, 30, 70, 25);

        add(dropButton);


        seatsLabel =
                new JLabel(
                        "Available seats:");

        seatsLabel.setBounds(
                20, 80, 300, 25);

        add(seatsLabel);


        messageLabel =
                new JLabel("");

        messageLabel.setBounds(
                20, 110, 400, 25);

        add(messageLabel);


        JLabel enrolledLabel =
                new JLabel(
                        "Enrolled Students:");

        enrolledLabel.setBounds(
                20, 150, 150, 25);

        add(enrolledLabel);


        enrolledArea =
                new JTextArea();

        enrolledArea.setEditable(false);

        JScrollPane scrollPane =
                new JScrollPane(
                        enrolledArea);

        scrollPane.setBounds(
                20, 180, 430, 150);

        add(scrollPane);
    }


    public String getStudentName() {

        return studentField.getText();
    }


    public void addEnrollListener(
            ActionListener listener) {

        enrollButton.addActionListener(
                listener);
    }


    public void addDropListener(
            ActionListener listener) {

        dropButton.addActionListener(
                listener);
    }


    public void showMessage(
            String message) {

        messageLabel.setText(message);
    }


    @Override
    public void courseChanged(
            Course course) {

        seatsLabel.setText(
                "Available seats: "
                + course.getAvailableSeats());

        enrolledArea.setText("");

        for (String student :
                course.getEnrolledStudents()) {

            enrolledArea.append(
                    student + "\n");
        }
    }
}
