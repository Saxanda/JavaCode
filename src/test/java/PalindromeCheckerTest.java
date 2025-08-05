import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.AssertionsKt;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PalindromeCheckerTest {

    @Test
    void isPalindrome_True() {
        final var str = "Red rum, sir, is murder";
        final var result = PalindromeChecker.isPalindrome(str);
        assertTrue(result);

    }
    @Test
    void isPalindrome_False() {
        final var str = "aple";
        final var result = PalindromeChecker.isPalindrome(str);
        assertFalse(result);

    }
}