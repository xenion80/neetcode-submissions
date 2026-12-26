class Solution {
    public boolean isAnagram(String s, String t) {
        char[] s1=s.toCharArray();
        char[] t1=t.toCharArray();
        Arrays.sort(s1);
        Arrays.sort(t1);
        int n=s1.length;
        int m=t1.length;
        int i=0,j=0;
        if(n!=m)return false;
        else{
            while(i<n && j<m){
                if(s1[i]!=t1[j]){
                    return false;
                }
                i++;
                j++;


            }
        }
        return true;

    }
}
