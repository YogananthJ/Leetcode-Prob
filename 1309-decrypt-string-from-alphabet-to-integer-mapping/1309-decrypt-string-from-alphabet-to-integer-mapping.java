class Solution {
    public String freqAlphabets(String s) {
        char[] c = {
                'a', 'b', 'c', 'd', 'e', 'f', 'g',
                'h', 'i', 'j', 'k', 'l', 'm', 'n',
                'o', 'p', 'q', 'r', 's', 't', 'u',
                'v', 'w', 'x', 'y', 'z'
        };
        StringBuilder sb = new StringBuilder();
        for(int i=s.length()-1;i>=0;i--){
            if(s.charAt(i)=='#'){
                int b = (s.charAt(i-2)-'0')*10+(s.charAt(i-1)-'0');
                sb.append(String.valueOf(c[b-1]));
                i=i-2;
            }
            else {
                int b = s.charAt(i) - '0';
                sb.append(String.valueOf(c[b-1]));
            }
        }
        return sb.reverse().toString();
    }
}