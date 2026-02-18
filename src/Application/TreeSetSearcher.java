package Application;

import java.util.TreeSet;

public class TreeSetSearcher extends AbstractSetSearcher {
    public TreeSetSearcher() {
        super(new TreeSet<>());
    }

    @Override
    public String[] getWordsWithPrefix(String prefix) {
        return ((TreeSet<String>) words).subSet(prefix, prefix + Character.MAX_VALUE).toArray(new String[0]);
    }
}
