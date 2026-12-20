package model;

// Bu sınıfla ürünleri hem kolayca ve temizce oluşturabilmeyi hem de ürünlerin bilgisini ana programa kolayca çekebilmeyi amaçladım.

public class MenuItem
{
    private String urunAdi, kategori;
    private double fiyat;

    public MenuItem(String urunAdi, String kategori, double fiyat) {
        this.urunAdi = urunAdi;
        this.kategori = kategori;
        // Başlatma aşamasında negatif veri girişini engellemeyi amaçladım.
        setFiyat(fiyat);
    }

    public String getUrunAdi() {
        return urunAdi;
    }

    public void setUrunAdi(String urunAdi) {
        this.urunAdi = urunAdi;
    }

    public String getKategori() {
        return kategori;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    public double getFiyat() {
        return fiyat;
    }

    public void setFiyat(double fiyat) {
        if (fiyat >= 0) {
            this.fiyat = fiyat;
        } else {
            System.out.println("Lütfen pozitif değer giriniz.");
        }
    }

    //Bu metotla TextField'a çektiğim verilerin direkt ComboBox içinde nesne referansı yerine okunaklı etiket görünmesini amaçladım.

    @Override
    public String toString() {
        return " [" + kategori + "] " + urunAdi + " (" + fiyat + " TL)";
    }
}
