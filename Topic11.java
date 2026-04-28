public class Topic11 {
    // 公式：P(A) = Σ P(A|Bi) * P(Bi)
    // 這裡我們傳入兩個陣列來代表多個條件的情況
    public double calcTotalProbability(double[] pAgivenB, double[] pB) {
        double total = 0;
        for (int i = 0; i < pB.length; i++) {
            total += (pAgivenB[i] * pB[i]);
        }
        return total;
    }
}