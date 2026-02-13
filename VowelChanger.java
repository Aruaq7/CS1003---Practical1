import java.util.TreeSet;

abstract class VowelChanger {
    Dictionary dictionary;
    Character[] vowels;

    public VowelChanger(Dictionary dictionary) {
        this.dictionary = dictionary;
        this.vowels = new Character[]{'a', 'e', 'i', 'o', 'u'};
    }

    public abstract TreeSet<String> getAlternativeWords(String word);

    public void printPhrases(TreeSet<String> phrases) {
        System.out.println(phrases.size() + " results");
        for (String phrase : phrases) {
            System.out.println(phrase);
        }
    }

    public void getAlternativePhrases(String[] words) {
        TreeSet<String> phrases = new TreeSet<>();
        int index = 0;
        for (String word : words) {
            TreeSet<String> altWords = getAlternativeWords(word);
            for (String altWord : altWords) {
                String[] newWords = words.clone();
                newWords[index] = altWord;
                phrases.add(String.join(" ", newWords));
            }
            index++;
        }
        printPhrases(phrases);
    }
}