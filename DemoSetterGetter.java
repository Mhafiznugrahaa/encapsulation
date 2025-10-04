class Siswa {
    // variabel (field) dibuat private agar tidak bisa diakses langsung
    private String nama;
    private int umur;

    // SETTER → untuk mengubah nilai
    public void setNama(String n) {
        nama = n;
    }

    public void setUmur(int u) {
        if (u > 5 && u < 100) {   // validasi sederhana
            umur = u;
        } else {
            System.out.println("Umur tidak valid!");
        }
    }

    // GETTER → untuk mengambil nilai
    public String getNama() {
        return nama;
    }

    public int getUmur() {
        return umur;
    }
}

public class DemoSetterGetter {
    public static void main(String[] args) {
        Siswa s1 = new Siswa();

        // isi data dengan setter
        s1.setNama("Budi");
        s1.setUmur(17);

        // ambil data dengan getter
        System.out.println("Nama: " + s1.getNama());
        System.out.println("Umur: " + s1.getUmur());
    }
}
