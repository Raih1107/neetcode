import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class lc49 {
    public static void main(String[] args) {
        String[] strs = {"eat","tea","tan","ate","nat","bat"};

        lc49 solution = new lc49();
        List<List<String>> result = solution.groupAnagrams(strs);

        System.out.println(result);

    }

    public List<List<String>> groupAnagrams(String[] strs){
        Map<String, List<String>> buckets = new HashMap<>();

        for(String s : strs){
            int[] count = new int[26];
            for (int i = 0; i < s.length(); i++) {
                count[s.charAt(i) - 'a']++;
            }
            //build a stable key
            StringBuilder sb = new StringBuilder(26 * 2);
            for(int c : count){
                sb.append(c).append('#');
            }

            String key = sb.toString();
            buckets.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
        }

        return new ArrayList<>(buckets.values());
    }

}
