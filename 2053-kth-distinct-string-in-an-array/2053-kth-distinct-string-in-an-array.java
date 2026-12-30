class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> freq = new HashMap<>();

        for (String s : arr) {
            freq.put(s, freq.getOrDefault(s, 0) + 1);
        }

        List<String> result = new ArrayList<>();

        for (String s : arr) {
            if (freq.get(s) == 1) {
                result.add(s);
            }
        }

        if(result.isEmpty() || result.size()<k) return "";
        return result.get(k-1);
    }
}