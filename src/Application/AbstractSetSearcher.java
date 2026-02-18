package Application;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;

public abstract class AbstractSetSearcher implements IPrefixSuffixSearch {
    protected Set<String> words;

    public AbstractSetSearcher(Set<String> words) {
        this.words = words;
    }

    public void addWords(String[] newWords) {
        if (words != null) {
            Collections.addAll(this.words, newWords);
        }
    }

    public boolean containsWord(String word) {
        return words.contains(word);
    }

    public String[] getWordsWithSuffix(String suffix) {
        ArrayList<String> foundedWords = new ArrayList<>();
        for (String word : words) {
            if (word.endsWith(suffix)) {
                foundedWords.add(word);
            }
        }
        return foundedWords.toArray(new String[0]);
    }

    public int size() {
        return words.size();
    }

    @Override
    public String toString() {
        int preview = 7; // сколько слов показать в начале и конце
        if (words.size() <= 2 * preview) {
            return words.toString();
        }

        StringBuilder sb = new StringBuilder("[");
        int count = 0;
        for (String word : words) {
            if (count < preview) {
                sb.append(word).append(", ");
            }
            count++;
            if (count == words.size() - preview) break;
        }
        sb.append("... , ");
        // последние preview слов
        int startLast = Math.max(words.size() - preview, preview);
        count = 0;
        for (String word : words) {
            if (count >= startLast) {
                sb.append(word);
                if (count < words.size() - 1) sb.append(", ");
            }
            count++;
        }
        sb.append("]");
        return sb.toString();
    }
}
