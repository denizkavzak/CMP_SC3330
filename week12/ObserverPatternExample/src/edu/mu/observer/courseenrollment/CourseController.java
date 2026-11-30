package edu.mu.observer.courseenrollment;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CourseController {

    private final Course model;
    private final EnrollmentView view;


    public CourseController(Course model, EnrollmentView view) {

        this.model = model;
        this.view = view;

        view.addEnrollListener(new EnrollListener());

        view.addDropListener(new DropListener());
    }


    private class EnrollListener
            implements ActionListener {

        @Override
        public void actionPerformed(
                ActionEvent e) {

            try {

                String student = view.getStudentName();

                boolean success = model.enroll(student);

                if (success) {
                    view.showMessage(student + " processed successfully");
                } else {
                    view.showMessage(student + " is already enrolled" + " or waitlisted");
                }

            } catch (IllegalArgumentException ex) {
                view.showMessage("Error: "+ ex.getMessage());
            }
        }
    }

    private class DropListener
            implements ActionListener {

        @Override
        public void actionPerformed(
                ActionEvent e) {

            String student = view.getStudentName();

            boolean success = model.drop(student);

            if (success) {
                view.showMessage(student + " dropped");
            } else {
                view.showMessage(student + " was not found");
            }
        }
    }
}
