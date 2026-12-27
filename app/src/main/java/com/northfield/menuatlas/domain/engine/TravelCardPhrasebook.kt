package com.northfield.menuatlas.domain.engine

import com.northfield.menuatlas.domain.model.AllergenType
import com.northfield.menuatlas.domain.model.ChefCardPayload
import com.northfield.menuatlas.domain.model.CrossContamIconType
import com.northfield.menuatlas.domain.model.CrossContaminationRule
import com.northfield.menuatlas.domain.model.TravelLanguage

object TravelCardPhrasebook {

    val supportedLanguages: List<TravelLanguage> = listOf(
        TravelLanguage("ja", "Japanese", "日本語"),
        TravelLanguage("es", "Spanish", "Español"),
        TravelLanguage("fr", "French", "Français"),
        TravelLanguage("it", "Italian", "Italiano"),
        TravelLanguage("de", "German", "Deutsch"),
        TravelLanguage("pt", "Portuguese", "Português"),
        TravelLanguage("zh", "Chinese (Mandarin)", "简体中文"),
        TravelLanguage("ko", "Korean", "한국어"),
        TravelLanguage("th", "Thai", "ไทย"),
        TravelLanguage("vi", "Vietnamese", "Tiếng Việt"),
        TravelLanguage("hi", "Hindi", "हिन्दी"),
        TravelLanguage("id", "Indonesian", "Bahasa Indonesia"),
        TravelLanguage("tr", "Turkish", "Türkçe"),
        TravelLanguage("ar", "Arabic", "العربية", isRtl = true),
        TravelLanguage("el", "Greek", "Ελληνικά"),
        TravelLanguage("nl", "Dutch", "Nederlands"),
        TravelLanguage("pl", "Polish", "Polski"),
        TravelLanguage("sv", "Swedish", "Svenska"),
        TravelLanguage("da", "Danish", "Dansk"),
        TravelLanguage("no", "Norwegian", "Norsk"),
        TravelLanguage("fi", "Finnish", "Suomi"),
        TravelLanguage("he", "Hebrew", "עברית", isRtl = true),
        TravelLanguage("cs", "Czech", "Čeština"),
        TravelLanguage("hu", "Hungarian", "Magyar"),
        TravelLanguage("ru", "Russian", "Русский"),
        TravelLanguage("en", "English", "English"),
    )

