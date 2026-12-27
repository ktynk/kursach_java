import java.util.HashMap;

public class Infosys {
    static HashMap<String,User> users = new HashMap<>();
    public static void allAdmin(){
        users.put("admin1",new User("admin1","1",true));
        users.put("admin2",new User("admin2","ktynk2",true));
        users.put("admin3",new User("admin3","ktynk3",true));
    }
    public static  void menuprint(){
        System.out.println("    Добро пожаловать!");
        System.out.println("Зарегестрируйтесь придумав имя и пароль(1) или войдите,если вы уже регистрировались(2), (0) == выход с сохранением");
        System.out.println("введите 1 или 2");
    }
    public static void create()
    {
        System.out.println("придумайте ник");
        String name = Main.scanner.nextLine();
        if(users.containsKey(name))
        {
            System.out.println("Это имя уже занято!");
            menuprint();
            return;
        }
        System.out.println("придумайте пароль");
        String password = Main.scanner.nextLine();
        User newUser = new User(name,password);
        users.put(name,newUser);
        TextBoxSaves.saveUsers(users);
        System.out.println(" Регистрация выполнена! ");
        User.user();
    }
    public static void verification()
    {
        System.out.println("введиите имя");
        String name = Main.scanner.nextLine();
        System.out.println("введите пароль");
        String password = Main.scanner.nextLine();
        User searchUser = users.get(name);
        if (searchUser != null && searchUser.checkpassword(password)) {
            if (searchUser.isAdmin()) {
                Admin.admin();
                menuprint();
            } else {
                System.out.println("вы вошли поздравляем");
                User.user();
            }
        }
        else
        {
            System.out.println("проверте логин или пароль! ;(");
            System.out.println("-------------------------------");
            menuprint();
        }

    }
    public static void menuchoice(int nummenu)
    {
        switch (nummenu)
        {
            case 1 : create(); break;
            case 2 : verification(); break;
            default: System.out.println("введите число 1 - 2 или 0 для выхода");
        }
    }
}
