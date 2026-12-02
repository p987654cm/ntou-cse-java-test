package tw.edu.testing;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import java.util.function.ToIntFunction;
import org.junit.jupiter.api.Test;

/*
 * 作業六：變異測試（Mutation Testing）
 *
 * 受測 function：ScoreCalculator.passedAverage(int[])
 *   - 計算及格（>= 60 分）分數的平均（整數除法）。
 *   - scores 為 null 或空陣列 → 回傳 -1；沒有人及格 → 回傳 0。
 *   - 共 17 行（≥ 12 行），含 if 與 for 迴圈，符合作業規定。
 *
 * 變異測試的方法：
 *   原本程式的每個敘述（S1～S11）分別做一次變異，每次只改一個敘述，
 *   得到一個變異程式（見 ScoreCalculatorMutants 的 m1～m11）。
 *   每個變異程式找一個測試案例，使原本程式與變異程式的執行結果不同。
 *
 * 每個測試案例用測試工具比對三個答案：
 *   1. 正確答案 == 原本程式的答案    （assertEquals）
 *   2. 原本程式的答案 != 變異程式的答案（assertNotEquals → 變異被殺死 killed）
 *
 * 共 11 個敘述 → 11 個變異 → 11 個測試案例，Mutation Score = 11/11 = 100%
 */
class ScoreCalculatorTest {

    private final ScoreCalculator calculator = new ScoreCalculator();

    private void verify(int[] input, int expected, int mutantExpected, ToIntFunction<int[]> mutant) {
        int original = calculator.passedAverage(input);
        int mutated = mutant.applyAsInt(input);
        assertEquals(expected, original, "正確答案應等於原本程式的答案");
        assertEquals(mutantExpected, mutated, "變異程式的答案");
        assertNotEquals(original, mutated, "原本程式與變異程式的答案應不同（變異被殺死）");
    }

    /*
     * test case 1（變異 S1）
     * 1) Input values：scores = {}（空陣列）
     * 2) expected result：-1
     * 3) test program's result：-1
     * 4) criteria analysis
     *    a) 突變的程式：if (scores == null || scores.length == 0)
     *                 → if (scores == null && scores.length == 0)
     *    b) 突變的程式執行後的結果：0
     *       （條件變成 false，往下執行，沒有人及格所以回傳 0）→ 與原本不同，killed
     */
    @Test
    void tc01_mutantS1_emptyArray() {
        verify(new int[]{}, -1, 0, ScoreCalculatorMutants::m1);
    }

    /*
     * test case 2（變異 S2）
     * 1) Input values：scores = null
     * 2) expected result：-1
     * 3) test program's result：-1
     * 4) criteria analysis
     *    a) 突變的程式：return -1; → return 0;
     *    b) 突變的程式執行後的結果：0 → 與原本不同，killed
     */
    @Test
    void tc02_mutantS2_null() {
        verify(null, -1, 0, ScoreCalculatorMutants::m2);
    }

    /*
     * test case 3（變異 S3）
     * 1) Input values：scores = {80}
     * 2) expected result：80
     * 3) test program's result：80
     * 4) criteria analysis
     *    a) 突變的程式：int sum = 0; → int sum = 1;
     *    b) 突變的程式執行後的結果：81（(1 + 80) / 1）→ 與原本不同，killed
     */
    @Test
    void tc03_mutantS3_sumInit() {
        verify(new int[]{80}, 80, 81, ScoreCalculatorMutants::m3);
    }

    /*
     * test case 4（變異 S4）
     * 1) Input values：scores = {80}
     * 2) expected result：80
     * 3) test program's result：80
     * 4) criteria analysis
     *    a) 突變的程式：int count = 0; → int count = 1;
     *    b) 突變的程式執行後的結果：40（80 / 2）→ 與原本不同，killed
     */
    @Test
    void tc04_mutantS4_countInit() {
        verify(new int[]{80}, 80, 40, ScoreCalculatorMutants::m4);
    }

    /*
     * test case 5（變異 S5）
     * 1) Input values：scores = {50, 90}
     * 2) expected result：90
     * 3) test program's result：90
     * 4) criteria analysis
     *    a) 突變的程式：i < scores.length → i < scores.length - 1
     *    b) 突變的程式執行後的結果：0
     *       （最後一個元素 90 沒被檢查，沒有人及格）→ 與原本不同，killed
     */
    @Test
    void tc05_mutantS5_loopBound() {
        verify(new int[]{50, 90}, 90, 0, ScoreCalculatorMutants::m5);
    }

    /*
     * test case 6（變異 S6，邊界值）
     * 1) Input values：scores = {60}
     * 2) expected result：60
     * 3) test program's result：60
     * 4) criteria analysis
     *    a) 突變的程式：scores[i] >= 60 → scores[i] > 60
     *    b) 突變的程式執行後的結果：0（60 分被當成不及格）→ 與原本不同，killed
     */
    @Test
    void tc06_mutantS6_passBoundary() {
        verify(new int[]{60}, 60, 0, ScoreCalculatorMutants::m6);
    }

    /*
     * test case 7（變異 S7）
     * 1) Input values：scores = {80}
     * 2) expected result：80
     * 3) test program's result：80
     * 4) criteria analysis
     *    a) 突變的程式：sum += scores[i]; → sum -= scores[i];
     *    b) 突變的程式執行後的結果：-80 → 與原本不同，killed
     */
    @Test
    void tc07_mutantS7_sumAccumulate() {
        verify(new int[]{80}, 80, -80, ScoreCalculatorMutants::m7);
    }

    /*
     * test case 8（變異 S8）
     * 1) Input values：scores = {80}
     * 2) expected result：80
     * 3) test program's result：80
     * 4) criteria analysis
     *    a) 突變的程式：count++; → count--;
     *    b) 突變的程式執行後的結果：-80（80 / -1）→ 與原本不同，killed
     */
    @Test
    void tc08_mutantS8_countIncrement() {
        verify(new int[]{80}, 80, -80, ScoreCalculatorMutants::m8);
    }

    /*
     * test case 9（變異 S9）
     * 1) Input values：scores = {80}
     * 2) expected result：80
     * 3) test program's result：80
     * 4) criteria analysis
     *    a) 突變的程式：if (count == 0) → if (count != 0)
     *    b) 突變的程式執行後的結果：0 → 與原本不同，killed
     */
    @Test
    void tc09_mutantS9_noPassCheck() {
        verify(new int[]{80}, 80, 0, ScoreCalculatorMutants::m9);
    }

    /*
     * test case 10（變異 S10）
     * 1) Input values：scores = {30}
     * 2) expected result：0
     * 3) test program's result：0
     * 4) criteria analysis
     *    a) 突變的程式：return 0; → return -1;
     *    b) 突變的程式執行後的結果：-1 → 與原本不同，killed
     */
    @Test
    void tc10_mutantS10_noPassReturn() {
        verify(new int[]{30}, 0, -1, ScoreCalculatorMutants::m10);
    }

    /*
     * test case 11（變異 S11）
     * 1) Input values：scores = {70, 90}
     * 2) expected result：80
     * 3) test program's result：80
     * 4) criteria analysis
     *    a) 突變的程式：return sum / count; → return sum * count;
     *    b) 突變的程式執行後的結果：320（160 * 2）→ 與原本不同，killed
     *    說明：不能用 {80}，因為 count = 1 時 80 / 1 與 80 * 1 結果相同，
     *          殺不死此變異，所以需要兩個及格分數。
     */
    @Test
    void tc11_mutantS11_average() {
        verify(new int[]{70, 90}, 80, 320, ScoreCalculatorMutants::m11);
    }
}
