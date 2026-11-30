package edu.mu.observer.courseenrollment;

public interface Subject {
    void registerObserver(CourseObserver observer);

    void removeObserver(CourseObserver observer);

    void notifyObservers();
}
