import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
    File passwordFile = new File("passwords.key");
    BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    static ArrayList<Toy> toys = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);
    String name = "";
    String password = "";

    public static void main(String[] args) {
        TextBoxSaves.loadUsers(Infosys.users);
        TextBoxSaves.loadToys(toys);
        if (Infosys.users.isEmpty()) {
            Infosys.allAdmin();
        }
        if (toys.isEmpty()) {
            toys.add(new Toy("z", 120., "gelvest", 12, 0));
            toys.add(new Toy("x", 103., "gorizont", 12, 6));
            toys.add(new Toy("c", 92., "melaz", 12, 12));
            TextBoxSaves.saveToys(toys);
        }
        Infosys.menuprint();
        while (scanner.hasNext()) {
            try {
                int choice = scanner.nextInt();
                scanner.nextLine();
                if (choice == 0) {
                    TextBoxSaves.saveUsers(Infosys.users);
                    TextBoxSaves.saveToys(toys);
                    System.out.println("Данные сохранены!");
                    break;
                } else {
                    Infosys.menuchoice(choice);
                }
            }
                catch(InputMismatchException e)
                {
                    System.out.println("не целое число '^'");
                    scanner.nextLine();
                }
            }
        }
        public static void menu_toys(){
        System.out.print("введите возрост ребёнка: ");
        int age = scanner.nextInt();
        System.out.println("подходящие игрушки для возраста " + age + " лет:");
        boolean found = false;
        for (Toy t : toys) {
            if (t.getMan_age() <= age) {
                t.info();
                found = true;
            }
        }
        if (!found) {
            System.out.println("игрушек для такого возраста нет!");
        }
        System.out.println("---------------------------");
        System.out.println("а заказать можно по нашему телефону +2231343223432423");
        System.out.println(" ");
        System.out.println("Введите 1 для выхода в меню");
        System.out.println("Введите 2 чтобы полностью выйти");
        System.out.println("Введите 3 чтобы отсортировать по цене(возрастанию) ");
        System.out.println("Введите 4 чтобы отсортировать по цене(убыванию)");
            int choice = scanner.nextInt();
        switch (choice)
        {
            case 1 : User.user(); break;
            case 2 : Infosys.menuprint(); break;
            case 3 : Toy.sort_app();break;
            case 4 : Toy.sort_down();break;
            default: System.out.println("ещё раз");
        }

    }
}
