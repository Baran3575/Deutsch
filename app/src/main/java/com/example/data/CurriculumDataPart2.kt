package com.example.data

import com.example.ui.theme.BeeGold
import com.example.ui.theme.BeeGoldDark
import com.example.ui.theme.BeetlePurple
import com.example.ui.theme.BeetlePurpleDark
import com.example.ui.theme.CoralUnit
import com.example.ui.theme.CoralUnitDark
import com.example.ui.theme.FeatherGreen
import com.example.ui.theme.FeatherGreenDark
import com.example.ui.theme.FlameOrange
import com.example.ui.theme.FlameOrangeDark
import com.example.ui.theme.IndigoUnit
import com.example.ui.theme.IndigoUnitDark
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.SkyBlueDark
import com.example.ui.theme.TealUnit
import com.example.ui.theme.TealUnitDark

object CurriculumRepository {

    private val wordsUnits5To8: List<VocabWord> = listOf(
        // --- ÜNİTE 5: ESSEN UND TRINKEN (Yiyecek ve İçecekler) ---
        VocabWord(
            id = "u5_brot", unitNumber = 5, lessonId = "u5_l1",
            german = "Brot", article = "das", turkish = "ekmek",
            turkishPronunciation = "das Brot",
            pronunciationTip = "Türkçe okunduğu gibi net ve tok bir 'o' ile söylenir.",
            exampleGerman = "Ich esse gern frisches Brot.",
            examplePronunciation = "İh e-se gern fri-şes Brot.",
            exampleTurkish = "Taze ekmek yemeyi severim."
        ),
        VocabWord(
            id = "u5_kaese", unitNumber = 5, lessonId = "u5_l1",
            german = "Käse", article = "der", turkish = "peynir",
            turkishPronunciation = "dea Ke-ze",
            pronunciationTip = "'ä' harfi açık 'e', iki ünlü arası 's' ise 'z' okunur.",
            exampleGerman = "Zum Frühstück esse ich Käse.",
            examplePronunciation = "Tsum Frü-ştük e-se ih Ke-ze.",
            exampleTurkish = "Kahvaltıda peynir yerim."
        ),
        VocabWord(
            id = "u5_ei", unitNumber = 5, lessonId = "u5_l1",
            german = "Ei", article = "das", turkish = "yumurta",
            turkishPronunciation = "das Ay",
            pronunciationTip = "'ei' harf çifti tek başına bile 'ay' olarak telaffuz edilir.",
            exampleGerman = "Möchtest du ein Ei?",
            examplePronunciation = "Möh-test du ayn Ay?",
            exampleTurkish = "Bir yumurta ister misin?"
        ),
        VocabWord(
            id = "u5_apfel", unitNumber = 5, lessonId = "u5_l1",
            german = "Apfel", article = "der", turkish = "elma",
            turkishPronunciation = "dea Ap-fıl",
            pronunciationTip = "'pf' harfleri dudaktan birlikte 'pf' diye çıkar.",
            exampleGerman = "Der Apfel ist rot und süß.",
            examplePronunciation = "Dea Ap-fıl ist rot unt züs.",
            exampleTurkish = "Elma kırmızı ve tatlı."
        ),
        VocabWord(
            id = "u5_suppe", unitNumber = 5, lessonId = "u5_l1",
            german = "Suppe", article = "die", turkish = "çorba",
            turkishPronunciation = "di Zu-pe",
            pronunciationTip = "Ünlü önündeki 's' harfi 'z' sesi verir.",
            exampleGerman = "Die Suppe ist sehr lecker!",
            examplePronunciation = "Di Zu-pe ist ze-a le-ka!",
            exampleTurkish = "Çorba çok lezzetli!"
        ),
        VocabWord(
            id = "u5_wasser", unitNumber = 5, lessonId = "u5_l2",
            german = "Wasser", article = "das", turkish = "su",
            turkishPronunciation = "das Va-sa",
            pronunciationTip = "'w' -> 'v', sonundaki '-er' -> yumuşak 'a'.",
            exampleGerman = "Ich trinke ein Glas Wasser.",
            examplePronunciation = "İh trin-ke ayn Glas Va-sa.",
            exampleTurkish = "Bir bardak su içiyorum."
        ),
        VocabWord(
            id = "u5_tee", unitNumber = 5, lessonId = "u5_l2",
            german = "Tee", article = "der", turkish = "çay",
            turkishPronunciation = "dea Tey",
            pronunciationTip = "Çift 'ee' uzun ve kapalı bir 'e' sesi verir.",
            exampleGerman = "In der Türkei trinken wir gern Tee.",
            examplePronunciation = "İn dea Tür-kay trin-kın viyr gern Tey.",
            exampleTurkish = "Türkiye'de çay içmeyi çok severiz."
        ),
        VocabWord(
            id = "u5_milch", unitNumber = 5, lessonId = "u5_l2",
            german = "Milch", article = "die", turkish = "süt",
            turkishPronunciation = "di Milh",
            pronunciationTip = "'l' sonrası gelen 'ch' ince ve yumuşak 'h' okunur.",
            exampleGerman = "Die Milch ist kalt.",
            examplePronunciation = "Di Milh ist kalt.",
            exampleTurkish = "Süt soğuk."
        ),
        VocabWord(
            id = "u5_ich_moechte", unitNumber = 5, lessonId = "u5_l2",
            german = "Ich möchte", turkish = "İstiyorum (kibar)",
            turkishPronunciation = "İh möh-te",
            pronunciationTip = "'ö' sonrası 'ch' ince 'h' gibi yumuşak söylenir.",
            exampleGerman = "Ich möchte einen Orangensaft, bitte.",
            examplePronunciation = "İh möh-te ay-nın O-ran-jın-zaft, bi-te.",
            exampleTurkish = "Bir portakal suyu istiyorum, lütfen."
        ),
        VocabWord(
            id = "u5_guten_appetit", unitNumber = 5, lessonId = "u5_l2",
            german = "Guten Appetit!", turkish = "Afiyet olsun!",
            turkishPronunciation = "Gu-tın A-pe-tit!",
            pronunciationTip = "Vurgu son hecedeki 'tit' üzerindedir.",
            exampleGerman = "Das Essen ist fertig. Guten Appetit!",
            examplePronunciation = "Das E-sın ist fer-tih. Gu-tın A-pe-tit!",
            exampleTurkish = "Yemek hazır. Afiyet olsun!"
        ),

        // --- ÜNİTE 6: MEINE STADT & EINKAUFEN (Şehrim ve Alışveriş) ---
        VocabWord(
            id = "u6_schule", unitNumber = 6, lessonId = "u6_l1",
            german = "Schule", article = "die", turkish = "okul",
            turkishPronunciation = "di Şu-le",
            pronunciationTip = "'sch' -> 'ş', uzun 'u' ile okunur.",
            exampleGerman = "Meine Schule ist in der Nähe.",
            examplePronunciation = "May-ne Şu-le ist in dea Ne-e.",
            exampleTurkish = "Okulum yakında."
        ),
        VocabWord(
            id = "u6_bahnhof", unitNumber = 6, lessonId = "u6_l1",
            german = "Bahnhof", article = "der", turkish = "tren garı / istasyon",
            turkishPronunciation = "dea Ban-hof",
            pronunciationTip = "İlk 'h' ünlüyü uzatır (okunmaz), ikinci 'h' net okunur.",
            exampleGerman = "Der Zug kommt am Bahnhof an.",
            examplePronunciation = "Dea Tsuk komt am Ban-hof an.",
            exampleTurkish = "Tren istasyona geliyor."
        ),
        VocabWord(
            id = "u6_apotheke", unitNumber = 6, lessonId = "u6_l1",
            german = "Apotheke", article = "die", turkish = "eczane",
            turkishPronunciation = "di A-po-te-ke",
            pronunciationTip = "'th' sade 't' gibi okunur.",
            exampleGerman = "Wo ist die nächste Apotheke?",
            examplePronunciation = "Vo ist di neks-te A-po-te-ke?",
            exampleTurkish = "En yakın eczane nerede?"
        ),
        VocabWord(
            id = "u6_supermarkt", unitNumber = 6, lessonId = "u6_l1",
            german = "Supermarkt", article = "der", turkish = "süpermarket",
            turkishPronunciation = "dea Zu-pa-markt",
            pronunciationTip = "Başta ünlü önündeki 's' -> 'z' olarak okunur.",
            exampleGerman = "Wir kaufen Obst im Supermarkt.",
            examplePronunciation = "Viyr kau-fın Opst im Zu-pa-markt.",
            exampleTurkish = "Süpermarketten meyve alıyoruz."
        ),
        VocabWord(
            id = "u6_strasse", unitNumber = 6, lessonId = "u6_l1",
            german = "Straße", article = "die", turkish = "cadde / sokak",
            turkishPronunciation = "di Ştra-se",
            pronunciationTip = "Kelime başındaki 'st' -> 'şt' ve 'ß' -> keskin 's'.",
            exampleGerman = "Die Straße ist sehr lang.",
            examplePronunciation = "Di Ştra-se ist ze-a lang.",
            exampleTurkish = "Cadde çok uzun."
        ),
        VocabWord(
            id = "u6_was_kostet", unitNumber = 6, lessonId = "u6_l2",
            german = "Was kostet das?", turkish = "Bu ne kadar?",
            turkishPronunciation = "Vas kos-tıt das?",
            pronunciationTip = "'w' -> 'v' sesiyle söylenir.",
            exampleGerman = "Entschuldigung, was kostet das Buch?",
            examplePronunciation = "Ent-şul-di-gung, vas kos-tıt das Buh?",
            exampleTurkish = "Affedersiniz, bu kitap ne kadar?"
        ),
        VocabWord(
            id = "u6_euro", unitNumber = 6, lessonId = "u6_l2",
            german = "Euro", article = "der", turkish = "Avro (Euro)",
            turkishPronunciation = "dea Oy-ro",
            pronunciationTip = "Almancada 'eu' her zaman 'oy' okunur: 'Oy-ro'!",
            exampleGerman = "Das Heft kostet zwei Euro.",
            examplePronunciation = "Das Heft kos-tıt tsvay Oy-ro.",
            exampleTurkish = "Defter iki Avro."
        ),
        VocabWord(
            id = "u6_billig", unitNumber = 6, lessonId = "u6_l2",
            german = "billig", turkish = "ucuz",
            turkishPronunciation = "bi-lih",
            pronunciationTip = "Sonundaki '-ig' hecesi 'ih' olarak yumuşar.",
            exampleGerman = "Die Äpfel sind heute billig.",
            examplePronunciation = "Di Ep-fıl zint hoy-te bi-lih.",
            exampleTurkish = "Elmalar bugün ucuz."
        ),
        VocabWord(
            id = "u6_teuer", unitNumber = 6, lessonId = "u6_l2",
            german = "teuer", turkish = "pahalı",
            turkishPronunciation = "toy-a",
            pronunciationTip = "'eu' -> 'oy' ve sondaki '-er' -> 'a'.",
            exampleGerman = "Diese Jacke ist zu teuer.",
            examplePronunciation = "Di-ze Ya-ke ist tsu toy-a.",
            exampleTurkish = "Bu ceket çok pahalı."
        ),
        VocabWord(
            id = "u6_kaufen", unitNumber = 6, lessonId = "u6_l2",
            german = "kaufen", turkish = "satın almak",
            turkishPronunciation = "kau-fın",
            pronunciationTip = "'au' Türkçedeki gibi akıcı 'au' şeklinde okunur.",
            exampleGerman = "Ich möchte ein Geschenk kaufen.",
            examplePronunciation = "İh möh-te ayn Ge-şenk kau-fın.",
            exampleTurkish = "Bir hediye satın almak istiyorum."
        ),

        // --- ÜNİTE 7: HOBBYS UND FREIZEIT (Hobiler ve Boş Zaman) ---
        VocabWord(
            id = "u7_lesen", unitNumber = 7, lessonId = "u7_l1",
            german = "lesen", turkish = "okumak",
            turkishPronunciation = "le-zın",
            pronunciationTip = "İki ünlü arasındaki 's' her zaman 'z' sesi verir.",
            exampleGerman = "Ich lese gern spannende Bücher.",
            examplePronunciation = "İh le-ze gern şpa-nın-de Bü-ha.",
            exampleTurkish = "Heyecanlı kitaplar okumayı severim."
        ),
        VocabWord(
            id = "u7_schwimmen", unitNumber = 7, lessonId = "u7_l1",
            german = "schwimmen", turkish = "yüzmek",
            turkishPronunciation = "şvi-mın",
            pronunciationTip = "'schw' -> 'şv', kısa 'i' sesi ile okunur.",
            exampleGerman = "Im Sommer schwimme ich im Meer.",
            examplePronunciation = "İm Zo-ma şvi-me ih im Me-a.",
            exampleTurkish = "Yazın denizde yüzerim."
        ),
        VocabWord(
            id = "u7_musik_hoeren", unitNumber = 7, lessonId = "u7_l1",
            german = "Musik hören", turkish = "müzik dinlemek",
            turkishPronunciation = "Mu-zik hö-rın",
            pronunciationTip = "'ö' sesi Türkçedeki 'ö' ile aynıdır.",
            exampleGerman = "Am Abend höre ich gern Musik.",
            examplePronunciation = "Am A-bınt hö-re ih gern Mu-zik.",
            exampleTurkish = "Akşamları müzik dinlemeyi severim."
        ),
        VocabWord(
            id = "u7_fussball", unitNumber = 7, lessonId = "u7_l1",
            german = "Fußball spielen", turkish = "futbol oynamak",
            turkishPronunciation = "Fus-bal şpi-lın",
            pronunciationTip = "'ß' -> 's', 'sp' başta -> 'şp', 'ie' -> uzun 'i'.",
            exampleGerman = "Wir spielen im Park Fußball.",
            examplePronunciation = "Viyr şpi-lın im Park Fus-bal.",
            exampleTurkish = "Parkta futbol oynuyoruz."
        ),
        VocabWord(
            id = "u7_fahrrad", unitNumber = 7, lessonId = "u7_l1",
            german = "Fahrrad fahren", turkish = "bisiklet sürmek",
            turkishPronunciation = "Fa-rat fa-rın",
            pronunciationTip = "'ah' uzun 'a' sesi verir, sondaki 'd' -> 't' olur.",
            exampleGerman = "Kannst du Fahrrad fahren?",
            examplePronunciation = "Kanst du Fa-rat fa-rın?",
            exampleTurkish = "Bisiklet sürebilir misin?"
        ),
        VocabWord(
            id = "u7_zeichnen", unitNumber = 7, lessonId = "u7_l2",
            german = "zeichnen", turkish = "resim çizmek",
            turkishPronunciation = "tsayh-nın",
            pronunciationTip = "'z' -> 'ts', 'ei' -> 'ay', 'ch' -> ince 'h'.",
            exampleGerman = "Meine Schwester kann sehr gut zeichnen.",
            examplePronunciation = "May-ne Şves-ta kan ze-a gut tsayh-nın.",
            exampleTurkish = "Kız kardeşim çok güzel resim çizebilir."
        ),
        VocabWord(
            id = "u7_reisen", unitNumber = 7, lessonId = "u7_l2",
            german = "reisen", turkish = "seyahat etmek",
            turkishPronunciation = "ray-zın",
            pronunciationTip = "'ei' -> 'ay' ve ünlü önündeki 's' -> 'z'.",
            exampleGerman = "Ich möchte nach Berlin reisen.",
            examplePronunciation = "İh möh-te nah Ber-lin ray-zın.",
            exampleTurkish = "Berlin'e seyahat etmek istiyorum."
        ),
        VocabWord(
            id = "u7_wochenende", unitNumber = 7, lessonId = "u7_l2",
            german = "Wochenende", article = "das", turkish = "hafta sonu",
            turkishPronunciation = "das Vo-hın-en-de",
            pronunciationTip = "'w' -> 'v' ve 'o' sonrası 'ch' -> 'h'.",
            exampleGerman = "Am Wochenende gehe ich ins Kino.",
            examplePronunciation = "Am Vo-hın-en-de ge-e ih ins Ki-no.",
            exampleTurkish = "Hafta sonu sinemaya gidiyorum."
        ),
        VocabWord(
            id = "u7_freund", unitNumber = 7, lessonId = "u7_l2",
            german = "Freund", article = "der", turkish = "arkadaş",
            turkishPronunciation = "dea Froynt",
            pronunciationTip = "'eu' -> 'oy', sonundaki 'd' -> 't' olarak okunur.",
            exampleGerman = "Emre ist mein bester Freund.",
            examplePronunciation = "Em-re ist mayn bes-ta Froynt.",
            exampleTurkish = "Emre benim en iyi arkadaşım."
        ),
        VocabWord(
            id = "u7_ich_kann", unitNumber = 7, lessonId = "u7_l2",
            german = "Ich kann", turkish = "... yapabilirim",
            turkishPronunciation = "İh kan",
            pronunciationTip = "Modal fiil 'können': cümle sonunda ana fiil mastar kalır.",
            exampleGerman = "Ich kann schon ein bisschen Deutsch sprechen.",
            examplePronunciation = "İh kan şon ayn bis-hın Doyç şpre-hın.",
            exampleTurkish = "Şimdiden biraz Almanca konuşabiliyorum."
        ),

        // --- ÜNİTE 8: WETTER, JAHRESZEITEN & KLEIDUNG (Hava, Mevsimler, Kıyafetler) ---
        VocabWord(
            id = "u8_fruehling", unitNumber = 8, lessonId = "u8_l1",
            german = "Frühling", article = "der", turkish = "ilkbahar",
            turkishPronunciation = "dea Frü-ling",
            pronunciationTip = "Tüm mevsimlerin artikeli 'der'dir!",
            exampleGerman = "Im Frühling blühen die Blumen.",
            examplePronunciation = "İm Frü-ling blü-en di Blu-mın.",
            exampleTurkish = "İlkbaharda çiçekler açar."
        ),
        VocabWord(
            id = "u8_sommer", unitNumber = 8, lessonId = "u8_l1",
            german = "Sommer", article = "der", turkish = "yaz",
            turkishPronunciation = "dea Zo-ma",
            pronunciationTip = "Başta ünlü önündeki 's' -> 'z', sonda '-er' -> 'a'.",
            exampleGerman = "Im Sommer scheint die Sonne.",
            examplePronunciation = "İm Zo-ma şaynt di Zo-ne.",
            exampleTurkish = "Yazın güneş parlar."
        ),
        VocabWord(
            id = "u8_winter", unitNumber = 8, lessonId = "u8_l1",
            german = "Winter", article = "der", turkish = "kış",
            turkishPronunciation = "dea Vin-ta",
            pronunciationTip = "'w' -> 'v' ve sonundaki '-er' -> 'a'.",
            exampleGerman = "Im Winter ist es sehr kalt.",
            examplePronunciation = "İm Vin-ta ist es ze-a kalt.",
            exampleTurkish = "Kışın hava çok soğuk."
        ),
        VocabWord(
            id = "u8_regnet", unitNumber = 8, lessonId = "u8_l1",
            german = "Es regnet", turkish = "Yağmur yağıyor",
            turkishPronunciation = "Es rek-nıt",
            pronunciationTip = "'eg' vurgulu uzun 'e' ve net 'g/k' sesiyle söylenir.",
            exampleGerman = "Heute regnet es in İstanbul.",
            examplePronunciation = "Hoy-te rek-nıt es in İs-tan-bul.",
            exampleTurkish = "Bugün İstanbul'da yağmur yağıyor."
        ),
        VocabWord(
            id = "u8_schneit", unitNumber = 8, lessonId = "u8_l1",
            german = "Es schneit", turkish = "Kar yağıyor",
            turkishPronunciation = "Es şnayt",
            pronunciationTip = "'sch' -> 'ş' ve 'ei' -> 'ay' birleşimi: 'şnayt'!",
            exampleGerman = "Im Januar schneit es oft.",
            examplePronunciation = "İm Ya-nu-a şnayt es oft.",
            exampleTurkish = "Ocak ayında sık sık kar yağar."
        ),
        VocabWord(
            id = "u8_jacke", unitNumber = 8, lessonId = "u8_l2",
            german = "Jacke", article = "die", turkish = "ceket / mont",
            turkishPronunciation = "di Ya-ke",
            pronunciationTip = "Almancada 'j' harfi her zaman Türkçedeki 'y' gibi okunur!",
            exampleGerman = "Es ist kalt, ich trage meine Jacke.",
            examplePronunciation = "Es ist kalt, ih tra-ge may-ne Ya-ke.",
            exampleTurkish = "Hava soğuk, montumu giyiyorum."
        ),
        VocabWord(
            id = "u8_hose", unitNumber = 8, lessonId = "u8_l2",
            german = "Hose", article = "die", turkish = "pantolon",
            turkishPronunciation = "di Ho-ze",
            pronunciationTip = "İki ünlü arası 's' harfi 'z' okunur.",
            exampleGerman = "Die Hose ist schwarz.",
            examplePronunciation = "Di Ho-ze ist şvarts.",
            exampleTurkish = "Pantolon siyah."
        ),
        VocabWord(
            id = "u8_hemd", unitNumber = 8, lessonId = "u8_l2",
            german = "Hemd", article = "das", turkish = "gömlek",
            turkishPronunciation = "das Hemt",
            pronunciationTip = "Kelime sonundaki 'd' -> 't' olarak okunur.",
            exampleGerman = "Das weiße Hemd sieht schick aus.",
            examplePronunciation = "Das vay-se Hemt ziyt şik aus.",
            exampleTurkish = "Beyaz gömlek şık görünüyor."
        ),
        VocabWord(
            id = "u8_schuh", unitNumber = 8, lessonId = "u8_l2",
            german = "Schuh", article = "der", turkish = "ayakkabı",
            turkishPronunciation = "dea Şu",
            pronunciationTip = "'sch' -> 'ş', 'uh' -> uzun 'u'.",
            exampleGerman = "Meine neuen Schuhe sind bequem.",
            examplePronunciation = "May-ne no-yın Şu-e zint be-kvem.",
            exampleTurkish = "Yeni ayakkabılarım rahat."
        ),
        VocabWord(
            id = "u8_muetze", unitNumber = 8, lessonId = "u8_l2",
            german = "Mütze", article = "die", turkish = "bere / şapka",
            turkishPronunciation = "di Mü-tse",
            pronunciationTip = "'tz' harfleri güçlü bir 'ts' sesi çıkarır.",
            exampleGerman = "Im Winter trage ich eine Mütze.",
            examplePronunciation = "İm Vin-ta tra-ge ih ay-ne Mü-tse.",
            exampleTurkish = "Kışın bere takarım."
        )
    )

