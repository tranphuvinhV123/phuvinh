package edu.iuh.fit;

import java.util.Arrays;

/**
 * @description: Danh sách các môn học và các thao tác quản lý
 * @version: 1.0
 * @created: 31-Aug-2025
 */
public class CourseList {
    private Course[] courses;
    private int size;

    public CourseList(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Kích thước ban đầu phải > 0.");
        }
        courses = new Course[capacity];
        size = 0;
    }

    public boolean addCourse(Course c) {
        if (exists(c)) {
            System.out.println("Môn học đã tồn tại!");
            return false;
        }
        if (size == courses.length) {
            courses = Arrays.copyOf(courses, courses.length * 2);
        }
        courses[size++] = c;
        return true;
    }

    public boolean exists(Course c) {
        return searchCourseById(c.getId()) != null;
    }

    public Course[] getCourses() {
        return Arrays.copyOf(courses, size);
    }

    public boolean removeCourse(String id) {
        for (int i = 0; i < size; i++) {
            if (courses[i].getId().equalsIgnoreCase(id)) {
                for (int j = i; j < size - 1; j++) {
                    courses[j] = courses[j + 1];
                }
                courses[--size] = null;
                return true;
            }
        }
        System.out.println("Không tìm thấy môn học để xóa.");
        return false;
    }

    public Course searchCourseById(String id) {
        for (int i = 0; i < size; i++) {
            if (courses[i].getId().equalsIgnoreCase(id)) {
                return courses[i];
            }
        }
        return null;
    }

    public Course[] searchCourse(String title) {
        return Arrays.stream(courses, 0, size)
            .filter(c -> c.getTitle().toLowerCase().contains(title.toLowerCase()))
            .toArray(Course[]::new);
    }

    public Course[] searchCourseByDepartment(String dept) {
        return Arrays.stream(courses, 0, size)
            .filter(c -> c.getDepartment().equalsIgnoreCase(dept))
            .toArray(Course[]::new);
    }

    public Course[] sortCourses() {
        Course[] sorted = Arrays.copyOf(courses, size);
        Arrays.sort(sorted, (c1, c2) -> c1.getTitle().compareToIgnoreCase(c2.getTitle()));
        return sorted;
    }

    public Course[] findMaxCreditCourses() {
        int max = Arrays.stream(courses, 0, size)
            .mapToInt(Course::getCredit)
            .max()
            .orElse(-1);
        return Arrays.stream(courses, 0, size)
            .filter(c -> c.getCredit() == max)
            .toArray(Course[]::new);
    }

    public String findDepartmentWithMostCourses() {
        return Arrays.stream(courses, 0, size)
            .map(Course::getDepartment)
            .distinct()
            .max((d1, d2) -> Long.compare(
                Arrays.stream(courses, 0, size).filter(c -> c.getDepartment().equalsIgnoreCase(d1)).count(),
                Arrays.stream(courses, 0, size).filter(c -> c.getDepartment().equalsIgnoreCase(d2)).count()
            ))
            .orElse(null);
    }
}