    private val headlines: Map<String, Pair<String, String>> = mapOf(
        "en" to Pair(
            "SEVERE FOOD ALLERGY — MEDICAL EMERGENCY",
            "Even trace amounts or cross-contact can cause a severe reaction. Please prepare safely:",
        ),
        "ja" to Pair(
            "重度の食物アレルギーがあります（緊急注意）",
            "微量や調理器具の共用でも重いアレルギー反応を起こします。以下の食材・出汁を避けてください：",
        ),
        "es" to Pair(
            "ALERGIA ALIMENTARIA GRAVE — RIESGO MÉDICO",
            "Incluso trazas o contaminación cruzada pueden causar una reacción grave. Por favor evite:",
        ),
        "fr" to Pair(
            "ALLERGIE ALIMENTAIRE SÉVÈRE — URGENCE MÉDICALE",
            "Même des traces ou une contamination croisée peuvent provoquer une réaction grave :",
        ),
        "it" to Pair(
            "ALLERGIA ALIMENTARE GRAVE — EMERGENZA MEDICA",
            "Anche minime tracce o contaminazione crociata possono causare una reazione grave:",
        ),
        "de" to Pair(
            "SCHWERE LEBENSMITTELALLERGIE — MEDIZINISCHER NOTFALL",
            "Selbst kleinste Spuren oder Kreuzkontamination können eine schwere Reaktion auslösen:",
        ),
        "pt" to Pair(
            "ALERGIA ALIMENTAR GRAVE — EMERGÊNCIA MÉDICA",
            "Mesmo vestígios ou contaminação cruzada podem causar reação grave. Por favor evite:",
        ),
        "zh" to Pair(
            "严重食物过敏 — 医疗警示",
            "即使微量或交叉污染也可能引发严重过敏反应。请勿使用以下食材或汤底：",
        ),
        "ko" to Pair(
            "심각한 식품 알레르기 — 응급 주의",
            "미량이나 교차 오염만으로도 심각한 반응이 일어날 수 있습니다. 아래 재료를 피해 주세요:",
        ),
        "th" to Pair(
            "แพ้อาหารรุนแรง — เหตุฉุกเฉินทางการแพทย์",
            "แม้ปริมาณเล็กน้อยหรือการปนเปื้อนข้ามอาจทำให้เกิดอาการแพ้รุนแรง โปรดหลีกเลี่ยง:",
        ),
        "vi" to Pair(
            "DỊ ỨNG THỰC PHẨM NẶNG — KHẨN CẤP Y TẾ",
            "Ngay cả lượng nhỏ hoặc nhiễm chéo cũng có thể gây phản ứng nghiêm trọng. Xin tránh:",
        ),
        "hi" to Pair(
            "गंभीर खाद्य एलर्जी — चिकित्सीय चेतावनी",
            "थोड़ी सी मात्रा या क्रॉस-संपर्क से भी गंभीर प्रतिक्रिया हो सकती है। कृपया इनसे बचें:",
        ),
        "id" to Pair(
            "ALERGI MAKANAN BERAT — DARURAT MEDIS",
            "Sedikit sisa atau kontaminasi silang dapat memicu reaksi berat. Mohon hindari:",
        ),
        "tr" to Pair(
            "CİDDİ BESİN ALERJİSİ — TIBBİ ACİL DURUM",
            "Eser miktarda bile veya çapraz bulaşma yoluyla ciddi reaksiyon gelişebilir:",
        ),
        "ar" to Pair(
            "حساسية طعام شديدة — تنبيه طبي طارئ",
            "حتى الآثار الضئيلة أو التلوث المتبادل قد يسبب رد فعل خطير. يرجى تجنب:",
        ),
        "el" to Pair(
            "ΣΟΒΑΡΗ ΤΡΟΦΙΚΗ ΑΛΛΕΡΓΙΑ — ΙΑΤΡΙΚΟ ΕΠΕΙΓΟΝ",
            "Ακόμη και ίχνη ή επιμόλυνση μπορεί να προκαλέσουν σοβαρή αντίδραση. Παρακαλώ αποφύγετε:",
        ),
        "nl" to Pair(
            "ERNSTIGE VOEDSELALLERGIE — MEDISCH NOODGEVAL",
            "Zelfs sporen of kruisbesmetting kunnen een ernstige reactie veroorzaken. Vermijd a.u.b.:",
        ),
        "pl" to Pair(
            "CIĘŻKA ALERGIA POKARMOWA — ZAGROŻENIE ZDROWIA",
            "Nawet śladowe ilości lub zanieczyszczenie krzyżowe mogą wywołać ciężką reakcję:",
        ),
        "sv" to Pair(
            "ALLVARLIG MATALLERGI — MEDICINSK VARNING",
            "Även spår eller korskontaminering kan orsaka en allvarlig reaktion. Undvik:",
        ),
        "da" to Pair(
            "ALVORLIG FØDEVAREALLERGI — MEDICINSK ADVARSEL",
            "Selv spor eller krydskontaminering kan udløse en alvorlig reaktion. Undgå venligst:",
        ),
        "no" to Pair(
            "ALVORLIG MATALLERGI — MEDISINSK ADVARSEL",
            "Selv spor eller krysskontaminering kan gi alvorlig reaksjon. Vennligst unngå:",
        ),
        "fi" to Pair(
            "VAKAVA RUOKA-AINEALLERGIA — LÄÄKETIETEELLINEN VAROITUS",
            "Pienetkin jäämät tai ristikontaminaatio voivat aiheuttaa vakavan reaktion. Vältä:",
        ),
        "he" to Pair(
            "אלרגיה חמורה למזון — אזהרה רפואית",
            "אפילו עקבות מזעריים או זיהום משני עלולים לגרום לתגובה מסכנת חיים. נא להימנע מ:",
        ),
        "cs" to Pair(
            "ZÁVAŽNÁ POTRAVINOVÁ ALERGIE — ZDRAVOTNÍ RIZIKO",
            "I stopové množství nebo křížová kontaminace mohou vyvolat silnou reakci:",
        ),
        "hu" to Pair(
            "SÚLYOS ÉTELALLERGIA — ORVOSI VÉSZHELYZET",
            "Még nyomokban vagy keresztszennyeződéssel is súlyos reakciót válthat ki:",
        ),
        "ru" to Pair(
            "ТЯЖЁЛАЯ ПИЩЕВАЯ АЛЛЕРГИЯ — МЕДИЦИНСКАЯ ТРЕВОГА",
            "Даже следы или перекрёстное загрязнение могут вызвать тяжёлую реакцию. Исключите:",
        ),
    )