    val allWords: List<VocabWord> = CurriculumDataPart1.wordsUnits1To4 + wordsUnits5To8

    val wordsById: Map<String, VocabWord> = allWords.associateBy { it.id }

    val units: List<CurriculumUnit> = listOf(
        CurriculumUnit(
            number = 1,
            titleGerman = "Hallo!",
            titleTurkish = "Tanışma, Selamlaşma ve Sayılar",
            grammarSummary = "Kişi zamirleri (ich, du, er/sie), 'heißen' ve 'sein' fiil çekimleri, 0–20 sayıları.",
            pronunciationFocus = "'ei' = ay, 'ie' = uzun i, 'w' = v, 'tsch' = ç",
            primaryColor = FeatherGreen,
            shadowColor = FeatherGreenDark,
            lessons = listOf(
                Lesson("u1_l1", 1, 1, "Selamlaşma", "Hallo, Guten Morgen, Tschüss", 25,
                    listOf("u1_hallo", "u1_guten_morgen", "u1_guten_tag", "u1_guten_abend", "u1_tschuess", "u1_auf_wiedersehen")),
                Lesson("u1_l2", 1, 2, "Kendini Tanıtma", "Adın ne? Nasılsın? Nerelisin?", 30,
                    listOf("u1_ich_heisse", "u1_wie_heisst_du", "u1_wie_gehts", "u1_danke", "u1_komme_aus", "u1_freut_mich")),
                Lesson("u1_l3", 1, 3, "Sayılar 1–20", "eins, zwei, drei, zehn, zwanzig", 30,
                    listOf("u1_eins", "u1_zwei", "u1_drei", "u1_fuenf", "u1_zehn", "u1_zwanzig"))
            )
        ),
        CurriculumUnit(
            number = 2,
            titleGerman = "Mein Gymnasium",
            titleTurkish = "Okulum, Dersler ve Günler",
            grammarSummary = "Belirli artikeller (der / die / das), okul eşyaları, haftanın günleri (am Montag).",
            pronunciationFocus = "'sch' = ş, 'st' başta = şt, 'eu' = oy",
            primaryColor = SkyBlue,
            shadowColor = SkyBlueDark,
            lessons = listOf(
                Lesson("u2_l1", 2, 1, "Okul Eşyaları", "der Bleistift, das Buch, die Tasche", 30,
                    listOf("u2_buch", "u2_bleistift", "u2_heft", "u2_tasche", "u2_radiergummi", "u2_tafel")),
                Lesson("u2_l2", 2, 2, "Dersler ve Günler", "Deutsch, Mathe, Montag, Freitag", 30,
                    listOf("u2_deutsch", "u2_mathe", "u2_geschichte", "u2_montag", "u2_mittwoch", "u2_freitag"))
            )
        ),
        CurriculumUnit(
            number = 3,
            titleGerman = "Meine Familie",
            titleTurkish = "Ailem ve Meslekler",
            grammarSummary = "İyelik zamirleri (mein / meine), aile bireyleri, mesleklerde dişil '-in' eki.",
            pronunciationFocus = "'v' = f (Vater), '-er' sonda = a, 'schw' = şv",
            primaryColor = BeetlePurple,
            shadowColor = BeetlePurpleDark,
            lessons = listOf(
                Lesson("u3_l1", 3, 1, "Aile Bireyleri", "Mutter, Vater, Schwester, Bruder", 30,
                    listOf("u3_mutter", "u3_vater", "u3_schwester", "u3_bruder", "u3_eltern", "u3_grossmutter")),
                Lesson("u3_l2", 3, 2, "Meslekler", "Arzt, Lehrerin, Schüler, Ingenieur", 35,
                    listOf("u3_arzt", "u3_lehrerin", "u3_schueler", "u3_ingenieur", "u3_familie", "u3_kind"))
            )
        ),
        CurriculumUnit(
            number = 4,
            titleGerman = "Der Alltag",
            titleTurkish = "Günlük Yaşam ve Saatler",
            grammarSummary = "Saat söyleme (um acht Uhr, halb neun), ayrılabilen fiiller (aufstehen -> Ich stehe ... auf).",
            pronunciationFocus = "'sp' başta = şp, 'ä' = açık e, 'uh' = uzun u",
            primaryColor = FlameOrange,
            shadowColor = FlameOrangeDark,
            lessons = listOf(
                Lesson("u4_l1", 4, 1, "Saatler ve Zaman", "Wie spät ist es? halb, Viertel", 30,
                    listOf("u4_wie_spaet", "u4_uhr", "u4_halb", "u4_viertel", "u4_heute", "u4_morgen")),
                Lesson("u4_l2", 4, 2, "Günlük Rutin", "aufstehen, frühstücken, lernen", 35,
                    listOf("u4_aufstehen", "u4_fruehstuecken", "u4_lernen", "u4_hausaufgaben", "u4_schlafen"))
            )
        ),
        CurriculumUnit(
            number = 5,
            titleGerman = "Essen und Trinken",
            titleTurkish = "Yiyecek ve İçecekler",
            grammarSummary = "Belirtme durumu (Akkusativ: einen/eine/ein), 'essen', 'trinken' ve 'möchten' fiilleri.",
            pronunciationFocus = "Ünlü önünde 's' = z (Suppe), 'ä' = e (Käse)",
            primaryColor = TealUnit,
            shadowColor = TealUnitDark,
            lessons = listOf(
                Lesson("u5_l1", 5, 1, "Kahvaltı ve Yemekler", "Brot, Käse, Ei, Apfel, Suppe", 30,
                    listOf("u5_brot", "u5_kaese", "u5_ei", "u5_apfel", "u5_suppe")),
                Lesson("u5_l2", 5, 2, "İçecekler ve Sipariş", "Wasser, Tee, Milch, Ich möchte", 35,
                    listOf("u5_wasser", "u5_tee", "u5_milch", "u5_ich_moechte", "u5_guten_appetit"))
            )
        ),
        CurriculumUnit(
            number = 6,
            titleGerman = "Meine Stadt",
            titleTurkish = "Şehrim ve Alışveriş",
            grammarSummary = "Yer sorma (Wo ist...?), fiyat sorma (Was kostet das?), sıfatlar (billig / teuer).",
            pronunciationFocus = "'eu' = oy (Euro, teuer), '-ig' = ih (billig)",
            primaryColor = IndigoUnit,
            shadowColor = IndigoUnitDark,
            lessons = listOf(
                Lesson("u6_l1", 6, 1, "Şehirdeki Yerler", "Schule, Bahnhof, Apotheke, Straße", 30,
                    listOf("u6_schule", "u6_bahnhof", "u6_apotheke", "u6_supermarkt", "u6_strasse")),
                Lesson("u6_l2", 6, 2, "Alışveriş ve Fiyat", "Was kostet das? Euro, billig, teuer", 35,
                    listOf("u6_was_kostet", "u6_euro", "u6_billig", "u6_teuer", "u6_kaufen"))
            )
        ),
        CurriculumUnit(
            number = 7,
            titleGerman = "Hobbys & Freizeit",
            titleTurkish = "Hobiler ve Boş Zaman",
            grammarSummary = "Modal fiil 'können' (Ich kann schwimmen), 'gern' ile sevilen etkinlikleri ifade etme.",
            pronunciationFocus = "'z' = ts (zeichnen), 'eu' = oy (Freund), 'schw' = şv",
            primaryColor = com.example.ui.theme.OchreUnit,
            shadowColor = com.example.ui.theme.OchreUnitDark,
            lessons = listOf(
                Lesson("u7_l1", 7, 1, "Hobiler ve Spor", "lesen, schwimmen, Musik hören", 30,
                    listOf("u7_lesen", "u7_schwimmen", "u7_musik_hoeren", "u7_fussball", "u7_fahrrad")),
                Lesson("u7_l2", 7, 2, "Hafta Sonu ve Yetenek", "Ich kann..., zeichnen, reisen", 35,
                    listOf("u7_zeichnen", "u7_reisen", "u7_wochenende", "u7_freund", "u7_ich_kann"))
            )
        ),
        CurriculumUnit(
            number = 8,
            titleGerman = "Wetter & Kleidung",
            titleTurkish = "Hava Durumu, Mevsimler ve Kıyafet",
            grammarSummary = "Hava durumu ifadeleri (Es regnet / Es schneit), mevsimlerde 'im' kullanımı, 'tragen' fiili.",
            pronunciationFocus = "'j' = y (Jacke), 'tz' = ts (Mütze), 'sch' = ş (Schuh)",
            primaryColor = CoralUnit,
            shadowColor = CoralUnitDark,
            lessons = listOf(
                Lesson("u8_l1", 8, 1, "Mevsimler ve Hava", "Frühling, Sommer, Winter, Es schneit", 35,
                    listOf("u8_fruehling", "u8_sommer", "u8_winter", "u8_regnet", "u8_schneit")),
                Lesson("u8_l2", 8, 2, "Kıyafetler", "Jacke, Hose, Hemd, Schuh, Mütze", 40,
                    listOf("u8_jacke", "u8_hose", "u8_hemd", "u8_schuh", "u8_muetze"))
            )
        )
    )

