import java.util.*;

public class prac349 {

    public static void main(String[] args) {
        int[] arr = {1,2,1,1,3,4,5,5,3,3,3};

        prac349 solution = new prac349();

        int k = 2;

        int[] result = solution.kFrequent(arr,k);
        System.out.println("Top" + k + "frequent elements: " + Arrays.toString(result));


    }

    public int[] kFrequent(int[] arr, int k){

        if(k == arr.length){
            return arr;
        }

        Map<Integer, Integer> count = new HashMap<>();

        for(int n: arr){
            count.put(n, count.getOrDefault(n,0) + 1);
        }

        Queue<Integer> heap = new PriorityQueue<>(
                (a,b) -> count.get(a) - count.get(b)
        );

        for(int n:count.keySet()){
            heap.add(n);
            if(heap.size() > k){
                heap.poll();
            }
        }

        int[] ans = new int[k];
        for (int i = 0; i < k; i++) {
            ans[i] = heap.poll();
        }

        return ans;
    }
}
