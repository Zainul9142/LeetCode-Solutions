class Solution {
    public String mapWordWeights(String[] words, int[] weights) {
        char[] resultChars = new char[words.length];

        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            int totalWeights = 0;

            for (char c : word.toCharArray()) {
                totalWeights += weights[c - 'a'];
            }

            int mod = totalWeights % 26;
            resultChars[i] = (char) ('z' - mod);
        }

        return new String(resultChars);
    }
}