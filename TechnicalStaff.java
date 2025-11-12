public class TechnicalStaff extends Staff {
    public TechnicalStaff(String name, String id, String email, String phone, double salary) {
        super(name, id, email, phone, "Technical Staff", salary);
    }

    @Override
    public void register() {
        System.out.println(name + " registered as Technical Staff.");
    }

    @Override
    public void login() {
        System.out.println(name + " logged in as Technical Staff.");
    }

    @Override
    public String getRole() { return "Technical Staff"; }
}
