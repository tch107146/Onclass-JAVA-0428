public class Topic9 {
    // 公式：判斷 P(A ∩ B) 是否等於 P(A) * P(B)
    public boolean isIndependent(double pIntersection, double pA, double pB) {
        // 在程式中判斷浮點數相等通常會容許極小的誤差
        return Math.abs(pIntersection - (pA * pB)) < 0.0001;
    }
}