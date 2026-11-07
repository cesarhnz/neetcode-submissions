class Solution {
    public String longestCommonPrefix(String[] strs) {
        String prefix = "";
        String shortestWord = strs[0];
        for (String word : strs) {
            if (word.length() < shortestWord.length()) {
                shortestWord = word;
            }
        }
        
        for (int i = 0; i < shortestWord.length(); i++) {
            char letter = shortestWord.charAt(i);
            int j = 0;
            while (j < strs.length) {
                if (letter == strs[j].charAt(i)) {
                    j += 1;
                } else {
                    return prefix;
                }
            }
            prefix += letter;
        }

        return prefix;
    }
}