package model;
import java.util.ArrayList;

public class Order
{
    private ArrayList<MenuItem> siparisUrunleri;
    private String siparisNotu;
    // Bir masanın aktif siparişindeki ürünleri ve servis/mutfak notunu bir arada tutmak için bu sınıfı kurdum.
    public Order()
    {
        // İlk açılışta null hatası almamak için listeyi boş başlatıp notu boş metin yaptım.
        this.siparisUrunleri = new ArrayList<>();
        this.siparisNotu = "";
    }
    public boolean urunEkle(MenuItem item)
    {
        if (item!=null)
        {
            siparisUrunleri.add(item);
            System.out.println("Ürün başarıyla eklendi.");
            return true;
        }
        else
        {
            System.out.println("Ürün eklenemedi.");
            return false;
        }
    }
    // Tablodaki satır indeksine değil doğrudan nesneye göre sildim ki liste sırası kaydığında yanlış ürün gitmesin.
    public boolean urunSil(MenuItem item)
    {
        boolean silindiMi = siparisUrunleri.remove(item);

        if (silindiMi)
        {
            System.out.println("Ürün başarıyla silindi.");
            return true;
        }
        else
        {
            System.out.println("Ürün silinemedi.");
            return false;
        }
    }
    public double toplamTutarHesapla()
    {
        double toplam = 0;
        int i=0;
        for (MenuItem item : siparisUrunleri)
        {
            toplam+=item.getFiyat();
            System.out.println(siparisUrunleri.get(i).toString() + "ürününün fiyatı = " + item.getFiyat());
            i++;
        }
        System.out.println("Ürünlerin fiyat toplamı = " + toplam);
        return toplam;
    }
    // Hesap kapatıldığında eski masanın ürünleri ve notu yeni müşteriye taşmasın diye ikisini de sıfırladım.
    public void siparisiTemizle()
    {
        siparisUrunleri.clear();
        siparisNotu = "";
        System.out.println("Sipariş başarıyla temizlendi.");
    }

    public ArrayList<MenuItem> getSiparisUrunleri()
    {
        return siparisUrunleri;
    }

    public void setSiparisUrunleri(ArrayList<MenuItem> siparisUrunleri)
    {
        this.siparisUrunleri = siparisUrunleri;
    }

    public String getSiparisNotu()
    {
        return siparisNotu;
    }

    public void setSiparisNotu(String siparisNotu)
    {
        this.siparisNotu = siparisNotu;
    }
}
