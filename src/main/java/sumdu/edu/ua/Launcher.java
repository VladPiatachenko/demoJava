package sumdu.edu.ua;

import java.nio.charset.StandardCharsets;
import java.util.UUID;

public class Launcher {

    public static void main(String[] args) {
        MainApp.main(args);
    }

/*
public static void main(String[] args) {

    System.out.println("--- 1. Рандом ---");
    System.out.println("Виклик 1: " + UUID.randomUUID());
    System.out.println("Виклик 2: " + UUID.randomUUID());


    System.out.println("\n--- 2. З рядка ---");
    String input1 = "hello";
    String input2 = "Hello";

    UUID fromHello1 = UUID.nameUUIDFromBytes(input1.getBytes(StandardCharsets.UTF_8));
    UUID fromHello2 = UUID.nameUUIDFromBytes(input1.getBytes(StandardCharsets.UTF_8));
    UUID fromCapitalHello = UUID.nameUUIDFromBytes(input2.getBytes(StandardCharsets.UTF_8));

    System.out.println("'hello' (1-й раз): " + fromHello1);
    System.out.println("'hello' (2-й раз): " + fromHello2);
    System.out.println("'Hello' (інший регістр): " + fromCapitalHello);


    System.out.println("\n--- 3. Внутрішня будова ---");
    UUID sample = UUID.randomUUID();
    System.out.println("Повний UUID:      " + sample);

    char versionChar = sample.toString().charAt(14);
    System.out.println("Символ версії:    " + versionChar + " (метод .version() = " + sample.version() + ")");

    System.out.println("Старші 64 біти:   " + sample.getMostSignificantBits());
    System.out.println("Молодші 64 біти:  " + sample.getLeastSignificantBits());
}*/
}
