class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long lcmAB = lcm(a, b);
        long lcmBC = lcm(b, c);
        long lcmCA = lcm(c, a);
        long lcmABC = lcm(lcmAB, c);

        long low = 1;
        long high = 2_000_000_000L;

        while (low <= high) {
            long mid = low + (high - low) / 2;
            long count = (mid / a) + (mid / b) + (mid / c)
                       - (mid / lcmAB) - (mid / lcmBC) - (mid / lcmCA)
                       + (mid / lcmABC);

            if (count >= n) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return (int) low;
    }

    private long gcd(long x, long y) {
        while (y != 0) {
            long temp = y;
            y = x % y;
            x = temp;
        }
        return x;
    }

    private long lcm(long x, long y) {
        return (x / gcd(x, y)) * y;
    }
}