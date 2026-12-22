package Pemrograman_11;
import java.util.Scanner;

public class quiz {

    static String[] nama ={"Toyota Avanza","Honda Brio","Honda Beat","Yamaha R15","Kawasaki Ninja"};
    static String[] jenis = {"Mobil","Mobil","Motor","Motor","Motor"};
    static String[] info = {"7 kursi","5 kursi","Matic","Sport","Sport"};
    static int[] harga = {350000,300000,80000,150000,200000};
    static int[] unit = {3,0,5,2,2};
    static String[] kondisi = {"Baik","Baik","Baik","Rusak","Baik"};

    static int berhasil = 0;
    static int gagal = 0;
    static int pendapatan = 0;

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Nama Petugas: ");
        String petugas = in.nextLine();

        int menu;
        do {
            System.out.println("\n=== RENTAL KENDARAAN (Petugas: " + petugas + ") ===");
            System.out.println("1. Daftar Kendaraan");
            System.out.println("2. Sewa Kendaraan");
            System.out.println("3. Rekap Transaksi");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            menu = in.nextInt();
            in.nextLine();

            switch (menu) {
                case 1:
                    tampilkanDaftar();
                    break;
                case 2:
                    System.out.print("Nama Pelanggan      : ");
                    String pelanggan = in.nextLine();
                    System.out.print("Nomor Kendaraan     : ");
                    int no = in.nextInt();
                    System.out.print("Lama sewa (hari)    : ");
                    int hari = in.nextInt();
                    in.nextLine();

                if (no < 1 || no > 5) {
                    gagal++;
                    System.out.println("Pelanggan       : " + pelanggan);
                    System.out.println("Status          : GAGAL");
                    System.out.println("Alasan          : Nomor kendaraan tidak valid");
                    break;
                }

                int idx = no - 1;
                String cekHasil = cekSyarat(idx, hari);

                System.out.println("Pelanggan   : " + pelanggan);
                System.out.println("Kendaraan   : " + nama[idx] + " (" + jenis[idx] + ", " + info[idx] + ")");

                if (cekHasil.equals("OK")) {
                    int total = 0;

                    if (info[idx].equals("7 kursi")) {
                        total = hitungBiaya(harga[idx], hari, 50000);
                    } else if (info[idx].equals("Sport")) {
                        total = hitungBiaya(harga[idx], hari, 25000);
                    } else {
                        total = hitungBiaya(harga[idx], hari);
                    }

                    unit[idx]--;
                    berhasil++;
                    pendapatan += total;

                    System.out.println("Status      : BERHASIL");
                    System.out.println("Total       : Rp" + total);
                    System.out.println("Sisa unit   : " + unit[idx]);
                } else {
                    gagal++;
                    System.out.println("Status      : GAGAL");
                    System.out.println("Alasan      : " + cekHasil);
                }
                break;
                case 3:
                    tampilkanRekap();
                    break;
                case 0:
                    System.out.println("Selesai");
                    break;
                default:
                    System.out.println("Menu tidak tersedia");
            }
        } while (menu != 0);

        in.close();
    }

    static void tampilkanDaftar() {
        System.out.printf("%-4s %-15s %-7s %-9s %-9s %-5s %-8s%n",
            "No", "Nama", "Jenis", "Info", "Harga", "Unit", "Kondisi");
        for (int i = 0; i < nama.length; i++) {
            System.out.printf("%-4d %-15s %-7s %-9s %-9d %-5d %-8s%n",
            (i + 1), nama[i], jenis[i], info[i], harga[i], unit[i], kondisi[i]);
        }
    }

    static int hitungBiaya(int harga, int hari) {
        int total = harga * hari;
        if (hari >= 5) {
           total = total - (int) (total * 0.10);
        }
        return total;
    }

    static int hitungBiaya(int harga, int hari, int tambahan) {
        int total = (harga + tambahan) * hari;
        if (hari >= 5) {
            total = total - (int) (total * 0.10);
        }
        return total;
    }

    static String cekSyarat(int indeks, int hari) {
        if (unit[indeks] <= 0) {
            return "Unit kendaraan tidak tersedia";
        }
        if (!kondisi[indeks].equals("Baik")) {
            return "Kondisi kendaraan tidak layak";
        }
        if (hari < 1 || hari > 30) {
            return "Jumlah hari sewa tidak valid";
        }
        return "OK";
    }

    static void tampilkanRekap() {
        System.out.println("=== REKAP TRANSAKSI ===");
        System.out.printf("%-20s: %d%n", "Transaksi berhasil", berhasil);
        System.out.printf("%-20s: %d%n", "Transaksi gagal", gagal);
        System.out.printf("%-20s: Rp%d%n", "Total pendapatan", pendapatan);
    }


}
