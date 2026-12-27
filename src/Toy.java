import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Toy {
    protected String name_toy;
    protected double price;
    protected String proizvoditel;
    protected int kolvo;
    protected int man_age;

    public Toy(String name_toy, double price, String proizvoditel, int kolvo, int man_age) {
        this.price = price;
        this.name_toy = name_toy;
        this.kolvo = kolvo;
        this.man_age = man_age;
        this.proizvoditel = proizvoditel;
    }

    public String getProizvoditel() {
        return proizvoditel;
    }

    public int getKolvo() {
        return kolvo;
    }

    public int getMan_age() {
        return man_age;
    }

    public String getName_toy() {
        return name_toy;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void info() {
        System.out.printf("Игрушка: %s  Цена: %.2f рублей  Производитель: %s  " +
                        "Кол-во: %d штук  Возраст: от %d лет\n",
                name_toy, price, proizvoditel, kolvo, man_age);
    }

    public static void sort_app() {
        List<Toy> sorted = new ArrayList<>(Main.toys);
        sorted.sort(Comparator.comparingDouble(Toy::getPrice));
        sorted.forEach(Toy::info);
        System.out.println("");
        System.out.println("Введите 2 для выхода");
        int choice = Main.scanner.nextInt();
        switch (choice) {
            case 2:
                User.user();
                break;
            default:
                System.out.println("введите 2 для выхода :[");
        }
    }

    public static void sort_down() {
        List<Toy> sorted = new ArrayList<>(Main.toys);
        sorted.sort(Comparator.comparingDouble(Toy::getPrice).reversed());
        sorted.forEach(Toy::info);
        System.out.println("");
        System.out.println("Введите 2 для выхода");
        int choice = Main.scanner.nextInt();
        switch (choice) {
            case 2:
                User.user();
                break;
            default:
                System.out.println("введите 2 для выхода :[");
        }

    }
    public Toy(Scanner scanner) {
        System.out.print("введите название: ");
        this.name_toy = scanner.nextLine();
        System.out.print("Введите цену: ");
        double p = Double.parseDouble(scanner.nextLine());
        if (p < 0 || Double.isNaN(p) || Double.isInfinite(p)) 
        {
        throw new IllegalArgumentException("Цена не может быть отрицательной: " + p);
        }
        this.price = p;
        System.out.print("Введите производителя: ");
        this.proizvoditel = scanner.nextLine();
        System.out.print("Введите количество: ");
        this.kolvo = Integer.parseInt(scanner.nextLine());
        System.out.print("Введите возрастное ограничение: ");
        this.man_age = Integer.parseInt(scanner.nextLine());
    }
    public static void deletToybyIndex()
    {
        if (Main.toys.isEmpty())
        { System.out.println("Список ишрущек пуст"); return;
        }
        for (int i = 0; i < Main.toys.size(); i++) {
            System.out.println(i + "-" + Main.toys.get(i));
        }
        System.out.println("Введите индекс игрушки для удаления!");
        try {
            int index = Integer.parseInt(Main.scanner.nextLine());
            if (index >= 0 && index < Main.toys.size()) {
                Toy removed = Main.toys.remove(index);
                System.out.println("игрушка удалена " + removed);
            } else {
                System.out.println("такая игрушка под этим индексом не найдена!");
            }
        } catch (NumberFormatException e) {
            System.out.println("введите целое число");
        }
    }
    public String toString() {
        return name_toy + " роизводитель: " + proizvoditel +
                " цена: " + price + " кол-во: " + kolvo +
                " возраст: " + man_age + "+";
    }
}
