package iuh.fit.se;

import java.util.Scanner;

/**
 * Chương trình kiểm thử lớp Rectangle.
 * Người dùng nhập chiều dài và chiều rộng, sau đó hiển thị diện tích và chu vi.
 * 
 * @author Trần Phú Vinh
 * @version 1.0
 * @created 31-Aug-2025
 */
public class TestRectangle {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try {
            System.out.println("=== Nhập thông tin hình chữ nhật ===");

            System.out.print("Chiều dài: ");
            double dai = Double.parseDouble(input.nextLine());

            System.out.print("Chiều rộng: ");
            double rong = Double.parseDouble(input.nextLine());

            Rectangle hcn = new Rectangle(dai, rong);

            System.out.println("\n--- Kết quả ---");
            System.out.println("Chiều dài: " + hcn.getLength());
            System.out.println("Chiều rộng: " + hcn.getWidth());
            System.out.println("Diện tích : " + hcn.getArea());
            System.out.println("Chu vi    : " + hcn.getPerimeter());

        } catch (NumberFormatException e) {
            System.out.println("Lỗi: Bạn phải nhập số hợp lệ.");
        } catch (IllegalArgumentException e) {
            System.out.println("Lỗi: " + e.getMessage());
        } finally {
            input.close();
        }
    }
}
