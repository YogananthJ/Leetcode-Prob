class Solution {
    public int countAsterisks(String s) {
        String a[] = s.split("\\|");
        int c=0;
        for(int i=0;i<a.length;i++){
            if((i+1)%2!=0){
               
                for(int j=0;j<a[i].length();j++){
                    if(a[i].charAt(j)=='*'){
                        c++;
                    }
                }
            }
        }
        return c;
    }
}