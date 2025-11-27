import java.io.*;
import java.util.ArrayList;

public class Menu {
    private ArrayList<MenuItem> daftarMenu = new ArrayList<>();

    public void tambahMenu(MenuItem item) {
        daftarMenu.add(item);
    }

    public MenuItem getItem(int index) throws Exception {
        if (index < 0 || index >= daftarMenu.size()) {
            throw new Exception("Item tidak ditemukan!");
        }
        return daftarMenu.get(index);
    }

    public void tampilkanMenu() {
        System.out.println("\n=== Daftar Menu Restoran ===");
        for (int i = 0; i < daftarMenu.size(); i++) {
            System.out.print((i + 1) + ". ");
            daftarMenu.get(i).tampilMenu();
        }
    }

    public ArrayList<MenuItem> getAllItems() {
        return daftarMenu;
    }

    // Save ke file
    public void saveToFile() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("menu.txt"))) {
            for (MenuItem item : daftarMenu) {
                bw.write(item.getKategori() + ";" + item.getNama() + ";" + item.getHarga() + "\n");
            }
            System.out.println("Menu berhasil disimpan ke file.");
        } catch (IOException e) {
            System.out.println("Gagal menyimpan file!");
        }
    }
}


