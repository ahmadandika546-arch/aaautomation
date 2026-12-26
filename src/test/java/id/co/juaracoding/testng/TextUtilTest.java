package id.co.juaracoding.testng;

import id.co.juaracoding.util.TextUtil;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TextUtilTest {

    @BeforeClass
    public void setUpClass() {
        System.out.println("=== Memulai Pengujian TextUtilTest ===");
    }

    @BeforeMethod
    public void setUpMethod() {
        System.out.println("-> Menjalankan skenario test...");
    }

    @Test
    public void is_palindrome_returns_true_for_racecar() {
        boolean actualResult = TextUtil.isPalindrome("racecar");
        Assert.assertTrue(actualResult, "Kata 'racecar' seharusnya terdeteksi sebagai palindrome");
    }

    // TEST GAGAL / NEGATIF: Menguji kata yang bukan palindrome agar mengembalikan
    // false
    @Test
    public void is_palindrome_returns_false_for_non_palindrome() {
        boolean actualResult = TextUtil.isPalindrome("juaracoding");
        Assert.assertFalse(actualResult, "Kata 'juaracoding' seharusnya BUKAN palindrome");
    }

    @Test
    public void count_vowels_returns_correct_count_for_normal_text() {
        int actualCount = TextUtil.countVowels("JuaraCoding");
        int expectedCount = 5;
        Assert.assertEquals(actualCount, expectedCount, "Jumlah huruf vokal pada 'JuaraCoding' seharusnya 5");
    }

    // TEST GAGAL / NEGATIF: Menguji input null dan string kosong agar menghasilkan
    // 0 vokal
    @Test
    public void count_vowels_returns_zero_for_null_or_empty_text() {
        Assert.assertEquals(TextUtil.countVowels(null), 0, "Input null seharusnya menghasilkan 0 vokal");
        Assert.assertEquals(TextUtil.countVowels(""), 0, "String kosong seharusnya menghasilkan 0 vokal");
    }
}