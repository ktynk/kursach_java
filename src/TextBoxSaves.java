import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;

    public class TextBoxSaves {
        private static final String USERSFILE = "passwordskey.txt";
        private static final String TOYSFILE = "toys.txt";
        public static void saveUsers(Map<String, User> users) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(USERSFILE))) {
                for (User user : users.values()) {
                    writer.write(user.getName() + ":" + user.getHashpassword() + ":" + user.isAdmin());
                    writer.newLine();
                }
            } catch (IOException e) {
                System.out.println("ошибка сохраниния пользователей " + e.getMessage());
            }
        }

        public static void loadUsers(Map<String, User> users) {
            File file = new File(USERSFILE);
            if (!file.exists()) return; // Если файла нет, ничего не делаем

            try (BufferedReader reader = new BufferedReader(new FileReader(USERSFILE))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] parts = line.split(":");
                    if (parts.length == 3) {
                        String name = parts[0];
                        String hash = parts[1];
                        boolean isAdmin = Boolean.parseBoolean(parts[2]);
                        // Используем ваш метод fromFile
                        users.put(name, User.fromFile(name, hash, isAdmin));
                    }
                }
            } catch (IOException e) {
                System.out.println("Ошибка загрузки пользователей: " + e.getMessage());
            }
        }

        public static void saveToys(ArrayList<Toy> toys) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(TOYSFILE))) {
                for (Toy toy : toys) {
                    writer.write(toy.getName_toy() + ";" + toy.getPrice() + ";" +
                            toy.getProizvoditel() + ";" + toy.getKolvo() + ";" + toy.getMan_age());
                    writer.newLine();
                }
            } catch (IOException e) {
                System.out.println("Ошибка сохранения игрушек: " + e.getMessage());
            }
        }

        public static void loadToys(ArrayList<Toy> toys) {
            File file = new File(TOYSFILE);
            if (!file.exists()) return;

            try (BufferedReader reader = new BufferedReader(new FileReader(TOYSFILE))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] parts = line.split(";");
                    if (parts.length == 5) {
                        String name = parts[0];
                        double price = Double.parseDouble(parts[1]);
                        String proizvoditel = parts[2];
                        int kolvo = Integer.parseInt(parts[3]);
                        int age = Integer.parseInt(parts[4]);
                        toys.add(new Toy(name, price, proizvoditel, kolvo, age));
                    }
                }
            } catch (IOException e)
            {
                System.out.println("Ошибки загрузки игрушек: "+e.getMessage());
            }
        }
    }


