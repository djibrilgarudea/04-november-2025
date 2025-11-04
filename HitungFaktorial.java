public class HitungFaktorial {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input bilangan dari pengguna
        System.out.print("Masukkan bilangan bulat positif: ");
        int n = input.nextInt();

        // Validasi agar bilangan tidak negatif
        if (n < 0) {
            System.out.println("Maaf, bilangan harus positif!");
        } else {
            long faktorial = 1; // gunakan long untuk menampung hasil besar

            // Perulangan untuk menghitung faktorial
            for (int i = 1; i <= n; i++) {
                faktorial *= i;
            }

            // Tampilkan hasil
            System.out.println("Faktorial dari " + n + " adalah: " + faktorial);
        }

        input.close();
    }
}

    

