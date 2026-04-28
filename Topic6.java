public class Topic6 {
    // 公式：P(A U B) = P(A) + P(B) - P(A ∩ B)
    public double calcUnion(double pA, double pB, double pIntersection) {
        return pA + pB - pIntersection;
    }
}