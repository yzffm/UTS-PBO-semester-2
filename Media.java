// ========================= SUPERCLASS =========================
// Class Media sebagai blueprint umum untuk semua jenis media
class Media {
    // ENKAPSULASI: Atribut dibuat PRIVATE agar tidak bisa diakses langsung dari
    // luar class
    private String judul; // Atribut untuk menyimpan judul media bertipe String
    private double rating; // Atribut untuk menyimpan nilai rating bertipe double (angka desimal)

    // Constructor Media: otomatis dipanggil saat objek Media (atau turunannya)
    // dibuat
    public Media(String judul, double rating) {
        // Menggunakan SETTER agar validasi otomatis berjalan
        setJudul(judul); // Validasi judul tidak boleh kosong
        setRating(rating); // Validasi rating harus 0-10
    } // Penutup constructor Media

    // ===== GETTER (untuk membaca nilai atribut private) =====
    public String getJudul() {
        return judul; // Mengembalikan nilai judul
    } // Penutup getter getJudul

    public double getRating() {
        return rating; // Mengembalikan nilai rating
    } // Penutup getter getRating

    // ===== SETTER (untuk mengubah nilai atribut private DENGAN VALIDASI) =====
    public void setJudul(String judul) {
        // Validasi: judul tidak boleh null atau kosong
        if (judul == null || judul.trim().isEmpty()) {
            System.out.println("[!] Judul tidak boleh kosong. Menggunakan default 'Unknown'.");
            this.judul = "Unknown"; // Isi dengan default jika invalid
        } else {
            this.judul = judul; // Jika valid, simpan ke atribut
        }
    } // Penutup setter setJudul

    public void setRating(double rating) {
        // Validasi: rating harus antara 0.0 sampai 10.0
        if (rating < 0.0 || rating > 10.0) {
            System.out.println("[!] Rating harus antara 0.0 - 10.0. Menggunakan default 0.0.");
            this.rating = 0.0; // Isi dengan default jika invalid
        } else {
            this.rating = rating; // Jika valid, simpan ke atribut
        }
    } // Penutup setter setRating

    // Method info sebagai base yang bisa di-override oleh subclass
    public void info() {
        // Mencetak judul (diformat 30 karakter agar rapi) dan rating tanpa newline
        System.out.print("Judul: " + String.format("%-30s", judul) + " | Rating: " + rating);
    } // Penutup method info
} // Penutup class Media
