package pkgabstract.pkgclass.dan.pkginterface;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        ArrayList<LibraryItem> items = new ArrayList<>();
        items.add(new Book("Clean Code", 2008, "Robert C. Martin"));
        items.add(new Magazine("National Geographic", 2023, "Januari"));
        items.add(new DigitalMedia("Data Science Series", 2021, "500MB", "PDF"));

        int pilihItem;

        do {
            System.out.println("\n=== Sistem Perpustakaan ===");
            System.out.println("Daftar Item:");

            for (int i = 0; i < items.size(); i++) {
                System.out.println((i + 1) + ". " + items.get(i).title + " (" + items.get(i).year + ")");
            }

            System.out.print("\nPilih item (1-3) atau 0 untuk keluar: ");
            pilihItem = input.nextInt();

            if (pilihItem == 0) break;
            if (pilihItem < 1 || pilihItem > items.size()) {
                System.out.println("Pilihan tidak valid.");
                continue;
            }

            LibraryItem selected = items.get(pilihItem - 1);
            selected.showInfo();

            if (selected instanceof Borrowable borrowable) {
                System.out.println("\nAksi:");
                System.out.println("1. Pinjam");
                System.out.println("2. Kembalikan");
                System.out.print("Masukkan pilihan: ");
                int aksi = input.nextInt();

                switch (aksi) {
                    case 1 -> borrowable.borrow();
                    case 2 -> borrowable.returnItem();
                    default -> System.out.println("Aksi tidak valid.");
                }
            }

        } while (true);

        System.out.println("Program selesai.");
    }
}
