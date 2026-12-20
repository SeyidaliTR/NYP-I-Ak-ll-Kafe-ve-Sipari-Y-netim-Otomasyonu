package model;
// Her masanın numarasını, doluluk durumunu ve o anki aktif siparişini tek nesnede toplamak için bu sınıfı kurdum.
public class Table
{
    private int masaNo;
    private boolean doluMu;
    private Order aktifSiparis;
    public Table(int masaNo)
    {
        this.masaNo = masaNo;
        this.doluMu = false;
        // Masa ilk oluştuğunda null kontrolüyle uğraşmamak için boş bir Order nesnesi ile başlattım.
        this.aktifSiparis = new Order();
    }
    public void masayiAc()
    {
        if (doluMu)
        {
            System.out.println("Masa dolu, lütfen boş bir masa seçiniz.");
        }
        else
        {
            doluMu = true;
            System.out.println(masaNo + " numaralı masa açıldı.");
        }
    }
    // Hesap kapatıldığında siparişi ve notu sıfırlayıp masayı tekrar boş duruma çektim.
    public void masayiKapat()
    {
        aktifSiparis.siparisiTemizle();
        this.doluMu = false;
    }

    public double toplamTutarGetir()
    {
        return aktifSiparis.toplamTutarHesapla();
    }

    public int getMasaNo()
    {
        return masaNo;
    }

    public void setMasaNo(int masaNo)
    {
        this.masaNo = masaNo;
    }


    public Order getAktifSiparis()
    {
        return aktifSiparis;
    }

    public void setAktifSiparis(Order aktifSiparis)
    {
        this.aktifSiparis = aktifSiparis;
    }
    // Sadece değiştiricilere değil aktif ürün listesine de bakarak son ürün silindiğinde masanın boş görünmesini sağladım.
    public boolean isDoluMu()
    {
        return doluMu && !aktifSiparis.getSiparisUrunleri().isEmpty();
    }

    public void setDoluMu(boolean doluMu)
    {
        this.doluMu = doluMu;
    }
}
