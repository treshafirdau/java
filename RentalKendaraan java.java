import java.util.Scanner;

public class RentalKendaraan {

    static Scanner input = new Scanner(System.in);
    static String[] nama = {
        "Toyota Avanza", "Honda Brio", "Honda Beat",
        "Yamaha R15", "Kawasaki Ninja" ,"BMW M4"
    };
    static String[] jenis = {
        "Mobil", "Mobil", "Motor", "Motor", "Motor","Mobil"
    };
    static String[] info = {
        "7 kursi", "5 kursi", "Matic", "Sport", "Sport" ,"4 kursi"
    };
    static int[] harga = {
        350000, 300000, 80000, 150000, 200000 ,400000000
    };
    static int[] unit = {3, 0, 5, 2, 2};
    static String[] kondisi = {
        "Baik", "Baik", "Baik", "Rusak", "Baik" ,"baik"
    };
    static int berhasil = 0;
    static int gagal = 0;
    static int pendapatan = 0;
    public static void main(String[] args) {
        System.out.print("Nama petugas: ");
        String petugas = input.nextLine(); {
            
        }

        int pilih;

        do {
            System.out.println("\n=== RENTAL KENDARAAN ===");
            System.out.println("Petugas: " + petugas);
            System.out.println("1. Daftar kendaraan");
            System.out.println("2. Sewa kendaraan");
            System.out.println("3. Rekap transaksi");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            pilih = input.nextInt();
            input.nextLine();

            switch(pilih) {
                case 1:
                    tampilkanDaftar();
                    break;
                case 2:
                    sewaKendaraan();
                    break;
                case 3:
                    tampilkanRekap();
                    break;
                case 0:
                    System.out.println("Selesai.");
                    break;
                default:
                    System.out.println("Pilihan tidak tersedia.");
            }
        } while (pilih != 0);

        input.close();
    }
    static void tampilkanDaftar() {
        System.out.println("\nDAFTAR KENDARAAN");
        System.out.printf("%-3s %-18s %-7s %-9s %-12s %-5s %-8s%n",
                "No", "Nama", "Jenis", "Info", "Harga/Hari", "Unit", "Kondisi");

        for (int i = 0; i < nama.length; i++) {
            System.out.printf("%-3d %-18s %-7s %-9s Rp%-10d %-5d %-8s%n",
                    i + 1, nama[i], jenis[i], info[i],
                    harga[i], unit[i], kondisi[i]);
        }
    }
    static int hitungBiaya(int harga, int hari) {
        int total = harga * hari;

        if (hari >= 5) {
            total = total - (total * 10 / 100);
        }

        return total;
    }
    static int hitungBiaya(int harga, int hari, int tambahan) {
        int total = (harga + tambahan) * hari;
        if (hari >= 5) {
            total = total - (total * 10 / 100);
        }
        return total;
    }
    static String cekSyarat(int indeks, int hari) {
        if (unit[indeks] == 0) {
            return "Unit kendaraan tidak tersedia";
        } else if (!kondisi[indeks].equals("Baik")) {
            return "Kondisi kendaraan tidak layak";
        } else if (hari < 1 || hari > 30) {
            return "Jumlah hari sewa tidak valid";
        }
        return "OK";
    }
    static void sewaKendaraan() {
        System.out.print("\nNama pelanggan: ");
        String pelanggan = input.nextLine();

        System.out.print("Nomor kendaraan: ");
        int nomor = input.nextInt();

        System.out.print("Lama sewa (hari): ");
        int hari = input.nextInt();
        input.nextLine();

        if (nomor < 1 || nomor > nama.length) {
            gagal++;
            System.out.println("Pelanggan : " + pelanggan);
            System.out.println("Status    : GAGAL");
            System.out.println("Alasan    : Nomor kendaraan tidak valid");
            return;
        }

        int indeks = nomor - 1;
        String cek = cekSyarat(indeks, hari);

        System.out.println("\nPelanggan : " + pelanggan);
        System.out.println("Kendaraan : " + nama[indeks] + " (" +
                jenis[indeks] + ", " + info[indeks] + ")");

        if (!cek.equals("OK")) {
            gagal++;
            System.out.println("Status    : GAGAL");
            System.out.println("Alasan    : " + cek);
        } else {
            int tambahan = 0;

            if (jenis[indeks].equals("Mobil") && info[indeks].equals("7 kursi")) {
                tambahan = 50000;
            } else if (jenis[indeks].equals("Motor") && info[indeks].equals("Sport")) {
                tambahan = 25000;
            }

            int total;
            if (tambahan == 0) {
                total = hitungBiaya(harga[indeks], hari);
            } else {
                total = hitungBiaya(harga[indeks], hari, tambahan);
            }

            unit[indeks]--;
            berhasil++;
            pendapatan = pendapatan + total;

            System.out.println("Status    : BERHASIL");
            System.out.println("Total     : Rp" + total);
            System.out.println("Sisa unit : " + unit[indeks]);

            if (hari >= 5) {
                System.out.println("Diskon    : 10%");
            }
        }
    }
    static void tampilkanRekap() {
        System.out.println("\n=== REKAP TRANSAKSI ===");
        System.out.println("Transaksi berhasil : " + berhasil);
        System.out.println("Transaksi gagal    : " + gagal);
        System.out.println("Total pendapatan   : Rp" + pendapatan);
    }
}