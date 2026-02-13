import java.util.Arrays;
import java.util.TreeSet;

public class VowelAdder extends VowelChanger {
    public VowelAdder(Dictionary dictionary) {
        super(dictionary);
    }

    public TreeSet<String> getAlternativeWords(String originalWord) {
        TreeSet<String> altWords = new TreeSet<>();
        int index = 0;
        for (char character : originalWord.toCharArray()) {
            if (Arrays.asList(vowels).contains(character)) {
                for (char vowel : vowels) {
                    String part1 = originalWord.substring(0, index);
                    String part2 = originalWord.substring(index+1);
                    String string1 = part1 + vowel + originalWord.charAt(index) + part2;
                    String string2 = part1 + originalWord.charAt(index) + vowel + part2;
                    if (dictionary.checkWord(string1)) {
                        altWords.add(String.valueOf(string1));
                    }
                    if (dictionary.checkWord(string2)) {
                        altWords.add(String.valueOf(string2));
                    }
                }
            }
            index++;
        }
        return altWords;
    }
}