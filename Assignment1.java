public class Assignment1 {
    public static void main(String[] args) {
        
        System.out.println("==================================================");
        System.out.println("     Assignment 1 - 機率公式實作與計算結果      ");
        System.out.println("==================================================\n");

        // 實例化 13 個 Class
        Topic1 t1 = new Topic1();
        Topic2 t2 = new Topic2();
        Topic3 t3 = new Topic3();
        Topic4 t4 = new Topic4();
        Topic5 t5 = new Topic5();
        Topic6 t6 = new Topic6();
        Topic7 t7 = new Topic7();
        Topic8 t8 = new Topic8();
        Topic9 t9 = new Topic9();
        Topic10 t10 = new Topic10();
        Topic11 t11 = new Topic11();
        Topic12 t12 = new Topic12();
        Topic13 t13 = new Topic13();

        // 實際代入數字來測試公式 (數字可自行修改)
        System.out.println("1. 機率定義 P(A): " + t1.calculateProbability(30, 100)); // 假設30人，全部100人
        System.out.println("2. 樣本空間大小: " + t2.getSampleSpace(10, 20, 30)); // 假設有三群人
        System.out.println("3. 關注事件數量: " + t3.getEventCount(15));
        System.out.println("4. 基本公式計算: " + t4.calcBasicFormula(50, 200));
        System.out.println("5. 補事件 P(A^C): " + t5.calcComplement(0.25)); // 若P(A)=0.25
        System.out.println("6. 聯集 P(A U B): " + t6.calcUnion(0.5, 0.4, 0.2)); 
        System.out.println("7. 交集 P(A ∩ B): " + t7.calcIntersection(0.6, 0.35)); 
        System.out.println("8. 條件機率 P(A|B): " + t8.calcConditional(0.3, 0.65)); 
        System.out.println("9. 是否為獨立事件: " + t9.isIndependent(0.27, 0.6, 0.45)); // 0.6*0.45 = 0.27 (True)
        System.out.println("10. 貝氏定理 P(A|B): " + t10.calcBayes(0.85, 0.20, 0.25));
        
        // 全機率公式測試
        double[] pAgivenB = {0.8, 0.4};
        double[] pB = {0.3, 0.7};
        System.out.println("11. 全機率公式 P(A): " + t11.calcTotalProbability(pAgivenB, pB));

        // 學校例子 (J=建中人數, B=北一女人數, N=總人數)
        System.out.println("12. P(建中): " + t12.calcSchoolProb(150, 1000));
        System.out.println("13. P(建中 U 北一女): " + t13.calcMutuallyExclusiveUnion(150, 120, 1000));
        
        System.out.println("\n==================================================");
    }
}