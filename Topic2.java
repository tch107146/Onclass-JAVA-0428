public class Topic2 {
    // 樣本空間：回傳所有可能結果的總和
    public double getSampleSpace(double... events) {
        double total = 0;
        for(double e : events) {
            total += e;
        }
        return total;
    }
}