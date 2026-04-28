public class Topic12 {
    // 公式：P(建中) = J / N
    public double calcSchoolProb(double J, double N) {
        if (N == 0) return 0;
        return J / N;
    }
}