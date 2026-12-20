package ui;

import model.Table;
import model.MenuItem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
// Modellerle Swing arayüzünü BorderLayout üzerinde birleştiren ana pencere.
public class CafeFrame extends JFrame
{
    private ArrayList<Table> masalar;
    private ArrayList<JButton> masaButonlari;
    private DefaultComboBoxModel<MenuItem> menuModeli;
    private Table seciliMasa;
    private JTextField yeniAdField, yeniKategoriField, yeniFiyatField, notField;
    private DefaultTableModel tabloModeli;
    private JTable siparisTablosu;
    private JLabel durumLabel, toplamLabel;
    private JPanel masaPaneli;
    private int masaSayisi = 8;

        public static void main(String[] args)
        {
            SwingUtilities.invokeLater(() -> new CafeFrame().setVisible(true));
        }
        public CafeFrame()
        {
            setTitle("Akıllı Kafe Yönetim Uygulaması");
            setSize(1024,768);
            setDefaultCloseOperation(EXIT_ON_CLOSE);
            setLocationRelativeTo(null);
            Font anaFont = new Font("Calibri", Font.PLAIN, 14);
            UIManager.put("Button.font", anaFont);
            setLayout(new BorderLayout(10,10));
            onYukleme();
        }
        public void onYukleme()
        {
            masalar = new ArrayList<>();
            masaButonlari = new ArrayList<>();
            menuModeli = new DefaultComboBoxModel<>();
            // Tablo hücresine çift tıklayıp fiyat, isim ve kategori bölmelerini modelden kopuk değiştirmeyi engelledim.
            tabloModeli = new DefaultTableModel(new Object[]{"Ürün", "Kategori", "Fiyat"}, 0)
            {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };
            siparisTablosu = new JTable(tabloModeli);
            durumLabel = new JLabel("Masa 1");
            toplamLabel = new JLabel("Toplam = 0 TL");
            masaPaneli = new JPanel(new GridLayout(4,2,20,40));
            for (int i = 1; i <= masaSayisi; i++)
            {
                Table masa = new Table(i);
                masalar.add(masa);
                JButton btn = new JButton("Masa "+i);
                btn.addActionListener(e -> masaSec(masa));
                masaButonlari.add(btn);
                masaPaneli.add(btn);
            }
            add(masaPaneli, BorderLayout.WEST);
            seciliMasa = masalar.getFirst();
            menuModeli.addElement(new MenuItem("Çay", "İçecek", 20));
            menuModeli.addElement(new MenuItem("Filtre Kahve", "İçecek", 80));
            menuModeli.addElement(new MenuItem("Espresso", "İçecek", 100));
            menuModeli.addElement(new MenuItem("Mocha", "İçecek", 120));
            menuModeli.addElement(new MenuItem("White Chocolate Mocha", "İçecek", 120));
            menuModeli.addElement(new MenuItem("Mozaik Kek", "Tatlı", 200));
            menuModeli.addElement(new MenuItem("Limonlu Cheesecake", "Tatlı", 240));
            menuModeli.addElement(new MenuItem("Muhallebi", "Tatlı", 160));
            JPanel ortaPanel = new JPanel(new BorderLayout(8, 8));
            JPanel islemPaneli = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
            JComboBox<MenuItem> menuCombo = new JComboBox<>(menuModeli);
            JButton ekleBtn = new JButton("Siparişe Ekle");
            JButton silBtn = new JButton("Satırı Sil");
            ekleBtn.addActionListener(e ->
            {
                MenuItem seciliUrun = (MenuItem) menuCombo.getSelectedItem();
                if (seciliUrun == null) return;
                seciliMasa.masayiAc();
                seciliMasa.getAktifSiparis().urunEkle(seciliUrun);
                ekraniGuncelle();
            });
            silBtn.addActionListener(e ->
            {
                int seciliSatir = siparisTablosu.getSelectedRow();
                if (seciliSatir < 0) return;
                ArrayList<MenuItem> urunler = seciliMasa.getAktifSiparis().getSiparisUrunleri();
                if (seciliSatir < urunler.size()) {
                    MenuItem silinecekUrun = urunler.get(seciliSatir);
                    seciliMasa.getAktifSiparis().urunSil(silinecekUrun);
                    ekraniGuncelle();
                }
            });
            islemPaneli.add(menuCombo);
            islemPaneli.add(ekleBtn);
            islemPaneli.add(silBtn);
            ortaPanel.add(islemPaneli, BorderLayout.NORTH);
            ortaPanel.add(new JScrollPane(siparisTablosu), BorderLayout.CENTER);
            add(ortaPanel, BorderLayout.CENTER);
            yeniAdField = new JTextField(10);
            yeniKategoriField = new JTextField(8);
            yeniFiyatField = new JTextField(6);
            JButton yeniUrunBtn = new JButton("Menüye Ekle");
            yeniUrunBtn.addActionListener(e ->
            {
                String ad = yeniAdField.getText().trim();
                String kategori = yeniKategoriField.getText().trim();
                // Türkçe virgüllü fiyat girişini tolere edip sayısal doğrulamayı try catch ile yakaladım.
                String fiyatMetni = yeniFiyatField.getText().trim().replace(',', '.');
                if (ad.isEmpty() || kategori.isEmpty() || fiyatMetni.isEmpty())
                {
                    JOptionPane.showMessageDialog(this, "Ad, kategori ve fiyat boş olamaz.");
                    return;
                }
                try
                {
                    double fiyat = Double.parseDouble(fiyatMetni);
                    if (fiyat < 0)
                    {
                        JOptionPane.showMessageDialog(this, "Fiyat negatif olamaz.");
                        return;
                    }
                    menuModeli.addElement(new MenuItem(ad, kategori, fiyat));
                    yeniAdField.setText("");
                    yeniKategoriField.setText("");
                    yeniFiyatField.setText("");
                }
                catch (NumberFormatException ex)
                {
                    JOptionPane.showMessageDialog(this, "Geçerli bir sayısal fiyat gir.");
                }
            });
            JButton menuSilBtn = new JButton("Menüden Sil");
            menuSilBtn.addActionListener(e -> {
                MenuItem seciliUrun = (MenuItem) menuCombo.getSelectedItem();
                if (seciliUrun == null) return;

                int onay = JOptionPane.showConfirmDialog(
                        this,
                        seciliUrun.getUrunAdi() + " menüden silinsin mi?",
                        "Menüden Sil",
                        JOptionPane.YES_NO_OPTION
                );
                if (onay == JOptionPane.YES_OPTION) {
                    menuModeli.removeElement(seciliUrun);
                }
            });
            JPanel yeniUrunPaneli = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 4));
            yeniUrunPaneli.add(new JLabel("Ad:"));
            yeniUrunPaneli.add(yeniAdField);
            yeniUrunPaneli.add(new JLabel("Kategori:"));
            yeniUrunPaneli.add(yeniKategoriField);
            yeniUrunPaneli.add(new JLabel("Fiyat:"));
            yeniUrunPaneli.add(yeniFiyatField);
            yeniUrunPaneli.add(yeniUrunBtn);
            yeniUrunPaneli.add(menuSilBtn);
            ortaPanel.add(yeniUrunPaneli, BorderLayout.SOUTH);
            notField = new JTextField(20);
            JButton notKaydetBtn = new JButton("Notu Kaydet");
            JButton hesapKapatBtn = new JButton("Hesabı Kapat");
            notKaydetBtn.addActionListener(e ->
            {
                seciliMasa.getAktifSiparis().setSiparisNotu(notField.getText().trim());
                JOptionPane.showMessageDialog(this, "Not kaydedildi.");
            });
            hesapKapatBtn.addActionListener(e ->
            {
                double tutar = seciliMasa.toplamTutarGetir();
                int onay = JOptionPane.showConfirmDialog(
                        this,
                        "Masa " + seciliMasa.getMasaNo() + " hesabı kapatılsın mı?\nToplam: " + tutar + " TL",
                        "Hesap Kapatma",
                        JOptionPane.YES_NO_OPTION
                );
                if (onay == JOptionPane.YES_OPTION) {
                    seciliMasa.masayiKapat();
                    notField.setText("");
                    ekraniGuncelle();
                }
            });
            JPanel altPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));
            altPanel.add(durumLabel);
            altPanel.add(new JLabel("Not:"));
            altPanel.add(notField);
            altPanel.add(notKaydetBtn);
            altPanel.add(toplamLabel);
            altPanel.add(hesapKapatBtn);
            add(altPanel, BorderLayout.SOUTH);
            ekraniGuncelle();
        }
        // Seçili masaya geçerken önceki masanın notu ekranda kalmasın diye kutuyu güncelledim.
        public void masaSec(Table masa)
        {
            this.seciliMasa = masa;
            if (notField != null)
            {
                notField.setText(masa.getAktifSiparis().getSiparisNotu());
            }
            ekraniGuncelle();
        }
        public void ekraniGuncelle()
        {
            for(int a = 0; a < masalar.size(); a++)
            {
                Table masa = masalar.get(a);
                JButton btn = masaButonlari.get(a);
                String durum = masa.isDoluMu() ? "Masa dolu" : "Masa boş";
                btn.setText("Masa " + masa.getMasaNo() + " (" +durum+ ")");
                if (masa == seciliMasa)
                {
                    btn.setBackground(Color.BLUE);
                    btn.setForeground(Color.WHITE);
                    btn.setOpaque(true);
                }
                else if (masa.isDoluMu())
                {
                    btn.setBackground(Color.DARK_GRAY);
                    btn.setForeground(Color.RED);
                    btn.setOpaque(true);
                }
                else
                {
                    btn.setBackground(UIManager.getColor("Button.background"));
                    btn.setForeground(UIManager.getColor("Button.foreground"));
                }
            }
            String seciliDurum = seciliMasa.isDoluMu() ? "Masa dolu" : "Masa boş";
            durumLabel.setText("Masa " + seciliMasa.getMasaNo() + " - " + seciliDurum);
            toplamLabel.setText("Toplam = " + seciliMasa.toplamTutarGetir() + " TL");
            // Eski satırlar üst üste binmesin diye tabloyu sıfırlayıp tüm ekranı tek yerden güncelledim.
            tabloModeli.setRowCount(0);
            for (MenuItem urun : seciliMasa.getAktifSiparis().getSiparisUrunleri())
            {
                tabloModeli.addRow(new Object[]{ urun.getUrunAdi(), urun.getKategori(), urun.getFiyat()});
            }
        }
}