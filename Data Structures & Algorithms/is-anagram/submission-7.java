class Solution {
    public boolean isAnagram(String s, String t) {
        char[] arrayOne = s.toCharArray();
        char[] arrayTwo = t.toCharArray();

        Arrays.sort(arrayOne);
        Arrays.sort(arrayTwo);

        if (Arrays.equals(arrayOne, arrayTwo)) {
            return true;
        }
        return false;
    }
}
