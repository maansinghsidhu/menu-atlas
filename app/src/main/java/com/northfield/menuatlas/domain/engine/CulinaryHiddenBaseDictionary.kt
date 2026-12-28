package com.northfield.menuatlas.domain.engine

import com.northfield.menuatlas.domain.model.AllergenType
import com.northfield.menuatlas.domain.model.CulinaryHiddenBase

object CulinaryHiddenBaseDictionary {

    val hiddenBases: List<CulinaryHiddenBase> = listOf(
        CulinaryHiddenBase(
            keyword = "dashi",
            allergens = setOf(AllergenType.FISH),
            explanation = "Japanese stock brewed from bonito flakes (skipjack tuna) and kelp",
        ),
        CulinaryHiddenBase(
            keyword = "bonito",
            allergens = setOf(AllergenType.FISH),
            explanation = "Dried fermented skipjack tuna flakes (katsuobushi)",
        ),
        CulinaryHiddenBase(
            keyword = "katsuobushi",
            allergens = setOf(AllergenType.FISH),
            explanation = "Shaved bonito fish flakes used in broths and toppings",
        ),
        CulinaryHiddenBase(
            keyword = "fish sauce",
            allergens = setOf(AllergenType.FISH),
            explanation = "Fermented anchovy/fish extract common in Southeast Asian dressings",
        ),
        CulinaryHiddenBase(
            keyword = "nam pla",
            allergens = setOf(AllergenType.FISH),
            explanation = "Thai fermented fish sauce seasoning",
        ),
        CulinaryHiddenBase(
            keyword = "nuoc mam",
            allergens = setOf(AllergenType.FISH),
            explanation = "Vietnamese fermented fish sauce dipping base",
        ),
        CulinaryHiddenBase(
            keyword = "worcestershire",
            allergens = setOf(AllergenType.FISH),
            explanation = "Classic Worcestershire sauce contains fermented anchovies",
        ),
        CulinaryHiddenBase(
            keyword = "caesar",
            allergens = setOf(AllergenType.FISH, AllergenType.EGGS, AllergenType.MILK),
            explanation = "Traditional Caesar dressing uses anchovies, egg yolk, and parmesan",
        ),
        CulinaryHiddenBase(
            keyword = "roux",
            allergens = setOf(AllergenType.WHEAT_GLUTEN, AllergenType.MILK),
            explanation = "French thickener cooked from wheat flour and butter",
        ),
        CulinaryHiddenBase(
            keyword = "bechamel",
            allergens = setOf(AllergenType.WHEAT_GLUTEN, AllergenType.MILK),
            explanation = "White sauce thickened with wheat roux and milk",
        ),
        CulinaryHiddenBase(
            keyword = "tempura",
            allergens = setOf(AllergenType.WHEAT_GLUTEN, AllergenType.EGGS),
            explanation = "Crisp batter typically made with wheat flour and egg",
        ),
        CulinaryHiddenBase(
            keyword = "panko",
            allergens = setOf(AllergenType.WHEAT_GLUTEN),
            explanation = "Japanese wheat breadcrumb coating",
        ),
        CulinaryHiddenBase(
            keyword = "seitan",
            allergens = setOf(AllergenType.WHEAT_GLUTEN),
            explanation = "Vital wheat gluten plant-protein meat substitute",
        ),
        CulinaryHiddenBase(
            keyword = "udon",
            allergens = setOf(AllergenType.WHEAT_GLUTEN),
            explanation = "Thick Japanese wheat flour noodles",
        ),
        CulinaryHiddenBase(
            keyword = "ramen",
            allergens = setOf(AllergenType.WHEAT_GLUTEN, AllergenType.SOY),
            explanation = "Alkaline wheat noodles often served in soy or dashi tare",
        ),
        CulinaryHiddenBase(
            keyword = "soba",
            allergens = setOf(AllergenType.WHEAT_GLUTEN),
            explanation = "Buckwheat noodles commonly blended with wheat flour",
        ),
        CulinaryHiddenBase(
            keyword = "satay",
            allergens = setOf(AllergenType.PEANUTS),
            explanation = "Grilled skewers served with crushed peanut dipping sauce",
        ),
        CulinaryHiddenBase(
            keyword = "gado-gado",
            allergens = setOf(AllergenType.PEANUTS),
            explanation = "Indonesian salad dressed in roasted peanut sauce",
        ),
        CulinaryHiddenBase(
            keyword = "pad thai",
            allergens = setOf(AllergenType.PEANUTS, AllergenType.FISH, AllergenType.EGGS),
            explanation = "Usually finished with crushed peanuts, fish sauce, and egg",
        ),
        CulinaryHiddenBase(
            keyword = "mole",
            allergens = setOf(AllergenType.PEANUTS, AllergenType.TREE_NUTS, AllergenType.SESAME),
            explanation = "Mexican mole sauces frequently blend toasted nuts, peanuts, and sesame",
        ),
        CulinaryHiddenBase(
            keyword = "ghee",
            allergens = setOf(AllergenType.MILK),
            explanation = "Clarified butter derived from dairy milk",
        ),
        CulinaryHiddenBase(
            keyword = "paneer",
            allergens = setOf(AllergenType.MILK),
            explanation = "Fresh Indian curd cheese",
        ),
        CulinaryHiddenBase(
            keyword = "beurre",
            allergens = setOf(AllergenType.MILK),
            explanation = "French butter emulsion or glaze",
        ),
        CulinaryHiddenBase(
            keyword = "crema",
            allergens = setOf(AllergenType.MILK),
            explanation = "Dairy cream sauce or finishing drizzle",
        ),
        CulinaryHiddenBase(
            keyword = "oyster sauce",
            allergens = setOf(AllergenType.MOLLUSCS, AllergenType.SOY, AllergenType.WHEAT_GLUTEN),
            explanation = "Savory glaze brewed from oyster extract, soy, and wheat thickener",
        ),
        CulinaryHiddenBase(
            keyword = "hoisin",
            allergens = setOf(AllergenType.SOY, AllergenType.WHEAT_GLUTEN, AllergenType.SESAME),
            explanation = "Fermented soybean paste often containing wheat and sesame",
        ),
        CulinaryHiddenBase(
            keyword = "ponzu",
            allergens = setOf(AllergenType.SOY, AllergenType.WHEAT_GLUTEN, AllergenType.FISH),
            explanation = "Citrus soy sauce frequently steeped with bonito dashi",
        ),
        CulinaryHiddenBase(
            keyword = "teriyaki",
            allergens = setOf(AllergenType.SOY, AllergenType.WHEAT_GLUTEN),
            explanation = "Glaze brewed from traditional wheat-containing soy sauce",
        ),
        CulinaryHiddenBase(
            keyword = "miso",
            allergens = setOf(AllergenType.SOY),
            explanation = "Fermented soybean paste",
        ),
        CulinaryHiddenBase(
            keyword = "shoyu",
            allergens = setOf(AllergenType.SOY, AllergenType.WHEAT_GLUTEN),
            explanation = "Japanese brewed soy sauce containing fermented wheat",
        ),
        CulinaryHiddenBase(
            keyword = "tamari",
            allergens = setOf(AllergenType.SOY),
            explanation = "Soy sauce fermented from soybeans",
        ),
        CulinaryHiddenBase(
            keyword = "tahini",
            allergens = setOf(AllergenType.SESAME),
            explanation = "Ground roasted sesame seed paste used in hummus and dressings",
        ),
        CulinaryHiddenBase(
            keyword = "gomaae",
            allergens = setOf(AllergenType.SESAME, AllergenType.SOY),
            explanation = "Japanese sesame-dressed vegetable dish",
        ),
        CulinaryHiddenBase(
            keyword = "halva",
            allergens = setOf(AllergenType.SESAME, AllergenType.TREE_NUTS),
            explanation = "Confection made from tahini sesame paste and often pistachios",
        ),
        CulinaryHiddenBase(
            keyword = "aioli",
            allergens = setOf(AllergenType.EGGS),
            explanation = "Garlic emulsion commonly stabilized with egg yolk",
        ),
        CulinaryHiddenBase(
            keyword = "carbonara",
            allergens = setOf(AllergenType.EGGS, AllergenType.MILK, AllergenType.WHEAT_GLUTEN),
            explanation = "Pasta emulsion of egg yolk, pecorino cheese, and wheat pasta",
        ),
        CulinaryHiddenBase(
            keyword = "hollandaise",
            allergens = setOf(AllergenType.EGGS, AllergenType.MILK),
            explanation = "Emulsified egg yolk and warm clarified butter sauce",
        ),
        CulinaryHiddenBase(
            keyword = "pesto",
            allergens = setOf(AllergenType.TREE_NUTS, AllergenType.MILK),
            explanation = "Traditional basil sauce made with pine nuts and parmesan cheese",
        ),
        CulinaryHiddenBase(
            keyword = "marzipan",
            allergens = setOf(AllergenType.TREE_NUTS),
            explanation = "Sweet almond paste filling or coating",
        ),
        CulinaryHiddenBase(
            keyword = "frangipane",
            allergens = setOf(AllergenType.TREE_NUTS, AllergenType.EGGS, AllergenType.MILK),
            explanation = "Baked almond cream tart filling",
        ),
        CulinaryHiddenBase(
            keyword = "shrimp paste",
            allergens = setOf(AllergenType.CRUSTACEANS),
            explanation = "Fermented crustacean paste (kapi / belacan / terasi)",
        ),
        CulinaryHiddenBase(
            keyword = "belacan",
            allergens = setOf(AllergenType.CRUSTACEANS),
            explanation = "Malaysian toasted fermented shrimp paste",
        ),
        CulinaryHiddenBase(
            keyword = "bouillabaisse",
            allergens = setOf(AllergenType.FISH, AllergenType.CRUSTACEANS, AllergenType.MOLLUSCS),
            explanation = "Provençal seafood stew simmered with mixed fish and shellfish",
        ),
        CulinaryHiddenBase(
            keyword = "remoulade",
            allergens = setOf(AllergenType.MUSTARD, AllergenType.EGGS),
            explanation = "Tangy condiment made with mustard and mayonnaise",
        ),
        CulinaryHiddenBase(
            keyword = "mirepoix",
            allergens = setOf(AllergenType.CELERY),
            explanation = "Aromatic stock base sautéed from celery, onion, and carrot",
        ),
        CulinaryHiddenBase(
            keyword = "celeriac",
            allergens = setOf(AllergenType.CELERY),
            explanation = "Root vegetable of the celery family",
        ),
        CulinaryHiddenBase(
            keyword = "lupini",
            allergens = setOf(AllergenType.LUPIN),
            explanation = "Brined lupin beans or Mediterranean lupin flour",
        ),
        CulinaryHiddenBase(
            keyword = "balsamic",
            allergens = setOf(AllergenType.SULPHITES),
            explanation = "Aged grape vinegar naturally containing sulphites",
        ),
        CulinaryHiddenBase(
            keyword = "wine reduction",
            allergens = setOf(AllergenType.SULPHITES),
            explanation = "Pan reduction prepared with wine containing sulphites",
        ),
    )

