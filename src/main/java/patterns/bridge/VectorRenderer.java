package patterns.bridge;

public class VectorRenderer implements Renderer {

    @Override
    public String renderCircle(float radius) {
        return "Векторная отрисовка круга с радиусом " + radius;
    }

    @Override
    public String renderSquare(float side) {
        return "Векторная отрисовка квадрата со стороной " + side;
    }
}