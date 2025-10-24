package praktika5.vtoroe;

public class Main {
    public static void main(String[] args) {
        // Создаем прямоугольник с указанием координат и скорости
        MovableRectangle rectangle = new MovableRectangle(0, 0, 10, 10, 5);
        rectangle.moveUp();  // Перемещаем прямоугольник вверх
        System.out.println(rectangle); // Выводим текущее состояние прямоугольника

        // Проверяем скорость
        if (rectangle.hasSameSpeed()) {
            System.out.println("Точки имеют одинаковую скорость.");
        } else {
            System.out.println("Точки имеют разные скорости.");
        }
    }
}


