public class Solution {
    /**
     * DO NOT MODIFY THE METHOD NAME OR THE PARAMETERS
     * PLEASE REFER TO THE PROBLEMS.MD FILE FOR QUESTION DETAILS
     **/

    public Solution() {}

    public String everyOtherChar(String str) {
        String new_str = "";
        for (int i = 0; i < str.length(); i += 2) {
            if (!(str.substring(i, i +1).equals(" "))) {
                new_str += str.substring(i, i +1);
            }
        }
        return new_str;
    }

    public int halvingSteps(int num) {   
        int count  = 0;
        while (num > 1) {
            num /= 2;
            count ++;
        }
        return count;
    }

    public double factorial(int num) {
        double ans = 1.0;
        for (int i = 1; i <= num; i++) {
            ans *=i;
        }
        return ans;
    }

    public String rightTriangle(int rows, String symbol) {
        String tri_str = "";
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j <= i; j++) {
                tri_str += "*";
            }
            tri_str += "\n";
        }
        return tri_str;
    }

}
