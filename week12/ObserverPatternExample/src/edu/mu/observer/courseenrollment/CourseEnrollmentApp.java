package edu.mu.observer.courseenrollment;

import java.awt.EventQueue;

public class CourseEnrollmentApp {

    public static void main(String[] args) {

        EventQueue.invokeLater(
                new Runnable() {

            @Override
            public void run() {

                Course course = new Course("CMP_SC 3330", 3);

                EnrollmentView enrollmentView = new EnrollmentView();

                WaitlistView waitlistView = new WaitlistView();

                course.addObserver(enrollmentView);
                course.addObserver(waitlistView);

                new CourseController(course, enrollmentView);

                enrollmentView.setVisible(true);
                waitlistView.setVisible(true);
            }
        });
    }
}
