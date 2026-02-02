package com.rikkeiedu.management;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== " + Student.SCHOOL_NAME + " =====");
            System.out.println("1. Them moi hoc sinh");
            System.out.println("2. Hien thi danh sach");
            System.out.println("3. Tinh diem trung binh");
            System.out.println("0. Thoat");
            System.out.print("Chon: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("Nhap ho ten: ");
                    String name = sc.nextLine();

                    System.out.print("Nhap diem: ");
                    double score = Double.parseDouble(sc.nextLine());

                    System.out.print("Nhap ten lop: ");
                    String className = sc.nextLine();

                    Student s = new Student(name, score, className);
                    StudentManager.addStudent(s);

                    System.out.println("Da them hoc sinh!");
                    break;

                case 2:
                    System.out.println("\nDanh sach hoc sinh:");
                    StudentManager.showAll();
                    break;

                case 3:
                    double avg = StudentManager.averageScore();
                    System.out.println("Diem trung binh ca lop: " + avg);
                    break;

                case 0:
                    System.out.println("Tam biet!");
                    return;

                default:
                    System.out.println("Lua chon khong hop le!");
            }
        }
    }
}
