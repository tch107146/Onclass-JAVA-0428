public class Topic10 {
    // 公式：P(A|B) = (P(B|A) * P(A)) / P(B)
    public double calcBayes(double pBgivenA, double pA, double pB) {
        if (pB == 0) return 0;
        return (pBgivenA * pA) / pB;
    }
}