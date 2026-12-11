class Solution {
    public int[] rearrangeArray(int[] nums) {
        Arrays.sort(nums);

        List<Integer> list1 = new ArrayList<>();
        for (int num : nums) {
            list1.add(num);
        }

        String b = "";

        while (!list1.isEmpty()) {
            List<Integer> list = new ArrayList<>();

            for (int j = 0; j < list1.size();) {
                if (!list.contains(list1.get(j))) {
                    list.add(list1.get(j));
                    list1.remove(j);
                } else {
                    j++;
                }
            }

            Collections.sort(list);

            for (int j = 0; j < list.size(); j++) {
                b += list.get(j) + ",";
            }
        }

        List<Integer> list2 = new ArrayList<>();

        String[] c = b.split(",");

        for (int i = 0; i < c.length; i++) {
            list2.add(Integer.parseInt(c[i]));
        }

        return list2.stream()
                    .mapToInt(Integer::intValue)
                    .toArray();
    }
}