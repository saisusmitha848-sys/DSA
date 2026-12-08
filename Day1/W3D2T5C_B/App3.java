
import java.util.*;

class App3 {
    public static void main(String[] args) {

        HashSet<String> emails = new HashSet<>();
        emails.add("abc@gmail.com");
        emails.add("xyz@gmail.com");
        emails.add("abc@gmail.com");

        System.out.println("Unique Emails: " + emails);

        String search = "xyz@gmail.com";

        if (emails.contains(search)) {
            System.out.println("Email Found");
        } else {
            System.out.println("Email Not Found");
        }

        emails.remove("abc@gmail.com");

        System.out.println("After Removal: " + emails);
    }
}

