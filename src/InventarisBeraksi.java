import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class InventarisBeraksi {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== SISTEM MANAJEMEN INVENTARIS RPG ===");
        System.out.print("Berapa banyak item yang ingin dimasukkan ke gudang? : ");

        int jumlah = 0;
        
        try {
            jumlah = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Error: Jumlah harus berupa angka bulat! Set default ke 2.");
            jumlah = 2;
        }

        ItemGame[] gudangItem = new ItemGame[jumlah];

        for (int i = 0; i < gudangItem.length; i++) {
            System.out.println("\n--- Input Item ke-" + (i + 1) + " ---");
            System.out.print("Pilih Jenis (1. Senjata / 2. Armor): ");
            String pilihan = scanner.nextLine();

            try {
                System.out.print("Masukkan ID Item (Misal: SNW01 / DRG01): ");
                String id = scanner.nextLine();
                System.out.print("Masukkan Nama Item: ");
                String nama = scanner.nextLine();
                System.out.print("Masukkan Rarity (Common/Rare/Legendary): ");
                String rarity = scanner.nextLine();
                System.out.print("Masukkan Minimal Level: ");
                int level = Integer.parseInt(scanner.nextLine());

                if (pilihan.equals("1")) {
                    System.out.print("Masukkan Attack Power: ");
                    int atk = Integer.parseInt(scanner.nextLine());
                    System.out.print("Masukkan Tipe Serang (Melee/Ranged): ");
                    String tipe = scanner.nextLine();

                    gudangItem[i] = new Senjata(id, nama, rarity, level, atk, tipe);
                } else if (pilihan.equals("2")) {
                    System.out.print("Masukkan Defense Power: ");
                    int def = Integer.parseInt(scanner.nextLine());
                    System.out.print("Masukkan Slot Armor (Dada/Kepala/Tangan): ");
                    String slot = scanner.nextLine();

                    gudangItem[i] = new Armor(id, nama, rarity, level, def, slot);
                } else {
                    System.out.println("Pilihan tidak valid, dialihkan ke item kosong.");
                    gudangItem[i] = new Senjata(id, "Item Rusak", "Common", 1, 0, "Melee");
                }
            } catch (NumberFormatException e) {
                System.out.println("Terjadi kesalahan input angka! Item di-reset ke default.");
                gudangItem[i] = new Senjata("ERR", "Gagal Input", "Common", 1, 0, "Melee");
            }
        }

        System.out.println("\n=== DAFTAR ITEM DI GUDANG ===");
        for (ItemGame item : gudangItem) {
            System.out.println(item.tampilkanDetail());
            System.out.println("------------------------");
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("laporan_inventaris.txt"))) {
            for (ItemGame item : gudangItem) {
                writer.write(item.tampilkanDetail());
                writer.newLine();
                writer.write("------------------------");
                writer.newLine();
            }
            System.out.println("\nLaporan berhasil disimpan ke laporan_inventaris.txt");
        } catch (IOException e) {
            System.out.println("Gagal menyimpan laporan ke file: " + e.getMessage());
        }

        scanner.close();
    }
}