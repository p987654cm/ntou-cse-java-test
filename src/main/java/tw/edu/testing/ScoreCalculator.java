package tw.edu.testing;

/**
 * 作業六：變異測試（Mutation Testing）的受測程式。
 */
public class ScoreCalculator {

    /**
     * 計算及格（>= 60 分）分數的平均（整數除法）。
     *
     * @return scores 為 null 或空陣列時回傳 -1；沒有人及格時回傳 0；否則回傳及格平均
     */
    public int passedAverage(int[] scores) {
        if (scores == null || scores.length == 0) {      // S1
            return -1;                                   // S2
        }
        int sum = 0;                                     // S3
        int count = 0;                                   // S4
        for (int i = 0; i < scores.length; i++) {        // S5
            if (scores[i] >= 60) {                       // S6
                sum += scores[i];                        // S7
                count++;                                 // S8
            }
        }
        if (count == 0) {                                // S9
            return 0;                                    // S10
        }
        return sum / count;                              // S11
    }
}
