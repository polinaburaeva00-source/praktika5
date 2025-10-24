package praktika5;

public class Main {
    public static void main(String[] args) {
        Movable point = new MovablePoint(0, 0);
        point.moveUp();
        point.moveRight();
        System.out.println(point); // Вывод: MovablePoint{x=1, y=1}

        Movable circle = new MovableCircle(0, 0, 5);
        circle.moveDown();
        circle.moveLeft();
        System.out.println(circle); // Вывод: MovableCircle{center=MovablePoint{x=-1, y=-1}, radius=5}
    }
}


