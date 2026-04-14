import java.util.LinkedHashMap;
import java.util.stream.Collectors;

public class Exercise1 {
    public static String run(String word){
        if (word.isEmpty()) return "Invalid word, word is empty";
        LinkedHashMap<Character, Integer> mapOfWord = new LinkedHashMap<>();

        for (Character c: word.toCharArray()) {
            if (Character.isLetter(c)) {
                Character newChar = Character.toLowerCase(c);
                if (mapOfWord.containsKey(newChar)){
                    mapOfWord.put(newChar, mapOfWord.get(c) + 1);
                } else {
                    mapOfWord.put(newChar, 1);
                }
            }
        }

        return mapOfWord.entrySet().stream()
                .map(val -> val.getKey() + "=" + val.getValue())
                .collect(Collectors.joining(","));
    }
}
