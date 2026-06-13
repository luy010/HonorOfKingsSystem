package model;

public class Admin extends Person {
    public Admin(String id, String name, String password, String role) {
        super(id, name, password, role);
    }

    @Override
    public boolean login(String inputPassword) {
        return this.getPassword().equals(inputPassword);
    }
}