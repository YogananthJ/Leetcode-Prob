class Solution {
    public int maximumNumberOfStringPairs(String[] words) {
        int c =0;
        for(int i=0;i<words.length;i++){
            for(int j=0;j<words.length;j++){

                if(i!=j && words[i].equals(new StringBuilder(words[j]).reverse().toString())){
                    c++;
                }
            }
        }
        return c/2;
    }
}