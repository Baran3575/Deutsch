package com.example.data

object CurriculumDataPart1 {

    val wordsUnits1To4: List<VocabWord> = listOf(
        // --- ÜNİTE 1: HALLO! (Tanışma, Selamlaşma, Sayılar) ---
        VocabWord(
            id = "u1_hallo", unitNumber = 1, lessonId = "u1_l1",
            german = "Hallo", turkish = "Merhaba",
            turkishPronunciation = "Ha-lo",
            pronunciationTip = "Almancada 'h' harfi kelime başında Türkçedeki gibi net okunur.",
            exampleGerman = "Hallo, ich bin Deniz!",
            examplePronunciation = "Ha-lo, ih bin De-niz!",
            exampleTurkish = "Merhaba, ben Deniz!"
        ),
        VocabWord(
            id = "u1_guten_morgen", unitNumber = 1, lessonId = "u1_l1",
            german = "Guten Morgen", turkish = "Günaydın",
            turkishPronunciation = "Gu-tın Mor-gın",
            pronunciationTip = "Kelime sonundaki '-en' hecesi hızlıca 'ın' gibi yumuşatılır.",
            exampleGerman = "Guten Morgen, Frau Kaya!",
            examplePronunciation = "Gu-tın Mor-gın, Frau Ka-ya!",
            exampleTurkish = "Günaydın, Bayan Kaya!"
        ),
        VocabWord(
            id = "u1_guten_tag", unitNumber = 1, lessonId = "u1_l1",
            german = "Guten Tag", turkish = "İyi günler",
            turkishPronunciation = "Gu-tın Tak",
            pronunciationTip = "Kelime sonundaki 'g' harfi genellikle 'k' gibi sertleşir.",
            exampleGerman = "Guten Tag, Herr Weber!",
            examplePronunciation = "Gu-tın Tak, Her Ve-ba!",
            exampleTurkish = "İyi günler, Bay Weber!"
        ),
        VocabWord(
            id = "u1_guten_abend", unitNumber = 1, lessonId = "u1_l1",
            german = "Guten Abend", turkish = "İyi akşamlar",
            turkishPronunciation = "Gu-tın A-bınt",
            pronunciationTip = "Kelime sonundaki 'd' harfi 't' sesine yaklaşır.",
            exampleGerman = "Guten Abend, alle zusammen!",
            examplePronunciation = "Gu-tın A-bınt, a-le tsu-za-mın!",
            exampleTurkish = "İyi akşamlar, hep birlikte!"
        ),
        VocabWord(
            id = "u1_tschuess", unitNumber = 1, lessonId = "u1_l1",
            german = "Tschüss", turkish = "Hoşça kal (samimi)",
            turkishPronunciation = "Çüs",
            pronunciationTip = "'tsch' harf grubu Türkçedeki 'ç' sesi gibi okunur.",
            exampleGerman = "Tschüss, bis morgen!",
            examplePronunciation = "Çüs, bis mor-gın!",
            exampleTurkish = "Hoşça kal, yarına kadar!"
        ),
        VocabWord(
            id = "u1_auf_wiedersehen", unitNumber = 1, lessonId = "u1_l1",
            german = "Auf Wiedersehen", turkish = "Görüşmek üzere (resmi)",
            turkishPronunciation = "Auf Vi-dır-ze-en",
            pronunciationTip = "'w' harfi 'v', 'ie' ise uzun 'i' sesi verir.",
            exampleGerman = "Auf Wiedersehen, Herr Lehrer!",
            examplePronunciation = "Auf Vi-dır-ze-en, Her Le-ra!",
            exampleTurkish = "Görüşmek üzere, öğretmenim!"
        ),
        VocabWord(
            id = "u1_ich_heisse", unitNumber = 1, lessonId = "u1_l2",
            german = "Ich heiße", turkish = "Benim adım",
            turkishPronunciation = "İh hay-se",
            pronunciationTip = "'ei' harfleri 'ay', 'ß' (Eszett) ise keskin 's' okunur.",
            exampleGerman = "Ich heiße Mert.",
            examplePronunciation = "İh hay-se Mert.",
            exampleTurkish = "Benim adım Mert."
        ),
        VocabWord(
            id = "u1_wie_heisst_du", unitNumber = 1, lessonId = "u1_l2",
            german = "Wie heißt du?", turkish = "Adın ne?",
            turkishPronunciation = "Vi hayst du?",
            pronunciationTip = "'w' harfi 'v', 'ie' ise uzun 'i' olarak telaffuz edilir.",
            exampleGerman = "Hallo! Wie heißt du?",
            examplePronunciation = "Ha-lo! Vi hayst du?",
            exampleTurkish = "Merhaba! Adın ne?"
        ),
        VocabWord(
            id = "u1_wie_gehts", unitNumber = 1, lessonId = "u1_l2",
            german = "Wie geht es dir?", turkish = "Nasılsın?",
            turkishPronunciation = "Vi geyt es diyr?",
            pronunciationTip = "'eh' birleşimi uzun 'e' sesi verir, 'h' okunmaz.",
            exampleGerman = "Hallo Ali, wie geht es dir?",
            examplePronunciation = "Ha-lo A-li, vi geyt es diyr?",
            exampleTurkish = "Merhaba Ali, nasılsın?"
        ),
        VocabWord(
            id = "u1_danke", unitNumber = 1, lessonId = "u1_l2",
            german = "Danke sehr", turkish = "Çok teşekkürler",
            turkishPronunciation = "Dan-ke ze-a",
            pronunciationTip = "Ünlü önündeki 's' harfi Türkçedeki 'z' gibi okunur.",
            exampleGerman = "Mir geht es gut, danke sehr!",
            examplePronunciation = "Miyr geyt es gut, dan-ke ze-a!",
            exampleTurkish = "İyiyim, çok teşekkürler!"
        ),
        VocabWord(
            id = "u1_komme_aus", unitNumber = 1, lessonId = "u1_l2",
            german = "Ich komme aus", turkish = "...'den geliyorum",
            turkishPronunciation = "İh ko-me aus",
            pronunciationTip = "'ich' kelimesindeki 'ch' ince ve yumuşak bir 'h' gibidir.",
            exampleGerman = "Ich komme aus der Türkei.",
            examplePronunciation = "İh ko-me aus dea Tür-kay.",
            exampleTurkish = "Türkiye'den geliyorum."
        ),
        VocabWord(
            id = "u1_freut_mich", unitNumber = 1, lessonId = "u1_l2",
            german = "Freut mich", turkish = "Tanıştığımıza memnun oldum",
            turkishPronunciation = "Froyt mih",
            pronunciationTip = "'eu' harf birleşimi her zaman 'oy' şeklinde okunur.",
            exampleGerman = "Hallo Anna, freut mich!",
            examplePronunciation = "Ha-lo A-na, froyt mih!",
            exampleTurkish = "Merhaba Anna, memnun oldum!"
        ),
        VocabWord(
            id = "u1_eins", unitNumber = 1, lessonId = "u1_l3",
            german = "eins", turkish = "bir (1)",
            turkishPronunciation = "ayns",
            pronunciationTip = "'ei' ikilisi kesinlikle 'ay' okunur.",
            exampleGerman = "Eins, zwei, drei, los!",
            examplePronunciation = "Ayns, tsvay, dray, los!",
            exampleTurkish = "Bir, iki, üç, başla!"
        ),
        VocabWord(
            id = "u1_zwei", unitNumber = 1, lessonId = "u1_l3",
            german = "zwei", turkish = "iki (2)",
            turkishPronunciation = "tsvay",
            pronunciationTip = "Almancada 'z' harfi 'ts' sesiyle okunur.",
            exampleGerman = "Ich habe zwei Hefte.",
            examplePronunciation = "İh ha-be tsvay Hef-te.",
            exampleTurkish = "İki defterim var."
        ),
        VocabWord(
            id = "u1_drei", unitNumber = 1, lessonId = "u1_l3",
            german = "drei", turkish = "üç (3)",
            turkishPronunciation = "dray",
            pronunciationTip = "'ei' harfleri 'ay' olarak okunur.",
            exampleGerman = "Wir sind drei Freunde.",
            examplePronunciation = "Viyr zint dray Froyn-de.",
            exampleTurkish = "Biz üç arkadaşız."
        ),
        VocabWord(
            id = "u1_fuenf", unitNumber = 1, lessonId = "u1_l3",
            german = "fünf", turkish = "beş (5)",
            turkishPronunciation = "fünf",
            pronunciationTip = "'ü' harfi Türkçedeki 'ü' ile aynıdır.",
            exampleGerman = "Ich bin fünfzehn Jahre alt.",
            examplePronunciation = "İh bin fünf-tseyn Ya-re alt.",
            exampleTurkish = "On beş yaşındayım."
        ),
        VocabWord(
            id = "u1_zehn", unitNumber = 1, lessonId = "u1_l3",
            german = "zehn", turkish = "on (10)",
            turkishPronunciation = "tseyn",
            pronunciationTip = "Başta 'z' -> 'ts', ortada 'eh' -> uzun 'e'.",
            exampleGerman = "Zehn Minuten Pause!",
            examplePronunciation = "Tseyn Mi-nu-tın Pau-ze!",
            exampleTurkish = "On dakika teneffüs!"
        ),
        VocabWord(
            id = "u1_zwanzig", unitNumber = 1, lessonId = "u1_l3",
            german = "zwanzig", turkish = "yirmi (20)",
            turkishPronunciation = "tsvan-tsih",
            pronunciationTip = "Sonundaki '-ig' eki yumuşak 'ih' gibi okunur.",
            exampleGerman = "In der Klasse sind zwanzig Schüler.",
            examplePronunciation = "İn dea Kla-se zint tsvan-tsih Şü-la.",
            exampleTurkish = "Sınıfta yirmi öğrenci var."
        ),

        // --- ÜNİTE 2: MEIN GYMNASIUM (Okulum ve Sınıfım) ---
        VocabWord(
            id = "u2_buch", unitNumber = 2, lessonId = "u2_l1",
            german = "Buch", article = "das", turkish = "kitap",
            turkishPronunciation = "das Buh",
            pronunciationTip = "'u' harfinden sonra gelen 'ch' gırtlaktan 'h' gibi okunur.",
            exampleGerman = "Das Buch ist sehr interessant.",
            examplePronunciation = "Das Buh ist ze-a in-te-re-sant.",
            exampleTurkish = "Kitap çok ilginç."
        ),
        VocabWord(
            id = "u2_bleistift", unitNumber = 2, lessonId = "u2_l1",
            german = "Bleistift", article = "der", turkish = "kurşun kalem",
            turkishPronunciation = "dea Blay-ştift",
            pronunciationTip = "Hecenin başındaki 'st' -> 'şt' olarak okunur.",
            exampleGerman = "Der Bleistift liegt auf dem Tisch.",
            examplePronunciation = "Dea Blay-ştift liykt auf dem Tiş.",
            exampleTurkish = "Kurşun kalem masanın üzerinde."
        ),
        VocabWord(
            id = "u2_heft", unitNumber = 2, lessonId = "u2_l1",
            german = "Heft", article = "das", turkish = "defter",
            turkishPronunciation = "das Heft",
            pronunciationTip = "Türkçe okunuşuna çok yakındır, kısa ve net 'e' ile okunur.",
            exampleGerman = "Mein Heft ist blau.",
            examplePronunciation = "Mayn Heft ist blau.",
            exampleTurkish = "Defterim mavi."
        ),
        VocabWord(
            id = "u2_tasche", unitNumber = 2, lessonId = "u2_l1",
            german = "Schultasche", article = "die", turkish = "okul çantası",
            turkishPronunciation = "di Şul-ta-şe",
            pronunciationTip = "'sch' her zaman Türkçedeki 'ş' sesini verir.",
            exampleGerman = "Die Schultasche ist schwer.",
            examplePronunciation = "Di Şul-ta-şe ist şve-a.",
            exampleTurkish = "Okul çantası ağır."
        ),
        VocabWord(
            id = "u2_radiergummi", unitNumber = 2, lessonId = "u2_l1",
            german = "Radiergummi", article = "der", turkish = "silgi",
            turkishPronunciation = "dea Ra-diyr-gu-mi",
            pronunciationTip = "'ie' uzun 'i' okunur; çift 'm' tek 'm' gibi yumuşak söylenir.",
            exampleGerman = "Hast du einen Radiergummi?",
            examplePronunciation = "Hast du ay-nın Ra-diyr-gu-mi?",
            exampleTurkish = "Silgin var mı?"
        ),
        VocabWord(
            id = "u2_tafel", unitNumber = 2, lessonId = "u2_l1",
            german = "Tafel", article = "die", turkish = "yazı tahtası",
            turkishPronunciation = "di Ta-fıl",
            pronunciationTip = "Sonundaki '-el' hecesi hafifçe 'ıl' diye söylenir.",
            exampleGerman = "Der Lehrer schreibt an die Tafel.",
            examplePronunciation = "Dea Le-ra şraypt an di Ta-fıl.",
            exampleTurkish = "Öğretmen tahtaya yazıyor."
        ),
        VocabWord(
            id = "u2_deutsch", unitNumber = 2, lessonId = "u2_l2",
            german = "Deutsch", turkish = "Almanca",
            turkishPronunciation = "Doyç",
            pronunciationTip = "'eu' -> 'oy', 'tsch' -> 'ç' olarak birleşir!",
            exampleGerman = "Ich lerne gern Deutsch.",
            examplePronunciation = "İh ler-ne gern Doyç.",
            exampleTurkish = "Almanca öğrenmeyi seviyorum."
        ),
        VocabWord(
            id = "u2_mathe", unitNumber = 2, lessonId = "u2_l2",
            german = "Mathematik", turkish = "Matematik",
            turkishPronunciation = "Ma-te-ma-tik",
            pronunciationTip = "'th' harfleri sade 't' gibi okunur.",
            exampleGerman = "Am Montag habe ich Mathematik.",
            examplePronunciation = "Am Mon-tak ha-be ih Ma-te-ma-tik.",
            exampleTurkish = "Pazartesi günü matematiğim var."
        ),
        VocabWord(
            id = "u2_geschichte", unitNumber = 2, lessonId = "u2_l2",
            german = "Geschichte", turkish = "Tarih",
            turkishPronunciation = "Ge-şih-te",
            pronunciationTip = "'sch' -> 'ş', ardından ince 'ch' -> yumuşak 'h'.",
            exampleGerman = "Geschichte ist mein Lieblingsfach.",
            examplePronunciation = "Ge-şih-te ist mayn Lip-lings-fah.",
            exampleTurkish = "Tarih benim en sevdiğim derstir."
        ),
        VocabWord(
            id = "u2_montag", unitNumber = 2, lessonId = "u2_l2",
            german = "Montag", article = "der", turkish = "Pazartesi",
            turkishPronunciation = "dea Mon-tak",
            pronunciationTip = "Günlerin tümünün artikeli 'der'dir!",
            exampleGerman = "Der Montag beginnt früh.",
            examplePronunciation = "Dea Mon-tak be-gint frü.",
            exampleTurkish = "Pazartesi erken başlıyor."
        ),
        VocabWord(
            id = "u2_mittwoch", unitNumber = 2, lessonId = "u2_l2",
            german = "Mittwoch", article = "der", turkish = "Çarşamba",
            turkishPronunciation = "dea Mit-voh",
            pronunciationTip = "'w' -> 'v' ve 'o' sonrası 'ch' -> 'h'.",
            exampleGerman = "Am Mittwoch haben wir Sport.",
            examplePronunciation = "Am Mit-voh ha-bın viyr Şport.",
            exampleTurkish = "Çarşamba günü beden eğitimimiz var."
        ),
        VocabWord(
            id = "u2_freitag", unitNumber = 2, lessonId = "u2_l2",
            german = "Freitag", article = "der", turkish = "Cuma",
            turkishPronunciation = "dea Fray-tak",
            pronunciationTip = "'ei' -> 'ay' ve sonundaki 'g' -> 'k'.",
            exampleGerman = "Am Freitag spielen wir Musik.",
            examplePronunciation = "Am Fray-tak şpi-lın viyr Mu-zik.",
            exampleTurkish = "Cuma günü müzik çalıyoruz."
        ),

        // --- ÜNİTE 3: MEINE FAMILIE (Ailem) ---
        VocabWord(
            id = "u3_mutter", unitNumber = 3, lessonId = "u3_l1",
            german = "Mutter", article = "die", turkish = "anne",
            turkishPronunciation = "di Mu-ta",
            pronunciationTip = "Kelime sonundaki '-er' genellikle yumuşak 'a' gibi duyulur.",
            exampleGerman = "Meine Mutter heißt Ayşe.",
            examplePronunciation = "May-ne Mu-ta hayst Ay-şe.",
            exampleTurkish = "Annemin adı Ayşe."
        ),
        VocabWord(
            id = "u3_vater", unitNumber = 3, lessonId = "u3_l1",
            german = "Vater", article = "der", turkish = "baba",
            turkishPronunciation = "dea Fa-ta",
            pronunciationTip = "Almanca kökenli kelimelerde 'v' harfi 'f' olarak okunur!",
            exampleGerman = "Mein Vater ist sehr nett.",
            examplePronunciation = "Mayn Fa-ta ist ze-a net.",
            exampleTurkish = "Babam çok kibardır."
        ),
        VocabWord(
            id = "u3_schwester", unitNumber = 3, lessonId = "u3_l1",
            german = "Schwester", article = "die", turkish = "kız kardeş",
            turkishPronunciation = "di Şves-ta",
            pronunciationTip = "'schw' birleşimi 'şv' sesi üretir.",
            exampleGerman = "Ich habe eine Schwester.",
            examplePronunciation = "İh ha-be ay-ne Şves-ta.",
            exampleTurkish = "Bir kız kardeşim var."
        ),
        VocabWord(
            id = "u3_bruder", unitNumber = 3, lessonId = "u3_l1",
            german = "Bruder", article = "der", turkish = "erkek kardeş",
            turkishPronunciation = "dea Bru-da",
            pronunciationTip = "Sonundaki '-er' hecesi kısa 'a' gibi biter.",
            exampleGerman = "Mein Bruder spielt Fußball.",
            examplePronunciation = "Mayn Bru-da şpiylt Fus-bal.",
            exampleTurkish = "Erkek kardeşim futbol oynuyor."
        ),
        VocabWord(
            id = "u3_eltern", unitNumber = 3, lessonId = "u3_l1",
            german = "Eltern", article = "die", turkish = "ebeveynler (anne-baba)",
            turkishPronunciation = "di El-tırn",
            pronunciationTip = "Çoğul isimlerin artikeli daima 'die' olur.",
            exampleGerman = "Meine Eltern wohnen in İzmir.",
            examplePronunciation = "May-ne El-tırn vo-nın in İz-mir.",
            exampleTurkish = "Ailem İzmir'de yaşıyor."
        ),
        VocabWord(
            id = "u3_grossmutter", unitNumber = 3, lessonId = "u3_l1",
            german = "Großmutter", article = "die", turkish = "büyükanne",
            turkishPronunciation = "di Gros-mu-ta",
            pronunciationTip = "'ß' harfi çift 's' sesi verir ve önceki ünlüyü uzatır.",
            exampleGerman = "Meine Großmutter kocht super.",
            examplePronunciation = "May-ne Gros-mu-ta koht zu-pa.",
            exampleTurkish = "Büyükannem harika yemek yapar."
        ),
        VocabWord(
            id = "u3_arzt", unitNumber = 3, lessonId = "u3_l2",
            german = "Arzt", article = "der", turkish = "doktor",
            turkishPronunciation = "dea Artst",
            pronunciationTip = "'z' harfi burada da 'ts' olarak okunur.",
            exampleGerman = "Mein Onkel ist Arzt.",
            examplePronunciation = "Mayn On-kıl ist Artst.",
            exampleTurkish = "Amcam doktordur."
        ),
        VocabWord(
            id = "u3_lehrerin", unitNumber = 3, lessonId = "u3_l2",
            german = "Lehrerin", article = "die", turkish = "kadın öğretmen",
            turkishPronunciation = "di Le-re-rin",
            pronunciationTip = "'eh' uzun 'e' sesi verir, '-in' eki mesleği dişil yapar.",
            exampleGerman = "Die Lehrerin erklärt die Aufgabe.",
            examplePronunciation = "Di Le-re-rin er-klert di Auf-ga-be.",
            exampleTurkish = "Öğretmen ödevi açıklıyor."
        ),
        VocabWord(
            id = "u3_schueler", unitNumber = 3, lessonId = "u3_l2",
            german = "Schüler", article = "der", turkish = "öğrenci",
            turkishPronunciation = "dea Şü-la",
            pronunciationTip = "'sch' -> 'ş', uzun 'ü' ve sonda yumuşak 'a'.",
            exampleGerman = "Ich bin Schüler in der 9. Klasse.",
            examplePronunciation = "İh bin Şü-la in dea noyn-tın Kla-se.",
            exampleTurkish = "9. sınıfta öğrenciyim."
        ),
        VocabWord(
            id = "u3_ingenieur", unitNumber = 3, lessonId = "u3_l2",
            german = "Ingenieur", article = "der", turkish = "mühendis",
            turkishPronunciation = "dea İn-je-nyör",
            pronunciationTip = "Fransızca kökenli olduğu için 'g' -> 'j', 'eur' -> 'ör' okunur.",
            exampleGerman = "Mein Vater arbeitet als Ingenieur.",
            examplePronunciation = "Mayn Fa-ta ar-bay-tıt als İn-je-nyör.",
            exampleTurkish = "Babam mühendis olarak çalışıyor."
        ),
        VocabWord(
            id = "u3_familie", unitNumber = 3, lessonId = "u3_l2",
            german = "Familie", article = "die", turkish = "aile",
            turkishPronunciation = "di Fa-mi-li-ye",
            pronunciationTip = "Sonundaki '-ie' burada 'i-ye' şeklinde yumuşak geçer.",
            exampleGerman = "Meine Familie ist sehr groß.",
            examplePronunciation = "May-ne Fa-mi-li-ye ist ze-a gros.",
            exampleTurkish = "Ailem çok büyük."
        ),
        VocabWord(
            id = "u3_kind", unitNumber = 3, lessonId = "u3_l2",
            german = "Kind", article = "das", turkish = "çocuk",
            turkishPronunciation = "das Kint",
            pronunciationTip = "Kelime sonundaki 'd' harfi 't' olarak sertleşir.",
            exampleGerman = "Das Kind lernt schnell.",
            examplePronunciation = "Das Kint lernt şnel.",
            exampleTurkish = "Çocuk hızlı öğreniyor."
        ),

        // --- ÜNİTE 4: DER ALLTAG (Günlük Yaşam ve Saatler) ---
        VocabWord(
            id = "u4_wie_spaet", unitNumber = 4, lessonId = "u4_l1",
            german = "Wie spät ist es?", turkish = "Saat kaç?",
            turkishPronunciation = "Vi şpeyt ist es?",
            pronunciationTip = "'sp' kelime başında 'şp', 'ä' ise açık 'e' gibi okunur.",
            exampleGerman = "Entschuldigung, wie spät ist es?",
            examplePronunciation = "Ent-şul-di-gung, vi şpeyt ist es?",
            exampleTurkish = "Affedersiniz, saat kaç?"
        ),
        VocabWord(
            id = "u4_uhr", unitNumber = 4, lessonId = "u4_l1",
            german = "Uhr", article = "die", turkish = "saat",
            turkishPronunciation = "di Ua",
            pronunciationTip = "'uh' uzun 'u' sesi verir, 'h' okunmaz.",
            exampleGerman = "Es ist acht Uhr.",
            examplePronunciation = "Es ist aht Ua.",
            exampleTurkish = "Saat sekiz."
        ),
        VocabWord(
            id = "u4_halb", unitNumber = 4, lessonId = "u4_l1",
            german = "halb", turkish = "buçuk (yarım)",
            turkishPronunciation = "halp",
            pronunciationTip = "Sonundaki 'b' harfi 'p' gibi okunur. Dikkat: halb acht = 07:30!",
            exampleGerman = "Der Unterricht beginnt um halb neun.",
            examplePronunciation = "Dea Un-ta-riht be-gint um halp noyn.",
            exampleTurkish = "Ders sekiz buçukta başlıyor."
        ),
        VocabWord(
            id = "u4_viertel", unitNumber = 4, lessonId = "u4_l1",
            german = "Viertel", article = "das", turkish = "çeyrek",
            turkishPronunciation = "das Fir-tıl",
            pronunciationTip = "Başta 'v' -> 'f', 'ie' -> 'i'.",
            exampleGerman = "Es ist Viertel nach zehn.",
            examplePronunciation = "Es ist Fir-tıl nah tseyn.",
            exampleTurkish = "Saat onu çeyrek geçiyor."
        ),
        VocabWord(
            id = "u4_heute", unitNumber = 4, lessonId = "u4_l1",
            german = "heute", turkish = "bugün",
            turkishPronunciation = "hoy-te",
            pronunciationTip = "'eu' harfleri 'oy' sesi verir.",
            exampleGerman = "Heute habe ich viel Zeit.",
            examplePronunciation = "Hoy-te ha-be ih fiyl Tsayt.",
            exampleTurkish = "Bugün çok vaktim var."
        ),
        VocabWord(
            id = "u4_morgen", unitNumber = 4, lessonId = "u4_l1",
            german = "morgen", turkish = "yarın",
            turkishPronunciation = "mor-gın",
            pronunciationTip = "Küçük harfle 'morgen' yarın, büyük harfle 'der Morgen' sabah demektir.",
            exampleGerman = "Bis morgen in der Schule!",
            examplePronunciation = "Bis mor-gın in dea Şu-le!",
            exampleTurkish = "Yarın okulda görüşürüz!"
        ),
        VocabWord(
            id = "u4_aufstehen", unitNumber = 4, lessonId = "u4_l2",
            german = "aufstehen", turkish = "yataktan kalkmak",
            turkishPronunciation = "auf-şte-en",
            pronunciationTip = "Ayrılabilen fiil! 'st' -> 'şt' olarak okunur.",
            exampleGerman = "Ich stehe um sieben Uhr auf.",
            examplePronunciation = "İh şte-e um zi-bın Ua auf.",
            exampleTurkish = "Saat yedide kalkıyorum."
        ),
        VocabWord(
            id = "u4_fruehstuecken", unitNumber = 4, lessonId = "u4_l2",
            german = "frühstücken", turkish = "kahvaltı yapmak",
            turkishPronunciation = "frü-ştü-kın",
            pronunciationTip = "'üh' uzun 'ü', 'st' -> 'şt', 'ck' -> sert 'k'.",
            exampleGerman = "Wir frühstücken zusammen.",
            examplePronunciation = "Viyr frü-ştü-kın tsu-za-mın.",
            exampleTurkish = "Birlikte kahvaltı yapıyoruz."
        ),
        VocabWord(
            id = "u4_lernen", unitNumber = 4, lessonId = "u4_l2",
            german = "lernen", turkish = "öğrenmek / ders çalışmak",
            turkishPronunciation = "ler-nın",
            pronunciationTip = "Sonundaki '-en' hafifçe 'ın' olarak okunur.",
            exampleGerman = "Ich lerne jeden Tag neue Wörter.",
            examplePronunciation = "İh ler-ne ye-dın Tak no-ye Vör-ta.",
            exampleTurkish = "Her gün yeni kelimeler öğreniyorum."
        ),
        VocabWord(
            id = "u4_hausaufgaben", unitNumber = 4, lessonId = "u4_l2",
            german = "Hausaufgaben", article = "die", turkish = "ev ödevleri",
            turkishPronunciation = "di Haus-auf-ga-bın",
            pronunciationTip = "Bileşik kelime: Haus (ev) + Aufgaben (görevler).",
            exampleGerman = "Am Nachmittag mache ich Hausaufgaben.",
            examplePronunciation = "Am Nah-mi-tak ma-he ih Haus-auf-ga-bın.",
            exampleTurkish = "Öğleden sonra ev ödevlerimi yapıyorum."
        ),
        VocabWord(
            id = "u4_schlafen", unitNumber = 4, lessonId = "u4_l2",
            german = "schlafen", turkish = "uyumak",
            turkishPronunciation = "şla-fın",
            pronunciationTip = "'sch' -> 'ş', uzun 'a' sesiyle söylenir.",
            exampleGerman = "Ich gehe um zehn Uhr schlafen.",
            examplePronunciation = "İh ge-e um tseyn Ua şla-fın.",
            exampleTurkish = "Saat onda uyumaya gidiyorum."
        )
    )
}
