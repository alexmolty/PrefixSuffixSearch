package Application;

public interface IPrefixSuffixSearch {
    void addWords(String[] words); //- метод добавляет в соответствующий Set слова.
    String[] getWordsWithPrefix(String prefix); //- возвращает массив слов, начинающихся на prefix
    String[] getWordsWithSuffix(String suffix); //- возвращает массив слов, заканчивающихся на suffix
    boolean containsWord(String word);  //содержит ли коллекция указанное word
}
