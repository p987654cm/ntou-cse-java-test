package tw.edu.testing;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/*
 * 作業七：等價分割（Equivalence Partition：Valid / Invalid）
 *
 * 受測 function：UsernameValidator.validate(String)
 *   - 共 19 行（≥ 12 行），含 if 與 while 迴圈，符合作業規定。
 *
 * 根據資料（帳號）的特性列出有效與無效條件（紅色編號）：
 *
 *   | 規格條件 (Specification) | 有效等價類 (Valid)        | 無效等價類 (Invalid)            |
 *   |--------------------------|---------------------------|---------------------------------|
 *   | 第一個字元               | 英文字母 A-Z a-z      (1) | 其他字元                    (2) |
 *   | 所有字元                 | [A-Za-z0-9_]          (3) | 含其他字元（如 # @ 空白）   (4) |
 *   | 長度                     | 4～10 個字元          (5) | < 4 個字元 (6)、> 10 個字元 (7) |
 *
 * 挑選測試案例的規則：
 *   a) 有效值只測試一次：  T1 = (1,3,5)
 *   b) 無效值：每次測試只包含一個無效條件，每個無效條件都分別測試一次
 *        T2 = (2,3,5)  T3 = (1,4,5)  T4 = (1,3,6)  T5 = (1,3,7)
 *
 * 最少測試案例 = 1（有效）+ 4（無效條件 2、4、6、7）= 5 個
 * 有效條件 1、3、5 與無效條件 2、4、6、7 全部涵蓋 → 涵蓋率 100%
 */
class UsernameValidatorTest {

    private final UsernameValidator validator = new UsernameValidator();

    /*
     * 測試案例 T1：有效帳號 (1,3,5)
     * 1) Input values：username = "Alice_01"
     * 2) expected result：VALID
     * 3) test program's result：VALID
     * 4) criteria analysis
     *    - 1：第一個字元 'A' 是英文字母（有效）
     *    - 3：所有字元都是英文、數字或底線（有效）
     *    - 5：長度 8，在 4～10 之間（有效）
     *    - 所有有效條件只用這一個案例測試一次
     */
    @Test
    @DisplayName("T1 有效 (1,3,5) Alice_01 → VALID")
    void t1_valid() {
        assertEquals(UsernameValidator.VALID, validator.validate("Alice_01"));
    }

    /*
     * 測試案例 T2：第一個字元不是英文字母 (2,3,5)
     * 1) Input values：username = "9alice"
     * 2) expected result：INVALID_START
     * 3) test program's result：INVALID_START
     * 4) criteria analysis
     *    - 2：第一個字元 '9' 不是英文字母（無效，本案例唯一的無效條件）
     *    - 3：所有字元都是英文或數字（有效）
     *    - 5：長度 6（有效）
     */
    @Test
    @DisplayName("T2 無效 (2,3,5) 9alice → INVALID_START")
    void t2_invalidStart() {
        assertEquals(UsernameValidator.INVALID_START, validator.validate("9alice"));
    }

    /*
     * 測試案例 T3：含不合法字元 (1,4,5)
     * 1) Input values：username = "Al#ce"
     * 2) expected result：INVALID_CHAR
     * 3) test program's result：INVALID_CHAR
     * 4) criteria analysis
     *    - 1：第一個字元 'A' 是英文字母（有效）
     *    - 4：含有 '#'（無效，本案例唯一的無效條件）
     *    - 5：長度 5（有效）
     */
    @Test
    @DisplayName("T3 無效 (1,4,5) Al#ce → INVALID_CHAR")
    void t3_invalidChar() {
        assertEquals(UsernameValidator.INVALID_CHAR, validator.validate("Al#ce"));
    }

    /*
     * 測試案例 T4：長度太短 (1,3,6)
     * 1) Input values：username = "Ab1"
     * 2) expected result：TOO_SHORT
     * 3) test program's result：TOO_SHORT
     * 4) criteria analysis
     *    - 1：第一個字元 'A' 是英文字母（有效）
     *    - 3：所有字元都是英文或數字（有效）
     *    - 6：長度 3，小於 4（無效，本案例唯一的無效條件）
     */
    @Test
    @DisplayName("T4 無效 (1,3,6) Ab1 → TOO_SHORT")
    void t4_tooShort() {
        assertEquals(UsernameValidator.TOO_SHORT, validator.validate("Ab1"));
    }

    /*
     * 測試案例 T5：長度太長 (1,3,7)
     * 1) Input values：username = "VeryLongName"
     * 2) expected result：TOO_LONG
     * 3) test program's result：TOO_LONG
     * 4) criteria analysis
     *    - 1：第一個字元 'V' 是英文字母（有效）
     *    - 3：所有字元都是英文字母（有效）
     *    - 7：長度 12，大於 10（無效，本案例唯一的無效條件）
     */
    @Test
    @DisplayName("T5 無效 (1,3,7) VeryLongName → TOO_LONG")
    void t5_tooLong() {
        assertEquals(UsernameValidator.TOO_LONG, validator.validate("VeryLongName"));
    }
}
