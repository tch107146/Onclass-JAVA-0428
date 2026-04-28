public class Topic4 {
    // 公式：P(A) = n(A) / n(S)
    public double calcBasicFormula(double nA, double nS) {
        if (nS == 0) return 0; // 避免除以零
        return nA / nS;
    }
}