import java.util.Scanner;

// ========================= CLASS UTAMA =========================
public class OOPMediaFilm {

    // ==================== POLIMORFISME: Method yang menerima parent type (Media)
    // ====================
    // Method ini bisa menerima Film, Series, atau Media apapun → Demonstrasi
    // Runtime Polymorphism
    public static void tampilkanInfo(Media media) {
        media.info(); // Akan memanggil versi info() sesuai tipe objek sebenarnya (Film/Series/Media)
    } // Penutup method tampilkanInfo

    // ==================== SORTING METHODS ====================

    // Method Bubble Sort berdasarkan Rating (Descending: tertinggi → terendah)
    public static void urutkanRating(Media[] daftarMedia) {
        int n = daftarMedia.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                // ENKAPSULASI: Menggunakan GETTER untuk akses rating (bukan akses langsung)
                if (daftarMedia[j].getRating() < daftarMedia[j + 1].getRating()) {
                    Media temp = daftarMedia[j];
                    daftarMedia[j] = daftarMedia[j + 1];
                    daftarMedia[j + 1] = temp;
                }
            }
        }
    } // Penutup method urutkanRating

    // Method Bubble Sort berdasarkan Genre (Ascending: A → Z secara alfabet)
    // NOTE: Hanya untuk Film/Series yang punya genre
    public static void urutkanGenre(Media[] daftarMedia) {
        int n = daftarMedia.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                String genre1 = "";
                String genre2 = "";

                // Cek tipe objek untuk akses genre (Film dan Series punya, Media tidak)
                if (daftarMedia[j] instanceof Film) {
                    genre1 = ((Film) daftarMedia[j]).getGenre(); // ENKAPSULASI: pakai getter
                } else if (daftarMedia[j] instanceof Series) {
                    genre1 = ((Series) daftarMedia[j]).getGenre();
                }

                if (daftarMedia[j + 1] instanceof Film) {
                    genre2 = ((Film) daftarMedia[j + 1]).getGenre();
                } else if (daftarMedia[j + 1] instanceof Series) {
                    genre2 = ((Series) daftarMedia[j + 1]).getGenre();
                }

                if (genre1.compareToIgnoreCase(genre2) > 0) {
                    Media temp = daftarMedia[j];
                    daftarMedia[j] = daftarMedia[j + 1];
                    daftarMedia[j + 1] = temp;
                }
            }
        }
    } // Penutup method urutkanGenre

    // ==================== SEARCHING METHODS ====================

    // Method Linear Search berdasarkan Judul (pencarian 1 hasil, case-insensitive)
    public static void cariJudul(Media[] daftarMedia, String judulDicari) {
        boolean ketemu = false;
        for (int i = 0; i < daftarMedia.length; i++) {
            // ENKAPSULASI: Menggunakan GETTER untuk akses judul
            if (daftarMedia[i].getJudul().equalsIgnoreCase(judulDicari)) {
                System.out.println("Media ditemukan pada urutan ke-" + (i + 1) + ":");
                daftarMedia[i].info(); // POLIMORFISME: akan panggil info() sesuai tipe objek
                ketemu = true;
                break;
            }
        }

        if (!ketemu) {
            System.out.println("Media dengan judul '" + judulDicari + "' tidak ditemukan.");
        }
    } // Penutup method cariJudul

    // Method Linear Search berdasarkan Genre (menampilkan SEMUA media dengan genre
    // yang sama)
    public static void cariGenre(Media[] daftarMedia, String genreDicari) {
        boolean ketemu = false;
        int urutanHasil = 1;

        System.out.println("Media dengan genre '" + genreDicari + "':");
        for (int i = 0; i < daftarMedia.length; i++) {
            String genre = "";

            // Cek tipe objek karena hanya Film dan Series yang punya genre
            if (daftarMedia[i] instanceof Film) {
                genre = ((Film) daftarMedia[i]).getGenre(); // ENKAPSULASI: pakai getter
            } else if (daftarMedia[i] instanceof Series) {
                genre = ((Series) daftarMedia[i]).getGenre();
            }

            if (genre.equalsIgnoreCase(genreDicari)) {
                System.out.print(urutanHasil + ". ");
                daftarMedia[i].info(); // POLIMORFISME: panggil versi info() yang sesuai
                ketemu = true;
                urutanHasil++;
            }
        }

        if (!ketemu) {
            System.out.println("  Tidak ada media dengan genre '" + genreDicari + "'.");
        }
    } // Penutup method cariGenre

    // Method Linear Search berdasarkan Rating Minimum
    public static void cariRating(Media[] daftarMedia, double ratingMinimum) {
        boolean ketemu = false;
        int urutanHasil = 1;

        System.out.println("Media dengan rating >= " + ratingMinimum + ":");
        for (int i = 0; i < daftarMedia.length; i++) {
            // ENKAPSULASI: Menggunakan GETTER untuk akses rating
            if (daftarMedia[i].getRating() >= ratingMinimum) {
                System.out.print(urutanHasil + ". ");
                daftarMedia[i].info(); // POLIMORFISME: panggil versi info() yang sesuai
                ketemu = true;
                urutanHasil++;
            }
        }

        if (!ketemu) {
            System.out.println("  Tidak ada media dengan rating >= " + ratingMinimum + ".");
        }
    } // Penutup method cariRating

    // ==================== METHOD MAIN ====================
    public static void main(String[] args) {

        // ---Inisiasi NAMA dan NIM untuk header program---//
        System.out.println("===============================================");
        System.out.println("Nama: Yusuf Maulana Arrosyid");
        System.out.println("NIM: 25051204426");
        System.out.println("PROGRAM PENGELOLAAN DATA FILM & SERIES (OOP)");
        System.out.println("===============================================");

        // ===== POLIMORFISME: Array bertipe PARENT (Media) berisi objek CHILD (Film &
        // Series) =====
        // Ini adalah RUNTIME POLYMORPHISM → tipe variabel Media, tapi objek sebenarnya
        // Film/Series
        Media[] daftarMedia = {
                new Film("Inception", 8.8, "Sci-Fi"), // Indeks 0
                new Film("The Conjuring", 7.5, "Horror"), // Indeks 1
                new Film("John Wick", 8.2, "Action"), // Indeks 2
                new Series("Stranger Things", 8.7, "Sci-Fi", 42), // Indeks 3 - Series!
                new Film("Toy Story", 8.3, "Animation"), // Indeks 4
                new Film("Interstellar", 8.6, "Sci-Fi"), // Indeks 5
                new Series("Breaking Bad", 9.5, "Crime", 62), // Indeks 6 - Series!
                new Film("Get Out", 7.7, "Horror"), // Indeks 7
                new Film("Avengers", 8.4, "Action"), // Indeks 8
                new Series("The Office", 9.0, "Comedy", 201) // Indeks 9 - Series!
        };

        // ---- Blok 1: Demonstrasi POLIMORFISME dengan method tampilkanInfo() ----
        System.out.println("\n=== DEMONSTRASI POLIMORFISME ===");

        // POLIMORFISME: Parent reference (Media) untuk child object (Film)
        Media contohFilm = new Film("The Matrix", 8.7, "Sci-Fi");
        System.out.print("Film: ");
        tampilkanInfo(contohFilm); // Akan panggil info() versi Film

        // POLIMORFISME: Parent reference (Media) untuk child object (Series)
        Media contohSeries = new Series("Game of Thrones", 9.3, "Fantasy", 73);
        System.out.print("Series: ");
        tampilkanInfo(contohSeries); // Akan panggil info() versi Series

        // ---- Blok 2: Tampilkan data asli sebelum proses sorting ----
        System.out.println("\n=== DATA SEBELUM DISORTING ===");
        for (Media m : daftarMedia)
            m.info(); // Foreach: panggil info() tiap elemen

        // ---- Blok 3: Sort berdasarkan rating lalu tampilkan hasilnya ----
        System.out.println("\n=== DATA SETELAH DISORTING (Berdasarkan Rating Tertinggi) ===");
        urutkanRating(daftarMedia);
        for (Media m : daftarMedia)
            m.info();

        // ---- Blok 4: Demonstrasi ENKAPSULASI dengan validasi setter ----
        System.out.println("\n=== DEMONSTRASI ENKAPSULASI (Validasi Input) ===");
        Film filmTest = new Film("Test Film", 5.0, "Drama");
        System.out.println("\n> Mencoba set rating invalid (15.0) untuk 'Test Film':");
        filmTest.setRating(15.0); // Akan ditolak oleh validasi setter
        System.out.println("  Rating setelah validasi: " + filmTest.getRating());

        System.out.println("\n> Mencoba set genre kosong untuk 'Test Film':");
        filmTest.setGenre(""); // Akan ditolak oleh validasi setter
        System.out.println("  Genre setelah validasi: " + filmTest.getGenre());

        // ---- Blok 5: Menu pencarian interaktif ----
        Scanner input = new Scanner(System.in);
        boolean lanjut = true;

        while (lanjut) {
            System.out.println("\n╔══════════════════════════════╗");
            System.out.println("║       MENU PENCARIAN         ║");
            System.out.println("╠══════════════════════════════╣");
            System.out.println("║  1. Cari berdasarkan Judul   ║");
            System.out.println("║  2. Cari berdasarkan Genre   ║");
            System.out.println("║  3. Cari berdasarkan Rating  ║");
            System.out.println("║  4. Keluar                   ║");
            System.out.println("╚══════════════════════════════╝");
            System.out.print("Pilihan kamu (1-4): ");

            int pilihan = 0;

            try {
                pilihan = Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("[!] Input tidak valid. Masukkan angka 1-4.");
                continue;
            }

            switch (pilihan) {

                case 1:
                    System.out.print("Masukkan judul media yang ingin dicari : ");
                    String judulCari = input.nextLine();
                    System.out.println("\n=== HASIL PENCARIAN ===");
                    cariJudul(daftarMedia, judulCari);
                    break;

                case 2:
                    urutkanGenre(daftarMedia);
                    System.out.print("Masukkan genre media yang ingin dicari  : ");
                    String genreCari = input.nextLine();
                    System.out.println("\n=== HASIL PENCARIAN ===");
                    cariGenre(daftarMedia, genreCari);
                    break;

                case 3:
                    System.out.print("Masukkan rating minimum (contoh: 8.0) : ");
                    double ratingCari = 0;

                    try {
                        ratingCari = Double.parseDouble(input.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("[!] Format rating tidak valid. Gunakan angka (contoh: 8.0).");
                        break;
                    }

                    System.out.println("\n=== HASIL PENCARIAN ===");
                    cariRating(daftarMedia, ratingCari);
                    break;

                case 4:
                    System.out.println("Terima kasih! Program selesai.");
                    lanjut = false;
                    break;

                default:
                    System.out.println("[!] Pilihan tidak tersedia. Masukkan angka 1-4.");
                    break;
            }

        } // Penutup while loop menu

        input.close(); // Tutup Scanner untuk menghindari resource leak
    } // Penutup method main
} // Penutup class OOPMediaFilm