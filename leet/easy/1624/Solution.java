public class Solution {
    
    public static void main(String[] args) {

        System.out.println(maxLengthBetweenEqualCharacters("scayofdzca"));

    }
     
    public static int maxLengthBetweenEqualCharacters(String s) {

        final int stringLength = s.length();

        int max = -1;

        for(int i = 0; i < stringLength; i++) {

            char currentChar = s.charAt(i);

            for(int a = stringLength - 1; a > i; a--) {

                if(currentChar == s.charAt(a)) {

                    // 2 as it is 2 letters
                    int substringLength = (stringLength - 2) + ( -i  + ( a - (stringLength - 1)));

                    if(max < substringLength) max = substringLength;


                }

            }
    
        }

        return max;

    }
} 
