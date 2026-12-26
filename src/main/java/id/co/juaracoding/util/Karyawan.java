package id.co.juaracoding.util;

public class Karyawan {

    private String nama;
    private int umur;
    private String jabatan;
    private double salary;

    public Karyawan(String nama, int umur, String jabatan) {
        this.nama = nama;
        this.umur = umur;
        this.jabatan = jabatan;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public int getUmur() {
        return umur;
    }

    public void setUmur(int umur) {
        this.umur = umur;
    }

    public String getJabatan() {
        return jabatan;
    }

    public void setJabatan(String jabatan) {
        this.jabatan = jabatan;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        if (salary < 0) {
            throw new IllegalArgumentException("Gaji tidak boleh negatif");
        }
        this.salary = salary;
    }

    public double calculateAnnualSalary() {
        return salary * 12;
    }

    public double calculateTax() {
        return salary * 0.10;
    }
}