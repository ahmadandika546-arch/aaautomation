package id.co.juaracoding.testng;

import id.co.juaracoding.util.Karyawan;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class KaryawanTest {

    Karyawan karyawan;

    @BeforeMethod
    public void setUp() {
        karyawan = new Karyawan("John Doe", 30, "Manager");
    }

    @Test
    public void set_and_get_nama_returns_correct_name() {
        karyawan.setNama("John Doe");
        Assert.assertEquals(karyawan.getNama(), "John Doe",
                "Nama seharusnya John Doe");
    }

    @Test
    public void set_and_get_jabatan_returns_correct_position() {
        karyawan.setJabatan("Manager");
        Assert.assertEquals(karyawan.getJabatan(), "Manager",
                "Jabatan seharusnya Manager");
    }

    @Test
    public void set_salary_returns_correct_salary() {
        karyawan.setSalary(5000.0);
        Assert.assertEquals(karyawan.getSalary(), 5000.0, 0.001,
                "Gaji seharusnya 5000.0");
    }

    @Test
    public void calculate_annual_salary_returns_correct_total() {
        karyawan.setSalary(5000.0);
        Assert.assertEquals(karyawan.calculateAnnualSalary(), 60000.0, 0.001,
                "Gaji tahunan seharusnya 60000.0");
    }

    // TEST GAGAL / NEGATIF: Menguji input gaji negatif agar melempar
    // IllegalArgumentException
    @Test(expectedExceptions = IllegalArgumentException.class)
    public void set_negative_salary_throws_illegal_argument_exception() {
        karyawan.setSalary(-1000.0);
    }

    @Test
    public void calculate_tax_returns_correct_tax() {
        karyawan.setSalary(5000.0);
        Assert.assertEquals(karyawan.calculateTax(), 500.0, 0.001,
                "Pajak seharusnya 500.0");
    }
}