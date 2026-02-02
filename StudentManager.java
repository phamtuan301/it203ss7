package com.rikkeiedu.management;

import java.util.ArrayList;

public class StudentManager {

    // Danh sách dùng chung
    public static ArrayList<Student> students = new ArrayList<>();

    // Thêm học sinh
    public static void addStudent(Student s) {
        students.add(s);
    }

    // Hiển thị danh sách
    public static void showAll() {
        if (students.isEmpty()) {
            System.out.println("Danh sach rong!");
            return;
        }

        int i = 1;
        for (Student s : students) {
            System.out.println(i + ". " + s);
            i++;
        }
    }

    // Tính điểm trung bình
    public static double averageScore() {
        if (students.isEmpty()) return 0;

        double sum = 0;
        for (Student s : students) {
            sum += s.getScore();
        }
        return sum / students.size();
    }
}
