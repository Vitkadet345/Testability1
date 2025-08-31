public class Main {
    public Main() {
    }

    public static void main(String[] args) {
        BonusMilesService service = new BonusMilesService();
        int price = 10000;
        int miles = service.calculate(price);
        System.out.println("Мили" + miles);
        System.out.println();
        System.out.println("Мили тест 1: " + service.calculate(15000));
        System.out.println();
        System.out.println("Мили тест 1: " + service.calculate(13220));
    }
}