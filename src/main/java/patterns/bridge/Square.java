package patterns.bridge;

public class Square extends Shape {
    private final float side;

    public Square(Renderer renderer, float side) {
        super(renderer);
        this.side = side;
    }

    @Override
    public String draw() {
        return renderer.renderSquare(side);
    }
}