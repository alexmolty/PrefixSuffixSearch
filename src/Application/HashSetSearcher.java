package Application;

import java.util.ArrayList;
import java.util.HashSet;

public class HashSetSearcher extends AbstractSetSearcher {

    public HashSetSearcher() {
        super(new HashSet<>());
    }

    @Override
    public String[] getWordsWithPrefix(String prefix) {
        ArrayList<String> foundedWords = new ArrayList<>();
        for (String word : words) {
            if (word.startsWith(prefix)) {
                foundedWords.add(word);
            }
        }
        return foundedWords.toArray(new String[0]);
    }

}
