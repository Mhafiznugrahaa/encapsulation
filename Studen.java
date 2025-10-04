// Kelas Student dengan konsep Encapsulation
class Student {
    // Field dengan access modifier PRIVATE
    private String name;
    private int age;

    // Non-access modifier: final (nilai tetap) & static (milik class, bukan objek)
    private static final String SCHOOL = "SMK Negeri 1";

    // Getter (mengambil data)
    public String getName() {
        return name;
    }

    // Setter (mengatur data) dengan validasi
    public void setName(String name) {
        if (name != null && !name.isEmpty()) {
            this.name = name;
        } else {
            System.out.println("Nama tidak boleh kosong!");
        }
    }

    // Getter & Setter untuk age
    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age > 5 && age < 100) {
            this.age = age;
        } else {
            System.out.println("Umur tidak valid!");
        }
    }

    // Method dengan access modifier PROTECTED
    protected String getSchool() {
        return SCHOOL;
    }
}

// Main class

