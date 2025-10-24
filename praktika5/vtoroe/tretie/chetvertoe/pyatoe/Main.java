package praktika5.vtoroe.tretie.chetvertoe.pyatoe;

public class Main {
    public static void main(String[] args) {
        MovablePoint point = new MovablePoint(0, 0, 5);
        point.moveUp();
        point.moveRight();
        System.out.println(point); // Показывает перемещение точки

        MovableCircle circle = new MovableCircle(0, 0, 10, 5);
        circle.moveDown();
        circle.moveLeft();
        System.out.println(circle); // Показывает перемещение круга
    }
}

