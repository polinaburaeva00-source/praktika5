package praktika5.vtoroe;

// MovablePoint.java
public class MovablePoint implements Movable {
    private int x;        // Координата x
    private int y;        // Координата y
    private int speed;    // Скорость

    public MovablePoint(int x, int y, int speed) {
        this.x = x;
        this.y = y;
        this.speed = speed;
    }

    public int getSpeed() {
        return speed;
    }

    @Override
    public void moveUp() {
        y += speed;
    }

    @Override
    public void moveDown() {
        y -= speed;
    }

    @Override
    public void moveLeft() {
        x -= speed;
    }

    @Override
    public void moveRight() {
        x += speed;
    }

    @Override
    public String toString() {
        return "MovablePoint{" + "x=" + x + ", y=" + y + ", speed=" + speed + '}';
    }
}

