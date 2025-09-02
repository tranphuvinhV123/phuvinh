package edu.iuh.fit;

import java.util.Scanner;

/**
 * @description: Chạy thử chương trình quản lý danh sách môn học qua menu
 * @version: 1.0
 * @created: 31-Aug-2025
 */
public class TestCourse {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CourseList cl = new CourseList(5);
        boolean running = true;

        while (running) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Thêm môn học");
            System.out.println("2. Hiển thị tất cả môn học");
            System.out.println("3. Xóa môn học theo ID");
            System.out.println("4. Tìm môn học theo ID");
            System.out.println("5. Tìm môn học theo tên");
            System.out.println("6. Tìm môn học theo khoa");
            System.out.println("7. Sắp xếp theo tên");
            System.out.println("8. Môn học có tín chỉ cao nhất");
            System.out.println("9. Khoa có nhiều môn nhất");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    try {
                        System.out.print("Nhập mã môn: ");
                        String id = scanner.nextLine();
                        System.out.print("Tên môn học: ");
                        String title = scanner.nextLine();
                        System.out.print("Tín chỉ: ");
                        int credit = scanner.nextInt(); scanner.nextLine();
                        System.out.print("Khoa: ");
                        String dept = scanner.nextLine();
                        cl.addCourse(new Course(id, title, credit, dept));
                    } catch (Exception e) {
                        System.out.println("Lỗi: " + e.getMessage());
                    }
                    break;
                case 2:
                    System.out.printf("%-10s %-25s %-8s %-20s%n", "ID", "Tên môn", "Tín chỉ", "Khoa");
                    for (Course c : cl.getCourses()) {
                        System.out.println(c);
                    }
                    break;
                case 3:
                    System.out.print("Nhập mã môn cần xóa: ");
                    String rid = scanner.nextLine();
                    cl.removeCourse(rid);
                    break;
                case 4:
                    System.out.print("Nhập mã môn: ");
                    String sid = scanner.nextLine();
                    Course found = cl.searchCourseById(sid);
                    System.out.println(found != null ? found : "Không tìm thấy.");
                    break;
                case 5:
                    System.out.print("Từ khóa tên: ");
                    String t = scanner.nextLine();
                    for (Course c : cl.searchCourse(t)) {
                        System.out.println(c);
                    }
                    break;
                case 6:
                    System.out.print("Tên khoa: ");
                    String d = scanner.nextLine();
                    for (Course c : cl.searchCourseByDepartment(d)) {
                        System.out.println(c);
                    }
                    break;
                case 7:
                    for (Course c : cl.sortCourses()) {
                        System.out.println(c);
                    }
                    break;
                case 8:
                    for (Course c : cl.findMaxCreditCourses()) {
                        System.out.println(c);
                    }
                    break;
                case 9:
                    System.out.println("Khoa có nhiều môn nhất: " + cl.findDepartmentWithMostCourses());
                    break;
                case 0:
                    running = false;
                    System.out.println("Tạm biệt!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }

        scanner.close();
    }
}
}