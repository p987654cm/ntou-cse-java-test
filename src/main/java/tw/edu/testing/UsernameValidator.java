package tw.edu.testing;

/**
 * 作業七：等價分割（Equivalence Partition）的受測程式。
 *
 * 帳號規則：
 *   1. 長度 4～10 個字元
 *   2. 第一個字元必須是英文字母（A-Z、a-z）
 *   3. 所有字元只能是英文字母、數字或底線（_）
 */
public class UsernameValidator {

    public static final String VALID = "VALID";
    public static final String TOO_SHORT = "TOO_SHORT";
    public static final String TOO_LONG = "TOO_LONG";
    public static final String INVALID_START = "INVALID_START";
    public static final String INVALID_CHAR = "INVALID_CHAR";

    public String validate(String username) {
        int length = username.length();
        if (length < 4) {
            return TOO_SHORT;
        }
        if (length > 10) {
            return TOO_LONG;
        }
        if (!isLetter(username.charAt(0))) {
            return INVALID_START;
        }
        int i = 0;
        while (i < length) {
            char c = username.charAt(i);
            if (!isLetter(c) && !(c >= '0' && c <= '9') && c != '_') {
                return INVALID_CHAR;
            }
            i++;
        }
        return VALID;
    }

    private boolean isLetter(char c) {
        return (c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z');
    }
}
