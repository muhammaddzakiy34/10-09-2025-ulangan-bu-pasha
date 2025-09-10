public class teacherTest {
    public static void main(String[] args) {
        // Membuat objek Teacher
        teacher t1 = new teacher("Budi", "Matematika", 5000000, 35);

        // Cetak data guru
        t1.print();

        // Uji setter
        t1.setSalary(5500000);
        t1.setAge(40);

        // Uji method tambahan
        t1.naikGaji(10); // naik gaji 10%

        // Cetak lagi setelah perubahan
        t1.print();
    }
}