    private val allergenTranslations: Map<AllergenType, Map<String, String>> = mapOf(
        AllergenType.PEANUTS to mapOf(
            "ja" to "ピーナッツ・落花生", "es" to "Cacahuetes / Maní", "fr" to "Arachides / Cacahuètes",
            "it" to "Arachidi", "de" to "Erdnüsse", "pt" to "Amendoim", "zh" to "花生",
            "ko" to "땅콩", "th" to "ถั่วลิสง", "vi" to "Đậu phộng / Lạc", "hi" to "मूंगफली",
            "id" to "Kacang tanah", "tr" to "Yer fıstığı", "ar" to "الفول السوداني", "el" to "Φιστίκια",
            "nl" to "Pinda's", "pl" to "Orzeszki ziemne", "sv" to "Jordnötter", "da" to "Jordnødder",
            "no" to "Peanøtter", "fi" to "Maapähkinä", "he" to "בוטנים", "cs" to "Arašídy",
            "hu" to "Földimogyoró", "ru" to "Арахис",
        ),
        AllergenType.TREE_NUTS to mapOf(
            "ja" to "木の実・ナッツ類", "es" to "Frutos secos (almendras, nueces)", "fr" to "Fruits à coque",
            "it" to "Frutta a guscio", "de" to "Schalenfrüchte / Nüsse", "pt" to "Frutos de casca rija",
            "zh" to "坚果类", "ko" to "견과류", "th" to "ถั่วเปลือกแข็ง", "vi" to "Các loại hạt cây",
            "hi" to "मेवे (बादाम, काजू)", "id" to "Kacang pohon", "tr" to "Sert kabuklu yemişler",
            "ar" to "المكسرات", "el" to "Ξηροί καρποί", "nl" to "Noten", "pl" to "Orzechy",
            "sv" to "Nötter", "da" to "Nødder", "no" to "Nøtter", "fi" to "Pähkinät", "he" to "אגוזים",
            "cs" to "Skořápkové plody", "hu" to "Diófélék", "ru" to "Орехи",
        ),
        AllergenType.MILK to mapOf(
            "ja" to "乳製品・牛乳・バター", "es" to "Leche y lácteos", "fr" to "Lait et produits laitiers",
            "it" to "Latte e latticini", "de" to "Milch & Milchprodukte", "pt" to "Leite e laticínios",
            "zh" to "牛奶及乳制品", "ko" to "우유 및 유제품", "th" to "นมและผลิตภัณฑ์จากนม",
            "vi" to "Sữa và chế phẩm sữa", "hi" to "दूध और डेयरी", "id" to "Susu & produk olahan",
            "tr" to "Süt ve süt ürünleri", "ar" to "الحليب ومشتقاته", "el" to "Γάλα & γαλακτοκομικά",
            "nl" to "Melk & zuivel", "pl" to "Mleko i nabiał", "sv" to "Mjölk & mejeri",
            "da" to "Mælk", "no" to "Melk", "fi" to "Maito", "he" to "חלב ומוצריו",
            "cs" to "Mléko", "hu" to "Tej", "ru" to "Молоко",
        ),
        AllergenType.EGGS to mapOf(
            "ja" to "卵・マヨネーズ", "es" to "Huevos", "fr" to "Œufs", "it" to "Uova",
            "de" to "Eier", "pt" to "Ovos", "zh" to "鸡蛋", "ko" to "달걀", "th" to "ไข่",
            "vi" to "Trứng", "hi" to "अंडा", "id" to "Telur", "tr" to "Yumurta", "ar" to "البيض",
            "el" to "Αυγά", "nl" to "Eieren", "pl" to "Jaja", "sv" to "Ägg", "da" to "Æg",
            "no" to "Egg", "fi" to "Kananmuna", "he" to "ביצים", "cs" to "Vejce", "hu" to "Tojás", "ru" to "Яйца",
        ),
        AllergenType.WHEAT_GLUTEN to mapOf(
            "ja" to "小麦・グルテン・醤油", "es" to "Trigo y gluten", "fr" to "Blé et gluten",
            "it" to "Grano e glutine", "de" to "Weizen & Gluten", "pt" to "Trigo e glúten",
            "zh" to "小麦 / 面筋 / 麸质", "ko" to "밀 / 글루텐", "th" to "ข้าวสาลีและกลูเตน",
            "vi" to "Lúa mì & gluten", "hi" to "गेहूं और ग्लूटेन", "id" to "Gandum & gluten",
            "tr" to "Buğday ve gluten", "ar" to "القمح والجلوتين", "el" to "Σιτάρι & γλουτένη",
            "nl" to "Tarwe & gluten", "pl" to "Pszenica i gluten", "sv" to "Vete & gluten",
            "da" to "Hvede & gluten", "no" to "Hvete & gluten", "fi" to "Vehnä & gluteeni",
            "he" to "חיטה וגלוטן", "cs" to "Pšenice a lepek", "hu" to "Búza és glutén", "ru" to "Пшеница и глютен",
        ),
        AllergenType.SOY to mapOf(
            "ja" to "大豆・豆腐・味噌", "es" to "Soja", "fr" to "Soja", "it" to "Soia",
            "de" to "Soja", "pt" to "Soja", "zh" to "大豆 / 酱油", "ko" to "대두 / 콩",
            "th" to "ถั่วเหลือง", "vi" to "Đậu nành", "hi" to "सोया", "id" to "Kedelai",
            "tr" to "Soya", "ar" to "فول الصويا", "el" to "Σόγια", "nl" to "Soja", "pl" to "Soja",
            "sv" to "Soja", "da" to "Soja", "no" to "Soya", "fi" to "Soija", "he" to "סויה",
            "cs" to "Sója", "hu" to "Szója", "ru" to "Соя",
        ),
        AllergenType.FISH to mapOf(
            "ja" to "魚・かつお出汁・魚醤", "es" to "Pescado y caldos de pescado",
            "fr" to "Poisson et fumet", "it" to "Pesce e acciughe", "de" to "Fisch",
            "pt" to "Peixe", "zh" to "鱼类及鱼露", "ko" to "생선 및 어묵/액젓", "th" to "ปลาและน้ำปลา",
            "vi" to "Cá và nước mắm", "hi" to "मछली", "id" to "Ikan & saus ikan", "tr" to "Balık",
            "ar" to "السمك", "el" to "Ψάρι", "nl" to "Vis", "pl" to "Ryby", "sv" to "Fisk",
            "da" to "Fisk", "no" to "Fisk", "fi" to "Kala", "he" to "דגים", "cs" to "Ryby",
            "hu" to "Hal", "ru" to "Рыба",
        ),
        AllergenType.CRUSTACEANS to mapOf(
            "ja" to "甲殻類（エビ・カニ）", "es" to "Mariscos crustáceos (gambas, cangrejo)",
            "fr" to "Crustacés (crevettes, crabe)", "it" to "Crostacei (gamberi, granchio)",
            "de" to "Krebstiere (Garnelen, Krabben)", "pt" to "Crustáceos (camarão, caranguejo)",
            "zh" to "甲壳类海鲜（虾、蟹）", "ko" to "갑각류 (새우, 게)", "th" to "กุ้งและปู",
            "vi" to "Giáp xác (tôm, cua)", "hi" to "झींगा और केकड़ा", "id" to "Udang & kepiting",
            "tr" to "Kabuklular (karides, yengeç)", "ar" to "القشريات (الروبيان والسلطعون)",
            "el" to "Οστρακοειδή", "nl" to "Schaaldieren", "pl" to "Skorupiaki", "sv" to "Kräftdjur",
            "da" to "Krebsdyr", "no" to "Skalldyr", "fi" to "Äyriäiset", "he" to "סרטנים",
            "cs" to "Korýši", "hu" to "Rákfélék", "ru" to "Ракообразные",
        ),
        AllergenType.MOLLUSCS to mapOf(
            "ja" to "軟体動物（貝・イカ・タコ・オイスターソース）", "es" to "Moluscos (almejas, calamares)",
            "fr" to "Mollusques (moules, calamars)", "it" to "Molluschi (cozze, calamari)",
            "de" to "Weichtiere (Muscheln, Tintenfisch)", "pt" to "Moluscos (amêijoas, lulas)",
            "zh" to "软体贝类（蚝油、鱿鱼、贝壳）", "ko" to "연체동물 (조개, 오징어, 굴소스)",
            "th" to "หอย หมึก และซอสหอยนางรม", "vi" to "Nhuyễn thể (nghêu, mực, dầu hào)",
            "hi" to "सीप और स्क्विड", "id" to "Kerang, cumi & saus tiram", "tr" to "Yumuşakçalar",
            "ar" to "الرخويات (المحار والحبار)", "el" to "Μαλάκια", "nl" to "Weekdieren",
            "pl" to "Mięczaki", "sv" to "Blötdjur", "da" to "Bløddyr", "no" to "Bløtdyr",
            "fi" to "Nilviäiset", "he" to "רכיכות", "cs" to "Měkkýši", "hu" to "Puhatestűek",
            "ru" to "Моллюски",
        ),
        AllergenType.SESAME to mapOf(
            "ja" to "ごま・ごま油", "es" to "Sésamo / Ajonjolí", "fr" to "Sésame",
            "it" to "Sesamo", "de" to "Sesam", "pt" to "Sésamo / Gergelim", "zh" to "芝麻及香油",
            "ko" to "참깨 및 참기름", "th" to "งาและน้ำมันงา", "vi" to "Mè / Vừng", "hi" to "तिल",
            "id" to "Wijen", "tr" to "Susam", "ar" to "السمسم والطحينة", "el" to "Σουσάμι",
            "nl" to "Sesam", "pl" to "Sezam", "sv" to "Sesam", "da" to "Sesam", "no" to "Sesam",
            "fi" to "Seesami", "he" to "שומשום וטחינה", "cs" to "Sezam", "hu" to "Szezámmag",
            "ru" to "Кунжут",
        ),
        AllergenType.MUSTARD to mapOf(
            "ja" to "からし・マスタード", "es" to "Mostaza", "fr" to "Moutarde", "it" to "Senape",
            "de" to "Senf", "pt" to "Mostarda", "zh" to "芥末", "ko" to "겨자 / 머스터드",
            "th" to "มัสตาร์ด", "vi" to "Mù tạt", "hi" to "सरसों / राई", "id" to "Mustard",
            "tr" to "Hardal", "ar" to "الخردل", "el" to "Μουστάρδα", "nl" to "Mosterd",
            "pl" to "Gorczyca", "sv" to "Senap", "da" to "Sennep", "no" to "Sennep",
            "fi" to "Sinappi", "he" to "חרדל", "cs" to "Hořčice", "hu" to "Mustár", "ru" to "Горчица",
        ),
        AllergenType.CELERY to mapOf(
            "ja" to "セロリ", "es" to "Apio", "fr" to "Céleri", "it" to "Sedano",
            "de" to "Sellerie", "pt" to "Aipo", "zh" to "芹菜", "ko" to "셀러리",
            "th" to "ขึ้นฉ่าย", "vi" to "Cần tây", "hi" to "अजवाइन", "id" to "Seledri",
            "tr" to "Kereviz", "ar" to "الكرفس", "el" to "Σέλινο", "nl" to "Selderij",
            "pl" to "Seler", "sv" to "Selleri", "da" to "Selleri", "no" to "Selleri",
            "fi" to "Selleri", "he" to "סלרי", "cs" to "Celer", "hu" to "Zeller", "ru" to "Сельдерей",
        ),
        AllergenType.LUPIN to mapOf(
            "ja" to "ルピナス豆", "es" to "Altramuces", "fr" to "Lupin", "it" to "Lupini",
            "de" to "Lupinen", "pt" to "Tremoço", "zh" to "羽扇豆", "ko" to "루핀",
            "th" to "ถั่วลูปิน", "vi" to "Đậu lupin", "hi" to "ल्यूपिन", "id" to "Kacang lupin",
            "tr" to "Acı bakla", "ar" to "الترمس", "el" to "Λούπινο", "nl" to "Lupine",
            "pl" to "Łubin", "sv" to "Lupin", "da" to "Lupin", "no" to "Lupin",
            "fi" to "Lupiini", "he" to "תורמוס", "cs" to "Vlčí bob", "hu" to "Csillagfürt", "ru" to "Люпин",
        ),
        AllergenType.SULPHITES to mapOf(
            "ja" to "亜硫酸塩", "es" to "Sulfitos", "fr" to "Sulfites", "it" to "Solfiti",
            "de" to "Sulfite", "pt" to "Sulfitos", "zh" to "亚硫酸盐", "ko" to "아황산염",
            "th" to "ซัลไฟต์", "vi" to "Sulfite", "hi" to "सल्फाइट्स", "id" to "Sulfit",
            "tr" to "Sülfitler", "ar" to "الكبريتيت", "el" to "Θειώδη", "nl" to "Sulfieten",
            "pl" to "Siarczyny", "sv" to "Sulfiter", "da" to "Sulfitter", "no" to "Sulfitter",
            "fi" to "Sulfiitit", "he" to "סולפיטים", "cs" to "Siřičitany", "hu" to "Szulfitok", "ru" to "Сульфиты",
        ),
    )

