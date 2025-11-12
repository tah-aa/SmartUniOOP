class Administrator extends Staff {
    public Administrator(String name, String id, String email, String phone, double salary) {
        super(name, id, email, phone, "Administrator", salary);
    }

    @Override
    public void register() {
        System.out.println(name + " registered as Administrator.");
    }

    @Override
    public void login() {
        System.out.println(name + " logged in as Administrator.");
    }

    @Override
    public String getRole() { return "Administrator"; }
}
