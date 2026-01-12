package patterns.bridge;

public class RasterRenderer implements Renderer {

    @Override
    public String renderCircle(float radius) {
        return "Растровая отрисовка круга с радиусом " + radius;
    }

    @Override
    public String renderSquare(float side) {
        return "Растровая отрисовка квадрата со стороной " + side;
    }
}