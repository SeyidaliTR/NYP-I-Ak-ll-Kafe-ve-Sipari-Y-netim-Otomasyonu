# Akıllı Kafe ve Sipariş Yönetim Otomasyonu

NYP1 dersi kapsamında Java Swing ile geliştirilmiş; 8 masa yönetimi, sipariş/not takibi, dinamik menü işlemleri ve onaylı hesap kapatma özelliklerine sahip masaüstü uygulaması.

## Paket Yapısı

```text
src/
├── model/
│   ├── MenuItem.java   # Ürün bilgisi, fiyat doğrulama ve ComboBox etiketi
│   ├── Order.java      # Aktif sipariş listesi, not ve toplam hesaplama
│   └── Table.java      # Masa durumu, doluluk kontrolü ve sipariş sahipliği
└── ui/
    └── CafeFrame.java  # Swing arayüzü, olay dinleyicileri ve ekran senkronizasyonu
