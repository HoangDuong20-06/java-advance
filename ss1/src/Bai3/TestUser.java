package Bai3;

public class TestUser {
    public static void main(String[] args) {

        User u = new User();

        try {
            u.setAge(-5);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Chương trình tiếp tục chạy");
    }
}
