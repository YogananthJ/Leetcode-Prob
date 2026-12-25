class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        HashMap<Character, Integer> map = new HashMap<>();
        for (char ch : word.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        int c = 0;
        ArrayList<Character> keys = new ArrayList<>(map.keySet());

        for (int i = 0; i < map.size(); i++) {

            for (int j = 0; j < chars.length(); j++) {

                if (keys.get(i) == chars.charAt(j)) {

                    int freq = map.get(keys.get(i));

                    if (freq > limits[j]) {
                        int a = freq - limits[j];
                        c+=freq-a;
                    } else if (freq < limits[j] || freq == limits[j]) {
                        c += freq;
                    }
                }
            }
        }
        System.out.println(c);
        return c;
    }
}