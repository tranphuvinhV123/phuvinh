package iuh.fit.se;

/**
 * Lớp biểu diễn hình chữ nhật.
 * 
 * @author Trần Phú Vinh
 * @version 1.0
 * @created 31-Aug-2025
 */
public class Rectangle {
    private double length;
    private double width;

  
    public Rectangle() {
        this.length = 1;
        this.width = 1;
    }

    
    public Rectangle(double length, double width) {
        if (length <= 0 || width <= 0) {
            throw new IllegalArgumentException("Chiều dài và chiều rộng phải lớn hơn 0.");
        }
        this.length = length;
        this.width = width;
    }

 
    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        if (length <= 0) {
            throw new IllegalArgumentException("Chiều dài phải lớn hơn 0.");
        }
        this.length = length;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        if (width <= 0) {
            throw new IllegalArgumentException("Chiều rộng phải lớn hơn 0.");
        }
        this.width = width;
    }

    public double getArea() {
        return length * width;
    }

    public double getPerimeter() {
        return 2 * (length + width);
    }
}
