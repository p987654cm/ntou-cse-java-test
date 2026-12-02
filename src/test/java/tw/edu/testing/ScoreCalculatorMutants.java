package tw.edu.testing;

/*
 * 作業六：手動建立的 11 個變異程式（mutants）。
 * 每個 mutant 只修改 ScoreCalculator.passedAverage 的一個敘述（S1～S11），
 * 其餘程式碼與原本程式完全相同。
 */
final class ScoreCalculatorMutants {

    private ScoreCalculatorMutants() {
    }

    // M1：S1 `scores == null || scores.length == 0` → `scores == null && scores.length == 0`
    static int m1(int[] scores) {
        if (scores == null && scores.length == 0) {
            return -1;
        }
        int sum = 0;
        int count = 0;
        for (int i = 0; i < scores.length; i++) {
            if (scores[i] >= 60) {
                sum += scores[i];
                count++;
            }
        }
        if (count == 0) {
            return 0;
        }
        return sum / count;
    }

    // M2：S2 `return -1;` → `return 0;`
    static int m2(int[] scores) {
        if (scores == null || scores.length == 0) {
            return 0;
        }
        int sum = 0;
        int count = 0;
        for (int i = 0; i < scores.length; i++) {
            if (scores[i] >= 60) {
                sum += scores[i];
                count++;
            }
        }
        if (count == 0) {
            return 0;
        }
        return sum / count;
    }

    // M3：S3 `int sum = 0;` → `int sum = 1;`
    static int m3(int[] scores) {
        if (scores == null || scores.length == 0) {
            return -1;
        }
        int sum = 1;
        int count = 0;
        for (int i = 0; i < scores.length; i++) {
            if (scores[i] >= 60) {
                sum += scores[i];
                count++;
            }
        }
        if (count == 0) {
            return 0;
        }
        return sum / count;
    }

    // M4：S4 `int count = 0;` → `int count = 1;`
    static int m4(int[] scores) {
        if (scores == null || scores.length == 0) {
            return -1;
        }
        int sum = 0;
        int count = 1;
        for (int i = 0; i < scores.length; i++) {
            if (scores[i] >= 60) {
                sum += scores[i];
                count++;
            }
        }
        if (count == 0) {
            return 0;
        }
        return sum / count;
    }

    // M5：S5 `i < scores.length` → `i < scores.length - 1`
    static int m5(int[] scores) {
        if (scores == null || scores.length == 0) {
            return -1;
        }
        int sum = 0;
        int count = 0;
        for (int i = 0; i < scores.length - 1; i++) {
            if (scores[i] >= 60) {
                sum += scores[i];
                count++;
            }
        }
        if (count == 0) {
            return 0;
        }
        return sum / count;
    }

    // M6：S6 `scores[i] >= 60` → `scores[i] > 60`
    static int m6(int[] scores) {
        if (scores == null || scores.length == 0) {
            return -1;
        }
        int sum = 0;
        int count = 0;
        for (int i = 0; i < scores.length; i++) {
            if (scores[i] > 60) {
                sum += scores[i];
                count++;
            }
        }
        if (count == 0) {
            return 0;
        }
        return sum / count;
    }

    // M7：S7 `sum += scores[i];` → `sum -= scores[i];`
    static int m7(int[] scores) {
        if (scores == null || scores.length == 0) {
            return -1;
        }
        int sum = 0;
        int count = 0;
        for (int i = 0; i < scores.length; i++) {
            if (scores[i] >= 60) {
                sum -= scores[i];
                count++;
            }
        }
        if (count == 0) {
            return 0;
        }
        return sum / count;
    }

    // M8：S8 `count++;` → `count--;`
    static int m8(int[] scores) {
        if (scores == null || scores.length == 0) {
            return -1;
        }
        int sum = 0;
        int count = 0;
        for (int i = 0; i < scores.length; i++) {
            if (scores[i] >= 60) {
                sum += scores[i];
                count--;
            }
        }
        if (count == 0) {
            return 0;
        }
        return sum / count;
    }

    // M9：S9 `count == 0` → `count != 0`
    static int m9(int[] scores) {
        if (scores == null || scores.length == 0) {
            return -1;
        }
        int sum = 0;
        int count = 0;
        for (int i = 0; i < scores.length; i++) {
            if (scores[i] >= 60) {
                sum += scores[i];
                count++;
            }
        }
        if (count != 0) {
            return 0;
        }
        return sum / count;
    }

    // M10：S10 `return 0;` → `return -1;`
    static int m10(int[] scores) {
        if (scores == null || scores.length == 0) {
            return -1;
        }
        int sum = 0;
        int count = 0;
        for (int i = 0; i < scores.length; i++) {
            if (scores[i] >= 60) {
                sum += scores[i];
                count++;
            }
        }
        if (count == 0) {
            return -1;
        }
        return sum / count;
    }

    // M11：S11 `return sum / count;` → `return sum * count;`
    static int m11(int[] scores) {
        if (scores == null || scores.length == 0) {
            return -1;
        }
        int sum = 0;
        int count = 0;
        for (int i = 0; i < scores.length; i++) {
            if (scores[i] >= 60) {
                sum += scores[i];
                count++;
            }
        }
        if (count == 0) {
            return 0;
        }
        return sum * count;
    }
}
