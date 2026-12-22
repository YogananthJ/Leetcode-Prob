class Solution {
    public int minDeletion(String s, int k) {

        int[] freq = new int[26];

        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        int count = 0;

        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                count++;
            }
        }

        int[] result = new int[count];
        int c = 0;

        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                result[c++] = freq[i];
            }
        }

         Arrays.sort(result);

    int deletions = 0;

    for (int i = 0; i < count - k; i++) {
        deletions += result[i];
    }

    return deletions;
    }
}