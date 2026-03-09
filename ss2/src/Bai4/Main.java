package Bai4;

import java.util.function.Function;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class Main {

    public static void main(String[] args) {
        Function<User, String> f = User::getUsername;

        User u = new User();
        System.out.println(f.apply(u));
        Consumer<String> printer = System.out::println;

        printer.accept("Hello Java");
        Supplier<User> creator = User::new;

        User newUser = creator.get();
        System.out.println(newUser.getUsername());

    }
}
