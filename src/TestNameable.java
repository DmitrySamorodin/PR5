public class TestNameable {
    public static void main(String[] args) {
        Nameable[] namedObjects = {
                new Planet("Земля"),
                new Car("Toyota"),
                new Animal("Собака")
        };

        for (Nameable obj : namedObjects) {
            System.out.println(obj.getName());
        }
    }
}
