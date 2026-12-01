import java.util.Arrays;

class Solution {
    public double[] internalAngles(int[] sides) {
        Arrays.sort(sides);
        double a = sides[0];
        double b = sides[1];
        double c = sides[2];

        if (a + b <= c) {
            return new double[0];
        }

        double angleA = angleDegrees(b, c, a);
        double angleB = angleDegrees(a, c, b);
        double angleC = angleDegrees(a, b, c);

        return new double[]{angleA, angleB, angleC};
    }

    private double angleDegrees(double adj1, double adj2, double opp) {
        double cos = (adj1 * adj1 + adj2 * adj2 - opp * opp) / (2.0 * adj1 * adj2);
        cos = Math.max(-1.0, Math.min(1.0, cos));
        return Math.toDegrees(Math.acos(cos));
    }
}