import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Menu menu = new Menu();
        Pesanan pesanan = new Pesanan();
        int pilihan;

        do {
            System.out.println("\n=== MENU UTAMA ===");
            System.out.println("1. Tambahkan Item Menu");
            System.out.println("2. Tampilkan Menu");
            System.out.println("3. Buat Pesanan");
            System.out.println("4. Cetak Struk");
            System.out.println("5. Simpan Menu ke File");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            pilihan = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (pilihan) {
                case 1:
                    System.out.println("\nTambahkan Item Menu:");
                    System.out.println("1. Makanan");
                    System.out.println("2. Minuman");
                    System.out.println("3. Diskon");
                    System.out.print("Pilih jenis item: ");
                    int jenis = sc.nextInt();
                    sc.nextLine(); // clear buffer

                    switch (jenis) {
                        case 1:
                            System.out.print("Nama makanan: ");
                            String nm = sc.nextLine();
                            System.out.print("Harga: ");
                            double hg = sc.nextDouble(); sc.nextLine();
                            System.out.print("Jenis: ");
                            String jm = sc.nextLine();
                            menu.tambahMenu(new Makanan(nm, hg, jm));
                            System.out.println("Makanan berhasil ditambahkan!");
                            break;

                        case 2:
                            System.out.print("Nama minuman: ");
                            String nm2 = sc.nextLine();
                            System.out.print("Harga: ");
                            double hg2 = sc.nextDouble(); sc.nextLine();
                            System.out.print("Jenis: ");
                            String jm2 = sc.nextLine();
                            menu.tambahMenu(new Minuman(nm2, hg2, jm2));
                            System.out.println("Minuman berhasil ditambahkan!");
                            break;

                        case 3:
                            System.out.print("Nama diskon: ");
                            String nd = sc.nextLine();
                            System.out.print("Persen diskon (contoh 10 = 10%): ");
                            double dis = sc.nextDouble(); sc.nextLine();
                            dis = dis / 100.0; // ubah ke desimal
                            menu.tambahMenu(new Diskon(nd, dis));
                            System.out.println("Diskon berhasil ditambahkan!");
                            break;

                        default:
                            System.out.println("Pilihan tidak valid!");
                            break;
                    }
                    break;

                case 2:
                    menu.tampilkanMenu();
                    break;

                case 3:
                    System.out.print("Masukkan nama pelanggan: ");
                    String namaP = sc.nextLine();
                    pesanan.setNamaPelanggan(namaP);

                    boolean tambahLagi = true;
                    while (tambahLagi) {
                        menu.tampilkanMenu();
                        System.out.print("Pilih nomor item: ");
                        int idx = sc.nextInt() - 1;
                        sc.nextLine(); // clear buffer

                        try {
                            pesanan.tambahPesanan(menu.getItem(idx));
                            System.out.println("Pesanan ditambahkan!");
                        } catch (Exception e) {
                            System.out.println("Error: " + e.getMessage());
                        }

                        System.out.print("Apakah Anda ingin menambah pesanan lagi? (y/n): ");
                        String jawaban = sc.nextLine();
                        if (!jawaban.equalsIgnoreCase("y")) {
                            tambahLagi = false;
                        }
                    }
                    break;

                case 4:
                    pesanan.cetakStruk();
                    break;

                case 5:
                    menu.saveToFile();
                    break;

                case 0:
                    System.out.println("Program selesai.");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
                    break;
            }

        } while (pilihan != 0);
    }
}


