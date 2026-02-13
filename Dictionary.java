import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.TreeSet;

public class Dictionary {
    private TreeSet<String> words = new TreeSet<>();

    public Dictionary(String fileName) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(fileName)); 
        String word = "";
        while ((word = reader.readLine()) != null) {
            this.words.add(word);
        }  
        reader.close();
    }

    public boolean checkWord(String word) {
        word = word.toLowerCase();
        return (words.contains(word));
    } 
}


