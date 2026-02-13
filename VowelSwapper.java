import java.util.Arrays;
import java.util.TreeSet;

public class VowelSwapper extends VowelChanger {
    public VowelSwapper(Dictionary dictionary) {
        super(dictionary);
    }

    public TreeSet<String> getAlternativeWords(String originalWord) {
        TreeSet<String> altWords = new TreeSet<>();
        int index = 0;
        for (char character : originalWord.toCharArray()) {
            if (Arrays.asList(vowels).contains(character)) {
                for (char vowel : vowels) {
                    char[] originalWordChars = originalWord.toCharArray();
                    originalWordChars[index] = vowel;
                    if (dictionary.checkWord(String.valueOf(originalWordChars))) {
                        altWords.add(String.valueOf(originalWordChars));
                    }
                }
            }
            index++;
        }
        return altWords;
    }
}