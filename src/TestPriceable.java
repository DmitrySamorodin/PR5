public class TestPriceable {
    public static void main(String[] args) {
        Priceable[] pricedItems = {
                new Product("Ноутбук", 50000),
                new Product("Телефон", 25000),
                new Service("Ремонт", 2000, 3),
                new Service("Консультация", 1500, 2)
        };

        double total = 0;
        for (Priceable item : pricedItems) {
            System.out.println(item);
            total += item.getPrice();
        }

        System.out.println("Общая стоимость: " + total + " руб.");
    }
}