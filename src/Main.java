package resep2;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ResepManager manager = new ResepManager();
        int pilih;

        while (true) {
            System.out.println("=== APLIKASI RESEP2 ===");
            System.out.println("1. Tambah Resep");
            System.out.println("2. Lihat Semua Resep");
            System.out.println("3. Hapus Resep");
            System.out.println("4. Edit Resep");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilih = Integer.parseInt(sc.nextLine());

            switch (pilih) {

                case 1:
                    System.out.print("Nama Resep: ");
                    String nama = sc.nextLine();
                    System.out.print("Bahan: ");
                    String bahan = sc.nextLine();
                    System.out.print("Langkah: ");
                    String langkah = sc.nextLine();
                    manager.addResep(new Resep(nama, bahan, langkah));
                    System.out.println("Resep ditambahkan!\n");
                    break;

                case 2:
                    System.out.println("\n=== DAFTAR RESEP ===");
                    int no = 1;
                    for (Resep r : manager.getAllResep()) {
                        System.out.println("Resep #" + no++);
                        System.out.println(r);
                    }
                    break;

                case 3:
                    System.out.print("Hapus resep nomor: ");
                    int h = Integer.parseInt(sc.nextLine()) - 1;
                    manager.deleteResep(h);
                    System.out.println("Resep dihapus!\n");
                    break;

                case 4:
                    System.out.print("Edit resep nomor: ");
                    int e = Integer.parseInt(sc.nextLine()) - 1;

                    Resep lama = manager.getResep(e);
                    if (lama == null) {
                        System.out.println("Nomor tidak valid!\n");
                        break;
                    }

                    System.out.println("Nama (" + lama.getNama() + "): ");
                    String nBaru = sc.nextLine();
                    if (nBaru.trim().isEmpty()) nBaru = lama.getNama();

                    System.out.println("Bahan (enter untuk tidak mengubah): ");
                    String bBaru = sc.nextLine();
                    if (bBaru.trim().isEmpty()) bBaru = lama.getBahan();

                    System.out.println("Langkah (enter untuk tidak mengubah): ");
                    String lBaru = sc.nextLine();
                    if (lBaru.trim().isEmpty()) lBaru = lama.getLangkah();

                    manager.updateResep(e, new Resep(nBaru, bBaru, lBaru));
                    System.out.println("Resep diperbarui!\n");
                    break;

                case 0:
                    System.out.println("Keluar...");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Menu tidak tersedia!\n");
            }
        }
    }
}
