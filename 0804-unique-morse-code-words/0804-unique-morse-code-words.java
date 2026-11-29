class Solution {
    public int uniqueMorseRepresentations(String[] words) {
        String[] s = {".-","-...","-.-.","-..",".","..-.","--.","....","..",".---","-.-",".-..","--","-.","---",".--.","--.-",".-.","...","-","..-","...-",".--","-..-","-.--","--.."};
        Set<String> set = new HashSet<>();
        for(int i=0;i<words.length;i++){
            String a = "";
            for(int j=0;j<words[i].length();j++){
                a+=s[words[i].charAt(j)-'a'];
            }
            set.add(a);
        }
        return set.size();
    }
}