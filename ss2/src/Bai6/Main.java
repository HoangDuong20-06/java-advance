package Bai6;

public class Main {

    public static void main(String[] args) {

        UserProcessor processor = UserUtils::convertToUpperCase;

        User user = new User("duong");

        System.out.println(processor.process(user));

    }
}