    val allLessons: List<Lesson> = units.flatMap { it.lessons }

    fun getLessonById(lessonId: String): Lesson? = allLessons.find { it.id == lessonId }

    fun getUnitForLesson(lessonId: String): CurriculumUnit? =
        units.find { unit -> unit.lessons.any { it.id == lessonId } }

    val pronunciationRules: List<PronunciationRule> = listOf(
        PronunciationRule(
            id = "rule_ei",
            pattern = "ei",
            turkishSound = "ay",
            title = "ei → 'ay' okunur",
            explanation = "Almancada yan yana gelen 'e' ve 'i' harfleri neredeyse her zaman Türkçedeki 'ay' sesi gibi telaffuz edilir.",
            examples = listOf(
                PronunciationExample("eins", "ayns", "bir"),
                PronunciationExample("mein", "mayn", "benim"),
                PronunciationExample("Bleistift", "Blay-ştift", "kurşun kalem")
            )
        ),
        PronunciationRule(
            id = "rule_ie",
            pattern = "ie",
            turkishSound = "uzun i",
            title = "ie → uzun 'i' okunur",
            explanation = "'i' ve 'e' yan yana geldiğinde 'e' harfi okunmaz, yalnızca 'i' harfini uzatır.",
            examples = listOf(
                PronunciationExample("wie", "vi", "nasıl"),
                PronunciationExample("sieben", "zi-bın", "yedi"),
                PronunciationExample("spielen", "şpi-lın", "oynamak")
            )
        ),
        PronunciationRule(
            id = "rule_eu",
            pattern = "eu / äu",
            turkishSound = "oy",
            title = "eu / äu → 'oy' okunur",
            explanation = "Hem 'eu' hem de 'äu' harf çiftleri Türkçedeki 'oy' sesi gibi çıkar. En çok karıştırılan kuraldır!",
            examples = listOf(
                PronunciationExample("Deutsch", "Doyç", "Almanca"),
                PronunciationExample("Euro", "Oy-ro", "Avro"),
                PronunciationExample("Freund", "Froynt", "arkadaş")
            )
        ),
        PronunciationRule(
            id = "rule_sch",
            pattern = "sch / tsch",
            turkishSound = "ş / ç",
            title = "sch → 'ş', tsch → 'ç'",
            explanation = "Üç harfli 'sch' daima 'ş' olur. Önüne 't' geldiğinde ('tsch') Türkçedeki 'ç' sesini verir.",
            examples = listOf(
                PronunciationExample("Schule", "Şu-le", "okul"),
                PronunciationExample("Tschüss", "Çüs", "hoşça kal"),
                PronunciationExample("Schwester", "Şves-ta", "kız kardeş")
            )
        ),
        PronunciationRule(
            id = "rule_st_sp",
            pattern = "st / sp",
            turkishSound = "şt / şp",
            title = "Başta st → 'şt', sp → 'şp'",
            explanation = "Kelime veya kök başında gelen 'st' ve 'sp' ikilileri 'ş' sesiyle başlar.",
            examples = listOf(
                PronunciationExample("Straße", "Ştra-se", "cadde"),
                PronunciationExample("Sport", "Şport", "spor"),
                PronunciationExample("aufstehen", "auf-şte-en", "kalkmak")
            )
        ),
        PronunciationRule(
            id = "rule_w_v",
            pattern = "w / v",
            turkishSound = "v / f",
            title = "w → 'v', v → 'f' okunur",
            explanation = "Almancada 'w' Türkçedeki 'v' sesidir. Almanca kökenli kelimelerdeki 'v' ise genellikle 'f' olarak söylenir.",
            examples = listOf(
                PronunciationExample("Wasser", "Va-sa", "su"),
                PronunciationExample("Vater", "Fa-ta", "baba"),
                PronunciationExample("Viertel", "Fir-tıl", "çeyrek")
            )
        ),
        PronunciationRule(
            id = "rule_z_tz",
            pattern = "z / tz",
            turkishSound = "ts",
            title = "z / tz → 'ts' okunur",
            explanation = "Almanca 'z' harfi Türkçedeki 'z' gibi değil, keskin bir 'ts' sesiyle telaffuz edilir.",
            examples = listOf(
                PronunciationExample("zwei", "tsvay", "iki"),
                PronunciationExample("zehn", "tseyn", "on"),
                PronunciationExample("Mütze", "Mü-tse", "bere")
            )
        ),
        PronunciationRule(
            id = "rule_j_s",
            pattern = "j / s",
            turkishSound = "y / z",
            title = "j → 'y', ünlü önü s → 'z'",
            explanation = "'j' harfi her zaman 'y' okunur. Bir ünlünün önünde duran 's' harfi ise yumuşayarak 'z' olur.",
            examples = listOf(
                PronunciationExample("Jacke", "Ya-ke", "ceket"),
                PronunciationExample("Sommer", "Zo-ma", "yaz"),
                PronunciationExample("Suppe", "Zu-pe", "çorba")
            )
        ),
        PronunciationRule(
            id = "rule_umlaut",
            pattern = "ä / ö / ü / ß",
            turkishSound = "e / ö / ü / ss",
            title = "Özel Harfler (Umlaut & Eszett)",
            explanation = "'ö' ve 'ü' Türkçedeki gibidir. 'ä' açık 'e' gibi okunur. 'ß' (Eszett) ise keskin 's' sesi verir.",
            examples = listOf(
                PronunciationExample("Käse", "Ke-ze", "peynir"),
                PronunciationExample("Ich heiße", "İh hay-se", "benim adım"),
                PronunciationExample("frühstücken", "frü-ştü-kın", "kahvaltı yapmak")
            )
        )
    )

