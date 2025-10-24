package praktika5.vtoroe;

public class MovableRectangle implements Movable {
    private MovablePoint topLeft;      // Верхний левый угол
    private MovablePoint bottomRight;   // Нижний правый угол

    public MovableRectangle(int x1, int y1, int x2, int y2, int speed) {
        this.topLeft = new MovablePoint(x1, y1, speed);
        this.bottomRight = new MovablePoint(x2, y2, speed);
    }

    @Override
    public void moveUp() {
        topLeft.moveUp();
        bottomRight.moveUp();
    }

    @Override
    public void moveDown() {
        topLeft.moveDown();
        bottomRight.moveDown();
    }

    @Override
    public void moveLeft() {
        topLeft.moveLeft();
        bottomRight.moveLeft();
    }

    @Override
    public void moveRight() {
        topLeft.moveRight();
        bottomRight.moveRight();
    }

    // Метод для проверки скорости обеих точек
    public boolean hasSameSpeed() {
        return topLeft.getSpeed() == bottomRight.getSpeed();
    }

    @Override
    public String toString() {
        return "MovableRectangle{" +
                "topLeft=" + topLeft +
                ", bottomRight=" + bottomRight +
                '}';
    }
}


