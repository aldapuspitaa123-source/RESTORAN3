import java.io.*;
import java.util.ArrayList;

public class Pesanan {
    private ArrayList<MenuItem> listPesanan = new ArrayList<>();
    private double total = 0;
    private double diskonPersen = 0;
    private String namaPelanggan;

    public void setNamaPelanggan(String nama) {
        this.namaPelanggan = nama;
    }

    public void tambahPesanan(MenuItem item) {
        listPesanan.add(item);

        if (item instanceof Diskon) {
            diskonPersen = ((Diskon) item).getDiskon();
        } else {
            total += item.getHarga();
        }
    }

    public double hitungTotalAkhir() {
        return total - (total * diskonPersen);
    }

    public void cetakStruk() {
        StringBuilder struk = new StringBuilder();
        struk.append("=== STRUK PESANAN ===\n");
        struk.append("Nama Pelanggan : ").append(namaPelanggan).append("\n\n");

        for (MenuItem item : listPesanan) {
            struk.append(item.getNama()).append(" - Rp").append(item.getHarga()).append("\n");
        }

        struk.append("\nTotal Sebelum Diskon: Rp").append(total);
        struk.append("\nDiskon: ").append(diskonPersen * 100).append("%");
        struk.append("\nTotal Akhir: Rp").append(hitungTotalAkhir());

        // Tampilkan di terminal
        System.out.println(struk.toString());

        // Simpan ke file
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("struk.txt"))) {
            bw.write(struk.toString());
            System.out.println("Struk juga berhasil disimpan ke file struk.txt.");
        } catch (IOException e) {
            System.out.println("Gagal mencetak struk ke file!");
        }
    }
}


