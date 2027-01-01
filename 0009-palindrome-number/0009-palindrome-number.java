class Solution {
    public boolean isPalindrome(int x) {
        int rev = 0, lastDigit = 0;
        int temp = x;

        while (x > 0) {
            lastDigit = x % 10;
            rev = (rev * 10) + lastDigit;
            x = x / 10;
        }
        return temp == rev;
        
    }
}