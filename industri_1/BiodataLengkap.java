package industri_1;
public class BiodataLengkap {
    public static void main(String[] args) {
        // Data biodata lengkap
        String namaLengkap = "Kiara Aletha";
        String namaPanggilan = "Kiara";
        String tempatLahir = "Sidoarjo"; 
        String tanggalLahir = "20 juni 2009";
        String jenisKelamin = "Perempuan";
        int umur = 15;
        String alamat = "Jl. Merdeka No. 10, Jakarta";
        float  tinggiBadan =150; // dalam cm
        double beratBadan =46.5;   // dalam kg
        String makananKesukaan = "buah";
        String minumanKesukaan = "machaa";

        // Menampilkan biodata
        System.out.println("=== BIODATA LENGKAP ===");
        System.out.println("Nama Lengkap       : " + namaLengkap);
        System.out.println("Nama Panggilan     : " + namaPanggilan);
        System.out.println("Tempat, Tanggal Lahir : " + tempatLahir + ", " + tanggalLahir);
        System.out.println("Jenis Kelamin      : " + jenisKelamin);
        System.out.println("Umur               : " + umur + " tahun");
        System.out.println("Alamat             : " + alamat);
        System.out.println("Tinggi Badan       : " + tinggiBadan + " cm");
        System.out.println("Berat Badan        : " + beratBadan + " kg");
        System.out.println("Makanan Kesukaan   : " + makananKesukaan);
        System.out.println("Minuman Kesukaan   : " + minumanKesukaan);
    }
}

