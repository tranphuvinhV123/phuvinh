package edu.iuh.fit;

/**
 * @description: Class đại diện cho một môn học
 * @version: 1.0
 * @created: 31-Aug-2025
 */
public class Course {
    private String id;
    private String title;
    private int credit;
    private String department;

    public Course() {}

    public Course(String id, String title, int credit, String department) {
        setId(id);
        setTitle(title);
        setCredit(credit);
        this.department = department;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id == null || id.length() < 3 || !id.matches("[A-Za-z0-9]+")) {
            throw new IllegalArgumentException("ID phải có ít nhất 3 ký tự chữ/số.");
        }
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Tên môn học không được rỗng.");
        }
        this.title = title.trim();
    }

    public int getCredit() {
        return credit;
    }

    public void setCredit(int credit) {
        if (credit <= 0) {
            throw new IllegalArgumentException("Tín chỉ phải lớn hơn 0.");
        }
        this.credit = credit;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public String toString() {
        return String.format("%-10s %-25s %-8d %-20s", id, title, credit, department);
    }
}
