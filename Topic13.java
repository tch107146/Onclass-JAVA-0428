public class Topic13 {
    // 公式：P(建中 U 北一女) = (J + B) / N (因為兩者互斥)
    public double calcMutuallyExclusiveUnion(double J, double B, double N) {
        if (N == 0) return 0;
        return (J + B) / N;
    }
}