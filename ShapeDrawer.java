class InvalidDimensionException extends Exception {
    public InvalidDimensionException(String message) {
        super(message);
    }
}

abstract class ShapeDraw {
    public abstract void draw();
}

class CircleDraw extends ShapeDraw {
    private double radius;

    public CircleDraw(double radius) throws InvalidDimensionException {
        if (radius <= 0) throw new InvalidDimensionException("Radius must be positive!");
        this.radius = radius;
    }

    public void draw() {
        System.out.println("Drawing a Circle with radius: " + radius);
    }
}

class SquareDraw extends ShapeDraw {
    private double side;

    public SquareDraw(double side) throws InvalidDimensionException {
        if (side <= 0) throw new InvalidDimensionException("Side must be positive!");
        this.side = side;
    }

    public void draw() {
        System.out.println("Drawing a Square with side: " + side);
    }
}

class TriangleDraw extends ShapeDraw {
    private double base, height;

    public TriangleDraw(double base, double height) throws InvalidDimensionException {
        if (base <= 0 || height <= 0) throw new InvalidDimensionException("Base and height must be positive!");
        this.base = base;
        this.height = height;
    }

    public void draw() {
        System.out.println("Drawing a Triangle with base: " + base + " and height: " + height);
    }
}

public class ShapeDrawer {
    public static void main(String[] args) {
        try {
            ShapeDraw[] shapes = {
                    new CircleDraw(5),
                    new SquareDraw(4),
                    new TriangleDraw(3, 6)
            };

            for (ShapeDraw s : shapes) {
                s.draw();
            }
        } catch (InvalidDimensionException e) {
            System.out.println(e.getMessage());
        }
    }
}

