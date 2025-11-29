
public class TestMovable {
    public static void main(String[] args) {

        MovablePoint point = new MovablePoint(0, 0, 2, 3);
        System.out.println("Начальное положение точки: " + point);


        point.moveRight();
        point.moveUp();
        System.out.println("После движения: " + point);


        MovableCircle circle = new MovableCircle(10, 10, 1, 1, 5);
        System.out.println("\nНачальное положение круга: " + circle);


        circle.moveLeft();
        circle.moveDown();
        System.out.println("После движения: " + circle);


        System.out.println("\nПолиморфизм");
        Movable[] movables = {point, circle};

        for (Movable movable : movables) {
            System.out.println("Двигаем объект: " + movable.getClass().getSimpleName());
            movable.moveRight();
            movable.moveUp();
            System.out.println("Результат: " + movable);
        }
    }
}