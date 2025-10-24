package praktika5.vtoroe.tretie.chetvertoe.pyatoe;

public class MovableCircle implements Movable {
    private MovablePoint center; // Центр круга
    private int radius;          // Радиус круга

    public MovableCircle(int x, int y, int radius, int speed) {
        this.center = new MovablePoint(x, y, speed);
        this.radius = radius;
    }

    @Override
    public void moveUp() {
        center.moveUp();
    }

    @Override
    public void moveDown() {
        center.moveDown();
    }

    @Override
    public void moveLeft() {
        center.moveLeft();
    }

    @Override
    public void moveRight() {
        center.moveRight();
    }

    @Override
    public String toString() {
        return "MovableCircle{" +
                "center=" + center +
                ", radius=" + radius +
                '}';
    }
}

