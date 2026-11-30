package edu.mu.observer.courseenrollment;

import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class WaitlistView
        extends JFrame
        implements CourseObserver {

    private static final long serialVersionUID = 1L;

    private JTextArea waitlistArea;

    public WaitlistView() {

        setTitle("Course Waitlist");

        setSize(300, 300);

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE);

        setLayout(null);


        waitlistArea =
                new JTextArea();

        waitlistArea.setEditable(false);

        JScrollPane scrollPane =
                new JScrollPane(
                        waitlistArea);

        scrollPane.setBounds(
                20, 20, 240, 200);

        add(scrollPane);
    }


    @Override
    public void courseChanged(
            Course course) {

        waitlistArea.setText("");

        for (String student :
                course.getWaitlist()) {

            waitlistArea.append(
                    student + "\n");
        }
    }
}
