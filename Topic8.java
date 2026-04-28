public class Topic8 {
    // 公式：P(A|B) = P(A ∩ B) / P(B)
    public double calcConditional(double pIntersection, double pB) {
        if (pB == 0) return 0;
        return pIntersection / pB;
    }
}