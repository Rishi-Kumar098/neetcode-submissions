class Solution {
    public int leastInterval(char[] tasks, int n) {
        // 1. Count the frequency of each task (A-Z)
        int[] freq = new int[26];
        int maxFreq = 0;
        for (char task : tasks) {
            freq[task - 'A']++;
            maxFreq = Math.max(maxFreq, freq[task - 'A']);
        }

        // 2. Count how many tasks share the maximum frequency
        int maxCount = 0;
        for (int count : freq) {
            if (count == maxFreq) {
                maxCount++;
            }
        }

        // 3. Calculate minimum frames required by the most frequent tasks
        int partCount = maxFreq - 1;
        int partLength = n + 1;
        int minCycles = partCount * partLength + maxCount;

        // 4. If there are enough extra tasks to fill all idle slots, return tasks.length
        return Math.max(tasks.length, minCycles);
    }
}
