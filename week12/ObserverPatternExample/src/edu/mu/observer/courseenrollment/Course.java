package edu.mu.observer.courseenrollment;

import java.util.ArrayList;
import java.util.List;

public class Course { // Subject

    private final String courseCode;
    private final int capacity;

    private final List<String> enrolledStudents;
    private final List<String> waitlist;

    private final List<CourseObserver> observers;

    public Course(String courseCode, int capacity) {

        if (courseCode == null || courseCode.isBlank()) {
            throw new IllegalArgumentException(
                    "Course code cannot be blank");
        }

        if (capacity <= 0) {
            throw new IllegalArgumentException(
                    "Capacity must be positive");
        }

        this.courseCode = courseCode;
        this.capacity = capacity;

        enrolledStudents = new ArrayList<>();
        waitlist = new ArrayList<>();
        observers = new ArrayList<>();
    }

    public void addObserver(CourseObserver observer) {
        observers.add(observer);
    }


    public void removeObserver(CourseObserver observer) {
        observers.remove(observer);
    }

    public boolean enroll(String studentName) {

        if (studentName == null || studentName.isBlank()) {
            throw new IllegalArgumentException(
                    "Student name cannot be blank");
        }

        if (enrolledStudents.contains(studentName) || waitlist.contains(studentName)) {
            return false;
        }

        if (enrolledStudents.size() < capacity) {
            enrolledStudents.add(studentName);
        } else {
            waitlist.add(studentName);
        }

        notifyObservers();

        return true;
    }


    public boolean drop(String studentName) {

        boolean removed = enrolledStudents.remove(studentName);

        if (!removed) {
            removed = waitlist.remove(studentName);
        }

        if (!removed) {
            return false;
        }

        if (enrolledStudents.size() < capacity && !waitlist.isEmpty()) {

            String nextStudent = waitlist.remove(0);

            enrolledStudents.add(nextStudent);
        }

        notifyObservers();

        return true;
    }

    private void notifyObservers() {
        for (CourseObserver observer : observers) {
            observer.courseChanged(this);
        }
    }

    public String getCourseCode() {
        return courseCode;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getAvailableSeats() {

        return capacity - enrolledStudents.size();
    }


    public List<String> getEnrolledStudents() {
        return new ArrayList<>(enrolledStudents);
    }

    public List<String> getWaitlist() {
        return new ArrayList<>(waitlist);
    }
}
