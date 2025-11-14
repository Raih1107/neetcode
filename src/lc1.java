import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class lc1 {


    public static void main(String[] args) {
        int[] arr = {1,6,3,9,5,4};
        int target = 8;

        System.out.println(Arrays.toString(twosum(arr,target)));

    }

    public static int[] twosum(int[] arr, int target){

        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {

            int complement = target - arr[i];

            if(map.containsKey(complement)){
                return new int[] {map.get(complement), i};
            }

            map.put(arr[i], i);

        }

        return new int[] {-1,-1};
    }
}
