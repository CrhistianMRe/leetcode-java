public class Solution {

    public static void main(String[] args) {

        System.out.println(longestPalindrome("Za"));

    }

    public static int longestPalindrome(String s) {

        int result = 0;

        boolean hasOneCharCount = false;

        int[] lowerLetters = new int[26];
        int[] upperLetters = new int[26];

        for(int i = 0; i < s.length(); i++) {

            char currentChar = s.charAt(i);

            if(currentChar > 'Z') { lowerLetters[currentChar - 'a']++; } 
            else { upperLetters[currentChar - 'A']++; }

        }


        for(int i = 0; i < 26; i++) {

            boolean isLowerEven = lowerLetters[i] % 2 == 0;

            boolean isUpperEven = upperLetters[i] % 2 == 0;

            if(isLowerEven) {
                result += lowerLetters[i];
            } else {
                result += lowerLetters[i] - 1;
                hasOneCharCount = true;
            }

            if(isUpperEven) {
                result += upperLetters[i];

            } else {
                result += upperLetters[i] - 1;
                hasOneCharCount = true;
            }

            hasOneCharCount = hasOneCharCount || upperLetters[i] == 1 || lowerLetters[i] == 1;

        }

        return hasOneCharCount ? result + 1: result;

    }

}
