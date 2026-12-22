import java.util.Scanner;

public class QuizzHabib {
    //data kendaraan 
    static String[] kendaraan = {
        "Toyota Avanza","Honda Brio","Honda Beat","Yamaha R15","Kawasaki Ninja"};
    static String[] jenis = {
        "Mobil","Mobil","Motor","Motor","Motor"};
    static String[] info = {
        "7 kursi","5 kursi","Matic","Sport","Sport"};
    static int[] harga = {
        350000,300000,80000,150000,200000};
    static int[] unit = {
        3, 0, 5, 2, 2};
    static String[] kondisi = {
        "Baik","Baik","Baik","Rusak","Baik"};

    //transaksi  
    static int transaksiBerhasil = 0;
    static int transaksiGagal = 0;
    static int totalPendapatan = 0;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Nama petugas: ");
        String petugas = input.nextLine();
        System.out.println();
        tampilkanDaftar();

        int pilihan;
        do {
            System.out.println("\n=== RENTAL KENDARAAN (Petugas: " + petugas + ") ===");
            System.out.println("1. Daftar kendaraan");
            System.out.println("2. Sewa kendaraan");
            System.out.println("3. Rekap transaksi");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    tampilkanDaftar();
                    break;
                case 2: 
                    sewaKendaraan(input);
                    break;
                case 3:
                    tampilkanRekap();
                    break;
                case 0:
                    System.out.println("Selesai.");
                    break;
                default:
                    System.out.println("Pilihan menu tidak valid.");
            }
        } while (pilihan != 0);

        input.close();
    }
//daftar
    public static void tampilkanDaftar() {
        System.out.printf("%-4s%-16s%-7s%-9s%-10s%-6s%s%n",
                "No","Nama","Jenis","Info","Harga","Unit","Kondisi");
        for (int i = 0; i < kendaraan.length; i++) {
            System.out.printf("%-4d%-16s%-7s%-9s%-10d%-6d%s%n",
                    (i + 1), kendaraan[i], jenis[i], info[i], harga[i], unit[i], kondisi[i]);
        }
    }

    public static int hitungBiaya(int hargaPerHari, int hari) {
        return hitungBiaya(hargaPerHari, hari, 0);
    }

    public static int hitungBiaya(int hargaPerHari, int hari, int tambahan) {
        int total = (hargaPerHari + tambahan) * hari;
        if (hari >= 5) {
            int diskon = total * 10 / 100;
            total = total - diskon;
        }
        return total;
    }

    public static int hitungTambahan(int indeks) {
        if (jenis[indeks].equalsIgnoreCase("Mobil")) {
            int kursi = Integer.parseInt(info[indeks].split(" ")[0]);
            if (kursi >= 7) {
                return 50000; 
            } 
        } else  if (jenis[indeks].equalsIgnoreCase("Motor")) {
            if (info[indeks].equalsIgnoreCase("Sport")) {
                return 25000;
            }
        }
        return 0;
    }

    public static String cekSyarat(int indeks, int hari) {
        if (indeks < 0 || indeks >= kendaraan.length) {
            return "Nomor kendaraan tidak valid";
        }
        if (unit[indeks] <= 0) {
            return "Unit kendaraan tidak tersedia";
        }
        if (!kondisi[indeks].equalsIgnoreCase("Baik")) {
            return "Kondisi kendaraan tidak layak";
        }
        if (hari < 1 || hari > 30) {
            return "Jumlah hari sewa tidak valid";
        }
        return "OK";
    }

    public static void sewaKendaraan(Scanner input) {
        System.out.print("Nama pelanggan  : ");
        String pelanggan = input.nextLine();
        System.out.print("Nomor kendaraan : ");
        int nomor = input.nextInt();
        System.out.print("Lama sewa (hari): ");
        int hari = input.nextInt();
        input.nextLine();

        int indeks = nomor - 1;
        String hasil = cekSyarat(indeks, hari);

        System.out.println("Pelanggan : " + pelanggan);
        if (indeks >= 0 && indeks < kendaraan.length) {
            System.out.println("Kendaraan : " + kendaraan[indeks] + " (" + jenis[indeks] + ", " + info[indeks] + ")");
        } else {
            System.out.println("Kendaraan : -");
        }

        if (hasil.equals("OK")) {
            int tambahan = hitungTambahan(indeks);
            int total = (tambahan > 0)
                    ? hitungBiaya(harga[indeks], hari, tambahan)
                    : hitungBiaya(harga[indeks], hari);

            unit[indeks]--;
            transaksiBerhasil++;
            totalPendapatan += total;

            System.out.println("Status    : BERHASIL");
            System.out.println("Total     : Rp" + total);
            System.out.println("Sisa unit : " + unit[indeks]);
        } else {
            transaksiGagal++;
            System.out.println("Status    : GAGAL");
            System.out.println("Alasan    : " + hasil);
        }
    }

    public static void tampilkanRekap() {
        System.out.println("=== REKAP TRANSAKSI ===");
        System.out.println("Transaksi berhasil : " + transaksiBerhasil);
        System.out.println("Transaksi gagal    : " + transaksiGagal);
        System.out.println("Total pendapatan   : Rp" + totalPendapatan);
    }
}