class Solution {
    public char findTheDifference(String s, String t) {
        int sum = 0;
        
        for (char c : t.toCharArray()) {
            sum = sum + c;
        }
        for (char c : s.toCharArray()) {
            sum = sum - c;
        }
        
        return (char) sum;
    }
}