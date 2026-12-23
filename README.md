# TudyPing

Oyuncuların anlık sunucu gecikmesini (ms) Paper Adventure API ile sade ve okunaklı biçimde gösteren hafif eklenti.

## Öne Çıkan Özellikler

- Paper Adventure API (MiniMessage) ile renkli ve gecikme durumuna göre okunaklı ping gösterimi
- Sıfır performans etkisi ve Linux uyumlu temiz mimari
- Asenkron GitHub UpdateChecker desteği

## Komutlar

| Komut | Türkçe Alias | Açıklama |
| :--- | :--- | :--- |
| `/ping` | `—` | Anlık ping değerini ms cinsinden sohbete yazdırır |

## Yetkiler (Permissions)

| Yetki | Varsayılan | Açıklama |
| :--- | :---: | :--- |
| `—` | `everyone` | Tüm oyuncular `/ping` komutunu kullanabilir |

## Kurulum

### Gereksinimler
- Paper 26.4.1+ & Java 25

### Adımlar
1. En güncel `TudyPing-1.0.jar` dosyasını [Releases](https://github.com/TudyProjects/TudyPing/releases/latest) sayfasından indirin.
2. İndirdiğiniz `.jar` dosyasını sunucunuzun `plugins/` klasörüne atın.
3. Sunucuyu başlatın; `plugins/TudyPing/` altında yapılandırma ve veri dosyaları otomatik oluşturulur.
4. `config.yml` üzerinden ayarları ve isteğe bağlı `auto-update: true` otomatik güncelleme seçeneğini düzenleyin.

---
**Geliştirici:** `tudy314` · **Seri:** [TudyProjects](https://github.com/TudyProjects)
