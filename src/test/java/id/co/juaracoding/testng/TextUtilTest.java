package id.co.juaracoding.testng;

import id.co.juaracoding.util.TextUtil;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TextUtilTest {

    @BeforeClass
    public void setUpClass() {
        System.out.println("Memulai suite test TextUtilTest...");
    }

    @BeforeMethod
    public void setUpMethod() {
        System.out.println("Menyiapkan skenario test...");
    }

    @AfterMethod
    public void tearDownMethod() {
        System.out.println("Selesai menjalankan skenario test.");
    }

    @Test
    public void is_palindrome_returns_true_for_racecar() {
        boolean result = TextUtil.isPalindrome("racecar");
        Assert.assertTrue(
                result,
                "kata 'racecar' seharusnya terdeteksi sebagai palindrome");
    }

    @Test
    public void is_palindrome_returns_false_for_null() {
        boolean result = TextUtil.isPalindrome(null);
        Assert.assertFalse(
                result,
                "input null pada isPalindrome seharusnya mengembalikan false");
    }

    @Test
    public void count_vowels_returns_correct_count_for_normal_text() {
        int vowelCount = TextUtil.countVowels("juaracoding");
        Assert.assertEquals(
                vowelCount,
                5,
                "jumlah vokal pada 'juaracoding' seharusnya 5");
    }

    @Test
    public void count_vowels_returns_zero_for_empty_string() {
        int vowelCount = TextUtil.countVowels("");
        Assert.assertEquals(
                vowelCount,
                0,
                "jumlah vokal pada string kosong seharusnya 0");
    }
}