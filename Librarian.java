public class Librarian extends Staff {
    public Librarian(String name, String id, String email, String phone, double salary) {
        super(name, id, email, phone, "Librarian", salary);
    }

    @Override
    public void register() {
        System.out.println(name + " registered as Librarian.");
    }

    @Override
    public void login() {
        System.out.println(name + " logged in as Librarian.");
    }

    @Override
    public String getRole() { return "Librarian"; }
}
