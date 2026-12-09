import java.util.HashMap;

class Solution {
    public int minimumRounds(int[] tasks) {
        HashMap<Integer, Integer> x = new HashMap<>();
        for (int i = 0; i < tasks.length; i++) {
            x.put(tasks[i], x.getOrDefault(tasks[i], 0) + 1);
        }

        int count = 0;
        for (int i : x.values()) {
            if (i == 1) {
                return -1;
            }
            if (i % 3 == 0) {
                count += i / 3;
            } else {
                
                count += (i / 3) + 1;
            }
        }

        return count;
    }
}