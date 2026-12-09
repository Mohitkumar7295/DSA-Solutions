class Solution {
    public double myPow(double x, int n) {
       long exp = n;
        boolean negative = exp < 0;
        if (negative) {
            exp = -exp;
        }
        double ans = fastPow(x, exp);
        return negative ? 1.0 / ans : ans;
    }

    private double fastPow(double x, long exp) {
        if (exp == 0) {
            return 1.0;
        }
        double half = fastPow(x, exp / 2);
        if (exp % 2 == 0) {
            return half * half;
        } else {
            return half * half * x;
        }
    }
}