    /**
     * Builds a rich, varied Duolingo-style interactive exercise sequence for a lesson:
     * Mixes Multiple Choice (De->Tr with pronunciation), Pronunciation Match,
     * Tap the Pairs (4x2), and Word Bank Sentence Builder!
     */
    fun generateExercisesForLesson(lesson: Lesson): List<Exercise> {
        val lessonWords = lesson.wordIds.mapNotNull { wordsById[it] }
        if (lessonWords.isEmpty()) return emptyList()

        val distractorPool = allWords.filter { it.id !in lesson.wordIds }
        val exercises = mutableListOf<Exercise>()

        // 1. Multiple Choice (German + Turkish Pronunciation -> Turkish meaning) for first 2 words
        lessonWords.take(2).forEachIndexed { idx, target ->
            val distractors = (lessonWords.filter { it.id != target.id } + distractorPool)
                .map { it.turkish }
                .distinct()
                .filter { it != target.turkish }
                .shuffled()
                .take(3)
            val options = (distractors + target.turkish).shuffled()
            exercises.add(
                Exercise.MultipleChoiceDeToTr(
                    id = "${lesson.id}_mc_$idx",
                    word = target,
                    options = options,
                    correctOption = target.turkish
                )
            )
        }

        // 2. Pronunciation Challenge (Turkish phonetic spelling -> German word) for words 2..3
        lessonWords.drop(2).take(2).forEachIndexed { idx, target ->
            val otherWords = (lessonWords.filter { it.id != target.id } + distractorPool)
                .distinctBy { it.fullGerman }
                .shuffled()
                .take(3)
            exercises.add(
                Exercise.PronunciationMatch(
                    id = "${lesson.id}_pron_$idx",
                    word = target,
                    options = (otherWords + target).shuffled(),
                    correctWordId = target.id
                )
            )
        }

        // 3. Tap the Pairs (4 German <-> 4 Turkish)
        val pairWords = lessonWords.shuffled().take(4)
        if (pairWords.size >= 4) {
            exercises.add(
                Exercise.PairMatching(
                    id = "${lesson.id}_pairs",
                    word = pairWords.first(),
                    pairs = pairWords,
                    shuffledGerman = pairWords.shuffled(),
                    shuffledTurkish = pairWords.shuffled()
                )
            )
        }

        // 4. Word Bank Sentence Builder for 2 words from the lesson
        val builderWords = lessonWords.reversed().take(2)
        builderWords.forEachIndexed { idx, target ->
            val cleanSentence = target.exampleGerman
                .replace("!", "")
                .replace("?", "")
                .replace(".", "")
                .replace(",", "")
                .trim()
            val targetTokens = cleanSentence.split(Regex("\\s+")).filter { it.isNotBlank() }
            if (targetTokens.size in 2..7) {
                val extraTokens = listOf("nicht", "auch", "sehr", "und", "ein", "gut", "heute")
                    .filter { it !in targetTokens }
                    .shuffled()
                    .take(2)
                exercises.add(
                    Exercise.WordBankBuild(
                        id = "${lesson.id}_build_$idx",
                        word = target,
                        promptTurkish = target.exampleTurkish,
                        targetTokens = targetTokens,
                        availableTokens = (targetTokens + extraTokens).shuffled(),
                        pronunciationHint = target.examplePronunciation
                    )
                )
            }
        }

        // 5. Final recap Multiple Choice for remaining word if present
        lessonWords.lastOrNull()?.let { target ->
            val distractors = (lessonWords.filter { it.id != target.id } + distractorPool)
                .map { it.turkish }
                .distinct()
                .filter { it != target.turkish }
                .shuffled()
                .take(3)
            exercises.add(
                Exercise.MultipleChoiceDeToTr(
                    id = "${lesson.id}_final_mc",
                    word = target,
                    options = (distractors + target.turkish).shuffled(),
                    correctOption = target.turkish
                )
            )
        }

        return exercises
    }
}
