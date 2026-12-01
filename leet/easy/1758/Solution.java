public class Solution {

    public static void main(String[] args) {

        System.out.println(minOperations("1111"));

    }

    public static int minOperations(String s) {

        int resultStartingWithOne = countNotAlternatingNumbers(s, 1);
        int resultStartingWithZero = countNotAlternatingNumbers(s, 0);

        return resultStartingWithZero < resultStartingWithOne ? resultStartingWithZero : resultStartingWithOne;

    }

    /**
     * This checks how many changes have to be made to get a string staring with zeros or ones.
     * e.g initialNum = 1 (101010101....) initialNum = 0 (0101010101...)
     * 
    */
    public static int countNotAlternatingNumbers(String s, int initialNum) {

        final int stringLength = s.length();

        if(stringLength < 2) return 0;

        final boolean isFirstZero = initialNum == 0;

        int expectedNum = isFirstZero ? 0 : 1;

        int result = 0;

        for(int i = 0; i < stringLength; i++) {

            int currentNum = s.charAt(i) - '0';

            if(expectedNum != currentNum) result++;

            expectedNum = expectedNum == 0 ? 1 : 0;

        }

        return result;
    }

}