    private val prepRules: Map<CrossContamIconType, Pair<String, Map<String, String>>> = mapOf(
        CrossContamIconType.SHARED_FRYER to Pair(
            "No shared fryer oil with allergen foods",
            mapOf(
                "ja" to "同じ揚げ油を使用しないでください",
                "es" to "No usar aceite de freidora compartido",
                "fr" to "Pas d'huile de friture partagée",
                "it" to "Non usare olio di frittura condiviso",
                "de" to "Kein geteiltes Frittieröl verwenden",
                "pt" to "Não usar óleo de fritura compartilhado",
                "zh" to "请勿共用炸锅油",
                "ko" to "공용 튀김 기름을 사용하지 마세요",
                "th" to "ห้ามใช้น้ำมันทอดร่วมกัน",
                "vi" to "Không dùng chung dầu chiên",
                "hi" to "साझा फ्रायर तेल का उपयोग न करें",
                "id" to "Jangan gunakan minyak goreng bersama",
                "tr" to "Ortak kızartma yağı kullanmayın",
                "ar" to "لا تستخدم زيت قلي مشترك",
            ),
        ),
        CrossContamIconType.SHARED_GRILL_WOK to Pair(
            "Clean grill, pan, or wok before cooking",
            mapOf(
                "ja" to "調理前にフライパン・中華鍋・網を洗ってください",
                "es" to "Limpiar plancha, sartén o wok antes de cocinar",
                "fr" to "Nettoyer gril, poêle ou wok avant cuisson",
                "it" to "Pulire piastra, padella o wok prima di cucinare",
                "de" to "Grill, Pfanne oder Wok vorher gründlich reinigen",
                "pt" to "Limpar chapa, frigideira ou wok antes de preparar",
                "zh" to "烹饪前请彻底清洗锅具或烤盘",
                "ko" to "조리 전 팬이나 웍을 깨끗이 씻어 주세요",
                "th" to "ล้างกระทะหรือตะแกรงย่างก่อนปรุงอาหาร",
                "vi" to "Rửa sạch chảo hoặc vỉ nướng trước khi nấu",
                "hi" to "पकाने से पहले पैन या तवा अच्छी तरह साफ करें",
                "id" to "Bersihkan wajan atau panggangan sebelum memasak",
                "tr" to "Pişirmeden önce ızgara veya tavayı temizleyin",
                "ar" to "نظف الشواية أو المقلاة جيداً قبل الطهي",
            ),
        ),
        CrossContamIconType.HIDDEN_BROTH_SAUCE to Pair(
            "Check broths, stocks, glazes, and marinades",
            mapOf(
                "ja" to "出汁・スープ・タレ・ソースの原材料をご確認ください",
                "es" to "Verificar caldos, fondos, salsas y adobos",
                "fr" to "Vérifier bouillons, fonds, sauces et marinades",
                "it" to "Controllare brodi, salse, fondi e marinature",
                "de" to "Brühen, Soßen und Marinaden prüfen",
                "pt" to "Verificar caldos, molhos e marinadas",
                "zh" to "请确认高汤、酱汁和腌料成分",
                "ko" to "육수, 소스, 양념장 성분을 확인해 주세요",
                "th" to "โปรดตรวจสอบน้ำซุป น้ำจิ้ม และซอสหมัก",
                "vi" to "Kiểm tra nước dùng, nước sốt và gia vị ướp",
                "hi" to "शोरबा, सॉस और मैरिनेड की सामग्री जांचें",
                "id" to "Periksa kaldu, saus, dan bumbu rendaman",
                "tr" to "Et suyu, sos ve marinasyon içeriklerini kontrol edin",
                "ar" to "تحقق من مكونات المرق والصلصات والتتبيلات",
            ),
        ),
        CrossContamIconType.CLEAN_UTENSILS to Pair(
            "Use clean cutting board, knife, and gloves",
            mapOf(
                "ja" to "清潔なまな板・包丁・手袋をご使用ください",
                "es" to "Usar tabla, cuchillo y guantes limpios",
                "fr" to "Utiliser planche, couteau et gants propres",
                "it" to "Usare tagliere, coltello e guanti puliti",
                "de" to "Sauberes Schneidebrett, Messer und Handschuhe nutzen",
                "pt" to "Usar tábua, faca e luvas limpas",
                "zh" to "请使用干净的砧板、刀具和手套",
                "ko" to "깨끗한 도마, 칼, 장갑을 사용해 주세요",
                "th" to "ใช้เขียง มีด และถุงมือที่สะอาดแยกต่างหาก",
                "vi" to "Dùng thớt, dao và găng tay sạch riêng",
                "hi" to "साफ कटिंग बोर्ड, चाकू और दस्ताने इस्तेमाल करें",
                "id" to "Gunakan talenan, pisau, dan sarung tangan bersih",
                "tr" to "Temiz kesme tahtası, bıçak ve eldiven kullanın",
                "ar" to "استخدم لوح تقطيع وسكين وقفازات نظيفة",
            ),
        ),
    )

