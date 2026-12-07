class Solution {
    public List<Integer> luckyNumbers(int[][] matrix) {
        List<Integer> list = new ArrayList<>();
        List<Integer> list1 = new ArrayList<>();
        for (int i = 0; i < matrix.length; i++) {
            int min = Integer.MAX_VALUE;

            for (int j = 0; j < matrix[i].length; j++) {
                min = Math.min(min, matrix[i][j]);
            }

            list.add(min);
        }

        for (int j = 0; j < matrix[0].length; j++) {
            int max = Integer.MIN_VALUE;

            for (int i = 0; i < matrix.length; i++) {
                max = Math.max(max, matrix[i][j]);
            }

            list1.add(max);
        }
        List<Integer> list2 = new ArrayList<>();
        
        for (int i = 0; i < list.size(); i++) {
            if (list1.contains(list.get(i))) {
                list2.add(list.get(i));
            } 
        }
        return list2;
    }
}