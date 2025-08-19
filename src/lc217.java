import java.util.HashSet;

public class lc217 {
    public static void main(String[] args) {
        int[] nums = {1,2,3,1,5};

        boolean result = containsDuplicate(nums);
        System.out.println("Contains duplicate? " + result);



    }

    public static boolean containsDuplicate(int [] nums){
        HashSet<Integer> seenNumbers = new HashSet<>();

        for(int num : nums) {

            if(seenNumbers.contains(num)){
                return true;
            }

            seenNumbers.add(num);
        }
        return false;
    }
}