    fun buildChefCard(
        travelerName: String,
        languageCode: String,
        activeAllergens: Set<AllergenType>,
        customTriggers: List<String>,
    ): ChefCardPayload {
        val language = supportedLanguages.firstOrNull { it.code == languageCode }
            ?: supportedLanguages.first()
        val (headline, warning) = headlines[language.code] ?: headlines.getValue("en")
        val translated = activeAllergens.map { allergen ->
            val label = allergenTranslations[allergen]?.get(language.code)
                ?: allergen.defaultEnglishName
            allergen to label
        }
        val rules = prepRules.map { (iconType, pair) ->
            val (english, map) = pair
            CrossContaminationRule(
                iconType = iconType,
                englishRule = english,
                localizedRule = map[language.code] ?: english,
            )
        }
        return ChefCardPayload(
            travelerName = travelerName.ifBlank { "Traveler" },
            language = language,
            emergencyHeadline = headline,
            severeWarningLine = warning,
            translatedAllergens = translated,
            crossContamRules = rules,
            customTriggers = customTriggers,
        )
    }

    fun formatShareableCardText(payload: ChefCardPayload): String {
        val sb = StringBuilder()
        sb.appendLine("MenuAtlas — ${payload.travelerName} (${payload.language.nativeName})")
        sb.appendLine(payload.emergencyHeadline)
        sb.appendLine(payload.severeWarningLine)
        sb.appendLine()
        payload.translatedAllergens.forEach { (allergen, localName) ->
            sb.appendLine("• [${allergen.code}] $localName (${allergen.defaultEnglishName})")
        }
        if (payload.customTriggers.isNotEmpty()) {
            sb.appendLine("• Custom triggers: ${payload.customTriggers.joinToString(", ")}")
        }
        sb.appendLine()
        payload.crossContamRules.forEach { rule ->
            sb.appendLine("- ${rule.localizedRule}")
        }
        return sb.toString().trim()
    }
}
