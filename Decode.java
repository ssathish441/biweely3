package bi_weekly_test_three;

public class Decode {
    public static int numDecodings(String s) {
        if (s == null || s.length() == 0 || s.charAt(0) == '0') {
            return 0;
        }

        char[] chars = s.toCharArray(); 
        int prev1 = 1; 
        int prev2 = 1; 

        for (int i = 1; i < chars.length; i++) {
            int current = 0;

            if (chars[i] != '0') {
                current += prev1;
            }

            int twoDigit = (chars[i - 1] - '0') * 10 + (chars[i] - '0');
            if (twoDigit >= 10 && twoDigit <= 26) {
                current += prev2;
            }

            prev2 = prev1;
            prev1 = current;
        }

        return prev1;
    }

    public static void main(String[] args) {
        String s = "226";
        int a = numDecodings(s);
        System.out.println(a); 
    }
}