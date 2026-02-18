package Application.Example;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class TextOrigin {

    static String text;

    public static String[] words;

    static {
        try {
            // читаем текст из файла text.txt
            text = Files.readString(Path.of("src/resources/text.txt"));
            words = text.toLowerCase().split("[^a-zA-Z]+");
        } catch (IOException e) {
            e.printStackTrace();
            text = "";
            words = new String[0];
        }
    }
}
