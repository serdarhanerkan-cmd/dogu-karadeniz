# Doğu Karadeniz modu (Forge 1.20.1)

Bilgisayarına hiçbir şey kurmadan, GitHub'ın bulutta derlemesiyle `.jar` üretirsin.

## 1) Jar'ı oluştur (bir kere, ~10 dk)
1. https://github.com adresinde ücretsiz hesap aç, **New repository** de, adı `dogu-karadeniz`, **Public** seç, oluştur.
2. Bu zip'i bir klasöre çıkar. Depo sayfasında **uploading an existing file** bağlantısına tıkla.
3. Çıkardığın klasörün **içindekileri** (build.gradle, src, .github ... hepsi) sürükle-bırak yap.
   `.github` klasörü gizli olabilir: Windows'ta Görünüm > Gizli öğeleri göster, Mac'te Cmd+Shift+. 
4. **Commit changes** de.
5. Üstte **Actions** sekmesine gir. "Modu derle" çalışıyor olmalı (sarı daire). Yeşil tik olunca (ilk seferde 5-10 dk) iş sonuna tıkla,
   aşağıdaki **Artifacts** bölümünden `dogu-karadeniz-jar` dosyasını indir. İçinden çıkan `dogukaradeniz-1.0.0.jar` modun kendisi.
   (Kırmızı çarpı olursa o işe tıkla, hata satırlarını bana yapıştır.)

## 2) Oyuna kur
- Forge 1.20.1 (47.x) profili ile oynuyor olmalısın.
- `dogukaradeniz-1.0.0.jar` dosyasını `.minecraft/mods` klasörüne at.
- Eski `karadeniz-1.0.0.jar` (veri paketi sürümü) varsa sil: yeni mod onun yerini alıyor.
- Sunucuda oynayacaksan jar'ı hem sunucuya hem oyunculara koy.

## 3) Sesleri gerçek kayıtlarla değiştirmek
`src/main/resources/assets/dogukaradeniz/sounds/` içindeki 10 dosya (kemence_1, kemence_2, tulum_1, tulum_2, zurna_1, zurna_2, davul_1, davul_2, kaval_1, kaval_2)
şu an bilgisayarda sentezlenmiş taslak seslerdir. Aynı adlarla kendi **mono, Ogg Vorbis** kayıtlarını koyarsan modun içinde gerçek sesler çalar.
Süre değiştiyse `ModItems.java` içindeki bekleme (tick) değerlerini ayarla (1 saniye = 20 tick). Telif hakkı olmayan ya da kendi çaldığın kayıtları kullan.
