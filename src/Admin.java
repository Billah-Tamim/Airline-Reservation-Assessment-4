/**
 * Simple administrator class that extends User.
 */
class Admin extends User {

    public Admin(int id, String name) {
        super(id, name);
    }

    @Override
    public void display() {
        System.out.println("Admin ID: " + id + ", Name: " + name);
    }
}
