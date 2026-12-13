package tw.edu.testing;

public class RegistrationValidator {

    /**
     * 驗證註冊密碼與分數調整值是否同時符合有效範圍：
     * 1. password 不可為 null，長度（字元筆數）須介於 [4, 6]，且至少含 1 個英文字母與 1 個數字
     * 2. scoreAdjustment 須介於 [-1.0, +1.0]
     */
    public boolean isValidRegistration(String password, double scoreAdjustment) {
        if (password == null) {
            return false;
        }
        if (password.length() < 4 || password.length() > 6) {
            return false;
        }
        if (scoreAdjustment < -1.0 || scoreAdjustment > 1.0) {
            return false;
        }

        boolean hasLetter = false;
        boolean hasDigit = false;
        int index = 0;

        while (index < password.length()) {
            char ch = password.charAt(index);
            if ((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z')) {
                hasLetter = true;
            }
            if (ch >= '0' && ch <= '9') {
                hasDigit = true;
            }
            index++;
        }

        return hasLetter && hasDigit;
    }
}