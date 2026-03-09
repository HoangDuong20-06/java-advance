package Bai3;

class User implements Authenticatable {

    private String password;

    public User(String password) {
        this.password = password;
    }

    public String getPassword() {
        return password;
    }
}
