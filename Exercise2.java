import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class Exercise2 {
    public static String run(String[] words) {
        if (words.length == 0) return "Invalid list of word, list is empty";
        LinkedHashMap<Character, Integer> mapOfWord = new LinkedHashMap<>();

        for (String word: words) {
            for (Character c: word.toCharArray()) {
                if (Character.isLetter(c)) {
                    if (mapOfWord.containsKey(c)){
                        mapOfWord.put(c, mapOfWord.get(c) + 1);
                    } else {
                        mapOfWord.put(c, 1);
                    }
                }
            }
        }

        return mapOfWord.entrySet().stream()
                .sorted((a, b) ->{
                    int comparatorRes = b.getValue().compareTo(a.getValue());
                    if (comparatorRes != 0) return comparatorRes;
                    Character c1 = a.getKey();
                    Character c2 = b.getKey();

                    if (Character.isLowerCase(c1) && Character.isUpperCase(c2)) return 1;
                    if (Character.isUpperCase(c1) && Character.isLowerCase(c2)) return -1;
                    return Character.compare(c1, c2);
                })
                .map(Map.Entry::getKey)
                .map(String::valueOf)
                .collect(Collectors.joining());
    }
}
