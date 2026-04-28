public class Topic7 {
    // 公式：P(A ∩ B) = P(A) * P(B|A)
    public double calcIntersection(double pA, double pBgivenA) {
        return pA * pBgivenA;
    }
}