public class Diskon extends MenuItem {
    private double diskon; // disimpan dalam desimal, misal 0.10 untuk 10%

    public Diskon(String nama, double diskon) {
        super(nama, 0, "Diskon");
        this.diskon = diskon;
    }

    public double getDiskon() {
        return diskon;
    }

    @Override
    public void tampilMenu() {
        System.out.println("[Diskon] " + getNama() + " - " + (diskon * 100) + "%");
    }
}


