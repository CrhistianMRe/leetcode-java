import java.util.HashSet;
import java.util.Set;

public class Solution {

    public static void main(String[] args) {

    }

    public int[] findErrorNums(int[] nums) {
        

        final int numsLength = nums.length;

        Set<Integer> number = new HashSet<>();

        int[] result = new int[2];

        for(int i = 0; i < numsLength; i++) {

            int currentNumber = nums[i];

            if(!number.add(currentNumber)) result[0] = currentNumber;

         

        }

        for(int i = 1; i <= numsLength; i++) {

            if(number.add(i)) result[1] = i;

        }

        return result;

    }
    
}
