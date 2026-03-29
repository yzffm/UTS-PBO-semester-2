// ========================= SUBCLASS 1: FILM =========================
// Class Film mewarisi (extends) class Media → Implementasi Inheritance
class Film extends Media {
    // ENKAPSULASI: Atribut genre dibuat PRIVATE
    private String genre; // Atribut tambahan khusus Film untuk menyimpan genre bertipe String

    // Constructor Film: menerima 3 parameter termasuk genre
    public Film(String judul, double rating, String genre) {
        super(judul, rating); // Memanggil constructor superclass Media untuk mengisi judul & rating
        setGenre(genre); // Menggunakan setter agar validasi genre berjalan
    } // Penutup constructor Film

    // ===== GETTER untuk genre =====
    public String getGenre() {
        return genre; // Mengembalikan nilai genre
    } // Penutup getter getGenre

    // ===== SETTER untuk genre DENGAN VALIDASI =====
    public void setGenre(String genre) {
        // Validasi: genre tidak boleh null atau kosong
        if (genre == null || genre.trim().isEmpty()) {
            System.out.println("[!] Genre tidak boleh kosong. Menggunakan default 'Unknown'.");
            this.genre = "Unknown"; // Isi dengan default jika invalid
        } else {
            this.genre = genre; // Jika valid, simpan ke atribut
        }
    } // Penutup setter setGenre

    // POLIMORFISME: Method Overriding - Menimpa method info() dari superclass
    @Override
    public void info() {
        super.info(); // Memanggil info() dari Media untuk cetak judul & rating
        System.out.println(" | Genre: " + genre); // Menambahkan genre lalu pindah baris (println)
    } // Penutup method info
} // Penutup class Film
