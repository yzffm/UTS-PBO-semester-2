// ========================= SUBCLASS 2: SERIES =========================
// Class Series mewarisi (extends) class Media → Mendemonstrasikan POLIMORFISME lebih jelas
class Series extends Media {
    // ENKAPSULASI: Atribut dibuat PRIVATE
    private String genre; // Atribut untuk menyimpan genre series
    private int jumlahEpisode; // Atribut tambahan khusus Series untuk jumlah episode

    // Constructor Series: menerima 4 parameter
    public Series(String judul, double rating, String genre, int jumlahEpisode) {
        super(judul, rating); // Memanggil constructor superclass Media
        setGenre(genre); // Menggunakan setter agar validasi berjalan
        setJumlahEpisode(jumlahEpisode); // Menggunakan setter dengan validasi
    } // Penutup constructor Series

    // ===== GETTER =====
    public String getGenre() {
        return genre;
    }

    public int getJumlahEpisode() {
        return jumlahEpisode;
    }

    // ===== SETTER DENGAN VALIDASI =====
    public void setGenre(String genre) {
        if (genre == null || genre.trim().isEmpty()) {
            System.out.println("[!] Genre tidak boleh kosong. Menggunakan default 'Unknown'.");
            this.genre = "Unknown";
        } else {
            this.genre = genre;
        }
    }

    public void setJumlahEpisode(int jumlahEpisode) {
        // Validasi: jumlah episode harus positif
        if (jumlahEpisode <= 0) {
            System.out.println("[!] Jumlah episode harus lebih dari 0. Menggunakan default 1.");
            this.jumlahEpisode = 1;
        } else {
            this.jumlahEpisode = jumlahEpisode;
        }
    }

    // POLIMORFISME: Method Overriding - Versi info() khusus untuk Series
    @Override
    public void info() {
        super.info(); // Cetak judul & rating dari Media
        System.out.println(" | Genre: " + genre + " | Episode: " + jumlahEpisode);
    } // Penutup method info
} // Penutup class Series
