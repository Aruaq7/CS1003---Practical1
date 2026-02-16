import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Map;
import java.util.TreeMap;

public class Contractions {
    private TreeMap<String, String> fullWords = new TreeMap<>();
    private TreeMap<String, String> multipleWords = new TreeMap<>();

    public Contractions(String fileName) throws IOException {
        if (fileName != null) {
            BufferedReader reader = new BufferedReader(new FileReader(fileName)); 
            String line;
            while ((line = reader.readLine()) != null) {
                String[] lineData = line.split(",");
                if (lineData[0].equals("1")) {
                    fullWords.put(lineData[1], lineData[2]);
                }
                else if (lineData[0].equals("0")) {
                    multipleWords.put(lineData[1], lineData[2]);
                }
            }
        }
    }

    public String[] parseContractions(String[] words) {
        int count = 0;
        for (String word : words) {
            if (word.contains("'")) {
                boolean foundFullWord = false;
                for (Map.Entry<String ,String> entry : fullWords.entrySet()) {
                    if (word.equals(entry.getKey())) {
                        words[count] = entry.getValue();
                        foundFullWord = true;
                        break;
                    }
                }
                if (!foundFullWord) {
                    for (Map.Entry<String ,String> entry : multipleWords.entrySet()) {
                        if (word.contains(entry.getKey())) {
                            words[count] = word.replace(entry.getKey(), entry.getValue());
                            String wordsString = String.join(" ", words);
                            words = wordsString.split(" ");
                        }
                    }
                }
            }
            count++;
        }
        return words;
    }
}