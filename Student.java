package com.rikkeiedu.management;
public class Student {

    // Hằng số tên trường (final + static)
    public static final String SCHOOL_NAME = "Rikkei Education";

    // Biến static dùng để auto-increment ID
    private static int AUTO_ID = 1;

    private int id;
    private String fullName;
    private double score;
    private String className;

    // Constructor: ID tự tăng
    public Student(String fullName, double score, String className) {
        this.id = AUTO_ID++;
        this.fullName = fullName;
        this.score = score;
        this.className = className;
    }

    public double getScore() {
        return score;
    }

    @Override
    public String toString() {
        return "Student[id=" + id +
                ", name=" + fullName +
                ", score=" + score +
                ", class=" + className + "]";
    }
}

