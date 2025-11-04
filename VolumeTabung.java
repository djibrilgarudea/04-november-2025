public class VolumeTabung {
    public static void main(String[] args) {
    }
    // Fungsi untuk menghitung volume tabung
    // Parameter: jariJari (double), tinggi (double)
    public static double hitungVolume(double jariJari, double tinggi) {
        double volume = Math.PI * jariJari * jariJari * tinggi;
        return volume;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input dari pengguna
        System.out.print("Masukkan jari-jari tabung (cm): ");
        double r = input.nextDouble();

        System.out.print("Masukkan tinggi tabung (cm): ");
        double t = input.nextDouble();

        // Panggil fungsi untuk menghitung volume
        double volume = hitungVolume(r, t);

        // Tampilkan hasil
        System.out.println("\n=== HASIL PERHITUNGAN ===");
        System.out.println("Jari-jari tabung : " + r + " cm");
        System.out.println("Tinggi tabung    : " + t + " cm");
        System.out.printf("Volume tabung    : %.2f cm³\n", volume);

        input.close();
    }
}

    

