package Week1ws;

public class ex12 {

    static class Rectangle {
        double width;
        double height;

        Rectangle(double width, double height) {
            this.width = width;
            this.height = height;
        }

        @Override
        public String toString() {
            return "Rectangle Width: " + width +
                   ", Height: " + height;
        }
    }

    public static void main(String[] args) {
        Rectangle rectangle = new Rectangle(10, 5);

        System.out.println(rectangle);
    }
}