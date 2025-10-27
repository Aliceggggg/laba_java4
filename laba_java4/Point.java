import java.util.Objects;
import java.util.Scanner;

public class Point {
    private final double x;
    private final double y;
    private final double z;

    public Point(double x, double y, double z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public Point() {
        this(0, 0, 0);
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getZ() {
        return z;
    }

    @Override
    public String toString() {
        return "{ " + x + " ; " + y + " ; " + z + "}";
    }

    public double setCoordinate(String coordinateName) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите координату " + coordinateName + ": ");
        
        while (!scanner.hasNextDouble()) {
            System.out.println("Ошибка! Введите число: ");
            scanner.nextLine(); 
        }
        
        double coordinate = scanner.nextDouble();
        scanner.nextLine(); 
        return coordinate;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null) return false;
        return Double.compare(x, ((Point) o).x) == 0 && 
        Double.compare(y, ((Point) o).y) == 0 && 
        Double.compare(z, ((Point) o).z) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(Double.valueOf(x), Double.valueOf(y), Double.valueOf(z));
    }

    @Override
    public Point clone() {
        try {
            return (Point) super.clone();
        } catch (CloneNotSupportedException l) {
            return new Point(this.x, this.y, this.z);
        }   
    }
}