package Application.Example;

import Application.HashSetSearcher;
import Application.TreeSetSearcher;

import java.util.Arrays;

import static Application.Example.TextOrigin.words;

public class Main {

    public static void main(String[] args) {
        HashSetSearcher hashSetWords = new HashSetSearcher();
        TreeSetSearcher treeSetWords = new TreeSetSearcher();

        System.out.println("Array 'words' contains: " + words.length + " words");

        hashSetWords.addWords(words);
        treeSetWords.addWords(words);

        System.out.println("HashSet (" + hashSetWords.size() + " words): " + hashSetWords);
        System.out.println("TreeSet (" + treeSetWords.size() + " words): " + treeSetWords);
        System.out.println("======================================================================================================");

        String prefix = "acc";
        String suffix = "sc";

        // Разогрев JIT: несколько вызовов без замеров
        for (int i = 0; i < 5; i++) {
            hashSetWords.getWordsWithPrefix(prefix);
            treeSetWords.getWordsWithPrefix(prefix);

            hashSetWords.getWordsWithSuffix(suffix);
            treeSetWords.getWordsWithSuffix(suffix);
        }

        // Количество итераций для усреднения
        int iterations = 1000;
        long totalHashPrefix = 0, totalTreePrefix = 0;
        long totalHashSuffix = 0, totalTreeSuffix = 0;
        String[] resultHashPrefix = null, resultTreePrefix = null;
        String[] resultHashSuffix = null, resultTreeSuffix = null;

        for (int i = 0; i < iterations; i++) {
            long start = System.nanoTime();
            resultHashPrefix = hashSetWords.getWordsWithPrefix(prefix);
            totalHashPrefix += System.nanoTime() - start;

            start = System.nanoTime();
            resultTreePrefix = treeSetWords.getWordsWithPrefix(prefix);
            totalTreePrefix += System.nanoTime() - start;

            start = System.nanoTime();
            resultHashSuffix = hashSetWords.getWordsWithSuffix(suffix);
            totalHashSuffix += System.nanoTime() - start;

            start = System.nanoTime();
            resultTreeSuffix = treeSetWords.getWordsWithSuffix(suffix);
            totalTreeSuffix += System.nanoTime() - start;
        }

        System.out.println("Words, started from prefix '" + prefix + "':");
        System.out.println("HashSet - " + resultHashPrefix.length + " words : " + Arrays.toString(resultHashPrefix));
        System.out.println("Average Calculation time (HashSet): " + (totalHashPrefix / iterations) + " nanosec");

        System.out.println("TreeSet - " + resultTreePrefix.length + " words : " + Arrays.toString(resultTreePrefix));
        System.out.println("Average Calculation time (TreeSet): " + (totalTreePrefix / iterations) + " nanosec");

        System.out.println("======================================================================================================");
        System.out.println("Words, ended with suffix '" + suffix + "':");
        System.out.println("HashSet - " + resultHashSuffix.length + " words :" + Arrays.toString(resultHashSuffix));
        System.out.println("Average Calculation time (HashSet): " + (totalHashSuffix / iterations) + " nanosec");
        System.out.println("TreeSet - " + resultTreeSuffix.length + " words :" + Arrays.toString(resultTreeSuffix));
        System.out.println("Average Calculation time (TreeSet): " + (totalTreeSuffix / iterations) + " nanosec");
    }
}
