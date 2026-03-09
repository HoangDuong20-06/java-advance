import Bai5.User;
import Bai5.InvalidAgeException;
import java.io.IOException;
import java.time.LocalDate;

public class Bai6 {

    public static void logError(String message) {
        System.out.println("[ERROR] " + LocalDate.now() + " : " + message);
    }

    public static void saveToFile() throws IOException {
        throw new IOException("Không thể ghi file!");
    }

    public static void main(String[] args) {

        User user = new User();

        try {
            user.setAge(-10);
        } catch (InvalidAgeException e) {
            logError(e.getMessage());
        }

        try {
            saveToFile();
        } catch (IOException e) {
            logError(e.getMessage());
        }

        String name = null;

        if (name != null) {
            System.out.println("Tên người dùng: " + name);
        } else {
            System.out.println("Tên người dùng chưa được thiết lập");
        }

        System.out.println("Chương trình kết thúc an toàn.");
    }
}