    val directAllergenSynonyms: Map<AllergenType, List<String>> = mapOf(
        AllergenType.PEANUTS to listOf(
            "peanut", "peanuts", "groundnut", "arachide", "cacahuete", "cacahuate",
            "erdnuss", "arachidi", "amendoim", "pinda", "kacang tanah",
            "ピーナッツ", "落花生", "땅콩", "花生", "فول سوداني", "मूंगफली", "fıstık",
        ),
        AllergenType.TREE_NUTS to listOf(
            "almond", "walnut", "cashew", "pistachio", "hazelnut", "pecan", "macadamia",
            "pine nut", "brazil nut", "praline", "nougat", "gianduja",
            "almendra", "nuez", "noix", "noisette", "mandorla", "mandel", "haselnuss",
            "アーモンド", "くるみ", "カシューナッツ", "호두", "아몬드", "杏仁", "核桃", "लौज़", "بندق",
        ),
        AllergenType.MILK to listOf(
            "milk", "dairy", "cheese", "butter", "cream", "yogurt", "whey", "casein",
            "mozzarella", "parmesan", "parmigiano", "ricotta", "mascarpone", "brie", "cheddar",
            "leche", "queso", "mantequilla", "lait", "fromage", "latte", "formaggio", "burro",
            "milch", "käse", "牛乳", "チーズ", "バター", "クリーム", "우유", "치즈", "牛奶", "奶酪", "حليب", "جبن",
        ),
        AllergenType.EGGS to listOf(
            "egg", "eggs", "mayonnaise", "mayo", "meringue", "custard", "brioche",
            "huevo", "oeuf", "oeufs", "uovo", "uova", "ei", "eier", "ovo",
            "卵", "玉子", "たまご", "계란", "달걀", "鸡蛋", "بيض", "अंडा", "yumurta",
        ),
        AllergenType.WHEAT_GLUTEN to listOf(
            "wheat", "gluten", "flour", "bread", "pasta", "noodle", "couscous", "farro",
            "spelt", "semolina", "crouton", "focaccia", "ciabatta", "barley", "rye", "malt",
            "trigo", "harina", "blé", "farine", "grano", "weizen", "mehl",
            "小麦", "パン", "麺", "밀", "밀가루", "빵", "小麦粉", "面条", "قمح", "جلوتين",
        ),
        AllergenType.SOY to listOf(
            "soy", "soya", "soybean", "tofu", "edamame", "tempeh", "soy sauce",
            "soja", "大豆", "豆腐", "醤油", "대두", "두부", "간장", "黄豆", "酱油", "صويا",
        ),
        AllergenType.FISH to listOf(
            "fish", "salmon", "tuna", "cod", "anchovy", "anchovies", "sardine", "mackerel",
            "trout", "halibut", "sea bass", "snapper", "pescado", "poisson", "pesce", "fisch",
            "魚", "サーモン", "マグロ", "생선", "연어", "참치", "鱼", "سمك", "मछली", "balık",
        ),
        AllergenType.CRUSTACEANS to listOf(
            "shrimp", "prawn", "crab", "lobster", "crayfish", "langoustine", "krill",
            "gamba", "gambas", "camarón", "crevette", "homard", "gambero", "gamberi", "garnele",
            "エビ", "えび", "カニ", "かに", "새우", "게", "虾", "螃蟹", "روبيان", "جمبري", "झींगा",
        ),
        AllergenType.MOLLUSCS to listOf(
            "mussel", "clam", "oyster", "scallop", "squid", "calamari", "octopus", "snail",
            "almeja", "mejillón", "pulpo", "moule", "huître", "cozza", "vongole", "polpo",
            "貝", "イカ", "タコ", "カキ", "조개", "오징어", "문어", "贝类", "محار", "حبار",
        ),
        AllergenType.SESAME to listOf(
            "sesame", "benne", "gingelly", "sésamo", "ajonjolí", "sésame", "sesamo", "sesam",
            "ごま", "ゴマ", "胡麻", "참깨", "깨", "芝麻", "سمسم", "तिल", "susam",
        ),
        AllergenType.MUSTARD to listOf(
            "mustard", "dijon", "mostaza", "moutarde", "senape", "senf",
            "からし", "マスタード", "겨자", "芥末", "خردل", "सरसों", "hardal",
        ),
        AllergenType.CELERY to listOf(
            "celery", "apio", "céleri", "sedano", "sellerie",
            "セロリ", "셀러리", "芹菜", "كرفس", "अजवाइन", "kereviz",
        ),
        AllergenType.LUPIN to listOf(
            "lupin", "lupine", "altramuz", "lupino", "süßlupine", "ترمس",
        ),
        AllergenType.SULPHITES to listOf(
            "sulphite", "sulfite", "sulphites", "sulfites", "dried apricot",
            "sulfito", "sulfitos", "sulfite", "solfiti", "sulfite", "亜硫酸塩", "كبريتيت",
        ),
    )
}
