
public class kelasMain {
    public static void main(String[] args) {
        Student s1 = new Student();

        // Menggunakan setter (tidak bisa langsung akses s1.name karena private)
        s1.setName("Rani");
        s1.setAge(18);

        // Mengambil nilai dengan getter
        System.out.println("Nama: " + s1.getName());
        System.out.println("Umur: " + s1.getAge());
        System.out.println("Sekolah: " + s1.getSchool());
    }
}

