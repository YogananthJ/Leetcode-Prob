class Solution {
    public int countPoints(String rings) {
        String[] s = new String[10];
        for(int i=0;i<s.length;i++){
            s[i]="";
        }
        for(int i=0;i<rings.length();i+=2){
            s[rings.charAt(i+1)-'0']+=rings.charAt(i);
        }
        int c=0;
        for(String a : s){
            if(a.contains("B") && a.contains("G") && a.contains("R")){
            c++;
            }
        }
        return c;
    }
}