import javax.print.attribute.standard.DialogTypeSelection;

public class anagram {

    public static void main(String[] args) {
        String s = "bat";
        String t = "tac";

        boolean result = isAnagram(s,t);
        System.out.println(result);
    }

    public static boolean isAnagram(String s, String t){

        if(s.length() != t.length()){
            return false;
        };

        int[] count = new int[26];

        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
            count[t.charAt(i) - 'a']--;

        }

        for (int c : count) {
            if(c != 0) return false;
        }

        return true;

    }
}
