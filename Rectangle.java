public class Rectangle {

    private int width;
    private int length;
    private int area;
    private int perimeter;

    // Setter
    public void setWidth(int width) {
        this.width = width;
        calculate();
    }

    public void setLength(int length) {
        this.length = length;
        calculate();
    }

    // Getter
    public int getWidth() {
        return width;
    }

    public int getLength() {
        return length;
    }

    public int getArea() {
        return area;
    }

    public int getPerimeter() {
        return perimeter;
    }


    private void calculate() {
        area = length * width;
        perimeter = (length * 2) + (width * 2);
    }
}