public class Admin {
    public static void admin() {
        while (true) {
            System.out.println("Вы зашли как администратор!");
            System.out.println("Текущий список:");
            for (int i = 0; i < Main.toys.size(); i++) {
                System.out.println(i + "-" + Main.toys.get(i));
            }
            System.out.println("1 добавить игрушку");
            System.out.println("2 удалить игрушку");
            System.out.println("3 удалить пользователя");
            System.out.println("4 просмотр игрушек");
            System.out.println("5 выход");
            int choice = Main.scanner.nextInt();
            Main.scanner.nextLine();
            switch (choice)
            {
                case 1 : try {
                    Main.toys.add(new Toy(Main.scanner));
                    System.out.println("игрушка добавлена под индексом " + (Main.toys.size() - 1));
                    TextBoxSaves.saveToys(Main.toys);
                } catch (NumberFormatException e) {
                    System.out.println("Ошибка ввода! Игрушка не создана!");
                }; break;
                case 2 : Toy.deletToybyIndex();
                TextBoxSaves.saveToys(Main.toys);
                    break;
                case 3: System.out.println("Cписок пользователей| "+Infosys.users.keySet());
                System.out.println("введите имя пользователя для его полного удаления");
                String userGOdelete = Main.scanner.nextLine();
                if(!Infosys.users.containsKey(userGOdelete))
                {
                    System.out.println("Пользователь не найден!");
                }else if(Infosys.users.get(userGOdelete).isAdmin())
                {
                 System.out.println("нельзя удалить администратора!!!");
                }
                else {
                    Infosys.users.remove(userGOdelete);
                    System.out.println("пользователь под ником "+userGOdelete+" удален");

                }
                TextBoxSaves.saveUsers(Infosys.users);
                break;
                case 4 : if (Main.toys.isEmpty())
                { System.out.println("Список игрушек пуст"); break;
                }
                    for (int i = 0; i < Main.toys.size(); i++) {
                        System.out.println(i + "-" + Main.toys.get(i));
                    }break;
                case 5 : return;
                default: System.out.println(" введите нужные значения");

            }


            }
        }
    }
