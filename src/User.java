public class User {
    private String hashpassword;
    private String name;
    private boolean isAdmin;
    public User(String name,String saveTextNoHashPassword, boolean isAdmin, boolean isHashed)
    {
        this.name = name;
        if(isHashed)
        {
            this.hashpassword=saveTextNoHashPassword;
        }
        else
        {
            this.hashpassword = PasswordHash.hash(saveTextNoHashPassword);
        }
        this.isAdmin = isAdmin;
    }
    public User(String name,String rawpassword)
    {
        this.name = name;
        this.hashpassword=PasswordHash.hash(rawpassword);
        this.isAdmin = false;
    }
    public User(String name,String rawpassword,boolean isAdmin)
    {
        this.name = name;
        this.hashpassword=PasswordHash.hash(rawpassword);
        this.isAdmin = isAdmin;
    }
    public static User fromFile(String name, String saveTextNoHashPassword, boolean isAdmin)
    {
        return new User(name,saveTextNoHashPassword,isAdmin,true);
    }
    public String getName(){return name;}
    public String getHashpassword(){return hashpassword;}
    public boolean isAdmin(){return isAdmin;}
    public boolean checkpassword(String rawpassword)
    {
        return PasswordHash.check(rawpassword,this.hashpassword);
    }

    public static void user() {
        System.out.println("-Вы вошли как пользователь!-");
        System.out.println(" ");
        System.out.println(" просмотр ассортимента игрушек(1)");
        System.out.println(" Выход из аккаунта(2)");
        int choice = Main.scanner.nextInt();
        switch (choice)
        {
            case 1: Main.menu_toys(); break;
            case 2: Infosys.menuprint(); break;
            default: System.out.println("введите нужные цифры 1 или 2");
        }
    }

}
