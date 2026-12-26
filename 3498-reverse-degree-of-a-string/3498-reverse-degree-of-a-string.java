class Solution {
    public int reverseDegree(String s) {
        int total = 0;
        int n = s.length();
        for(int i = 0; i<n;i++){
            int revAlphabetIndex = 26 - (s.charAt(i)-'a');
            int StringIndex = i +1;
            total += revAlphabetIndex * StringIndex;
        }
        return total;
    }
}