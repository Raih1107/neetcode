import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class group49 {
    public static void main(String[] args) {
        String[] arr = {"tan", "nat","tab", "lab", "bat", "ant" };

        group49 solutions = new group49();
        List<List<String>> result = solutions.anagram(arr);

        System.out.println(result);

    }

    public List<List<String>> anagram(String[] arr){
        Map<String, List<String>> buckets = new HashMap<>();

        for(String s : arr){
            int[] count = new int[26];

            for (int i = 0; i < s.length(); i++) {
                count[s.charAt(i) - 'a']++;
            }
            // build a stable key
            StringBuilder sb = new StringBuilder(2*26);
            for(int c : count){
                sb.append(c).append('#');
            };

            String key = sb.toString();
            buckets.computeIfAbsent(key, k-> new ArrayList<>()).add(s);



        }

        return new ArrayList<>(buckets.values());


    }
}
