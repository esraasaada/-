package com.example.domain.game

enum class GameDifficulty(val labelEn: String, val labelAr: String, val multiplier: Int, val timerSec: Int) {
    EASY("Easy", "سهل", 1, 90),
    MEDIUM("Medium", "متوسط", 2, 60),
    HARD("Hard", "صعب", 3, 40)
}

data class ChemGameSpec(
    val id: String,
    val number: Int,
    val titleEn: String,
    val titleAr: String,
    val subtitleEn: String,
    val subtitleAr: String,
    val instructionsEn: String,
    val instructionsAr: String,
    val badgeTag: String,
    val lessonId: String = "u1_l1"
)

data class AtomTargetSpec(
    val symbol: String,
    val nameEn: String,
    val nameAr: String,
    val protons: Int,
    val neutrons: Int,
    val electrons: Int,
    val hintEn: String,
    val hintAr: String
)

data class ElectronTargetSpec(
    val symbol: String,
    val nameEn: String,
    val nameAr: String,
    val target1s: Int,
    val target2s: Int,
    val target2p: Int,
    val target3s: Int,
    val target3p: Int
)

data class BalancingPuzzleSpec(
    val reactants: List<String>,
    val products: List<String>,
    val answerReactants: List<Int>,
    val answerProducts: List<Int>,
    val hintEn: String,
    val hintAr: String
)

object GameCityCatalog {
    val games: List<ChemGameSpec> = listOf(
        ChemGameSpec("atom_builder", 1, "Atom Builder", "بناء الذرة", "Assemble protons, neutrons & electrons", "ركّب البروتونات والنيوترونات والإلكترونات", "Add protons (+1), neutrons (0), and electrons (-1) to build the requested neutral atom or ion.", "أضف البروتونات والنيوترونات والإلكترونات لبناء الذرة أو الأيون المطلوب.", "p⁺ n⁰ e⁻", "u1_l1"),
        ChemGameSpec("molecule_builder", 2, "Molecule Builder", "بناء الجزيء", "Construct formulas & 3D VSEPR angles", "ركّب الصيغ والأشكال الفراغية", "Select the exact atoms and 3D geometry angle for each target molecule.", "اختر الذرات الصحيحة والزاوية الفراغية للجزيء المطلوب.", "H₂O 104.5°", "u2_l4"),
        ChemGameSpec("periodic_challenge", 3, "Periodic Table Challenge", "تحدي الجدول الدوري", "Groups, trends & mystery elements", "المجموعات والتدرج والعناصر المجهولة", "Identify the element or periodic trend from atomic clues.", "حدّد العنصر أو الاتجاه الدوري الصحيح من الأدلة.", "H → Og", "u1_l4"),
        ChemGameSpec("equation_race", 4, "Equation Balancing Race", "سباق وزن المعادلات", "Live coefficient balancing challenge", "موازنة المعاملات مباشرة", "Adjust whole-number coefficients until every element matches on both sides.", "اضبط المعاملات حتى تتساوى أعداد كل ذرة في طرفي المعادلة.", "2H₂+O₂", "u3_l1"),
        ChemGameSpec("reaction_detective", 5, "Reaction Detective", "محقق التفاعلات", "Spot chemical changes & 5 reaction types", "اكتشف التغير ونوع التفاعل", "Analyze reaction clues and equations to classify each transformation.", "حلّل المعادلة والدلائل لتحديد نوع التفاعل الصحيح.", "5 Types", "u3_l2"),
        ChemGameSpec("acid_base_challenge", 6, "Acid & Base Challenge", "تحدي الأحماض والقواعد", "pH scale & indicator color master", "مقياس pH وألوان الكواشف", "Classify acids, neutral water, bases, and match indicator colors.", "صنّف الأحماض والقواعد واختر لون الكاشف المناسب.", "pH 0–14", "u4_l2"),
        ChemGameSpec("memory_cards", 7, "Chemistry Memory Cards", "بطاقات الذاكرة الكيميائية", "Match element symbols & formulas", "طابق الرموز والمركبات", "Flip pairs of tiles to match chemical formulas with their names or meanings.", "اقلب البطاقات لمطابقة كل صيغة أو رمز مع اسمه الصحيح.", "Match Pairs", "u2_l3"),
        ChemGameSpec("lab_safety_game", 8, "Lab Safety Challenge", "تحدي السلامة المخبرية", "Zero-accident lab decision trainer", "التعامل الآمن داخل المختبر", "Choose the safest scientific action and PPE in laboratory scenarios.", "اختر الإجراء الأكثر أماناً وأدوات الحماية المناسبة.", "PPE First", "u4_l1"),
        ChemGameSpec("escape_room", 9, "Chemistry Escape Room", "غرفة الهروب الكيميائية", "Unlock 4 chemistry vault doors", "فك 4 أقفال علمية متسلسلة", "Solve four chained clues (Periodic, Valence, Mole, pH) to unlock the vault!", "حل 4 ألغاز كيميائية متتالية لفتح أبواب المختبر المغلق!", "4 Locks", "u1_l5"),
        ChemGameSpec("chem_puzzle", 10, "Chemistry Word Puzzle", "لغز المفردات الكيميائية", "Decode chemistry terms from letters", "كوّن المصطلحات الكيميائية", "Tap scrambled letter tiles in order to spell each chemistry concept.", "اضغط الحروف بالترتيب لتكوين المصطلح الكيميائي الصحيح.", "Word Lab", "u5_l4"),
        ChemGameSpec("electron_config", 11, "Electron Configuration", "التوزيع الإلكتروني", "Fill 1s, 2s, 2p, 3s, 3p shells cleanly", "املأ المستويات 1s حتى 3p بدقة", "Fill sublevels according to Aufbau order without exceeding orbital limits.", "وزّع الإلكترونات تصاعدياً وفق مبدأ أوفباو دون تجاوز السعة.", "1s² 2s²", "u1_l3"),
        ChemGameSpec("states_matter", 12, "States of Matter", "حالات المادة والطاقة", "Phase transitions & KMT behavior", "التحولات الفيزيائية والحركة الجزيئية", "Identify particle arrangements, phase transitions, and gas behaviors.", "ميّز ترتيب الجسيمات والتحولات بين الصلب والسائل والغاز.", "S ⇌ L ⇌ G", "u5_l1"),
        ChemGameSpec("chem_millionaire", 13, "Chemistry Millionaire", "من سيربح المليون الكيميائي", "8-tier grand prize ladder + lifelines", "مسابقة من 8 مستويات مع وسائل مساعدة", "Climb 8 chemistry tiers using 50:50 and Ask Mrs. Israa AI Teacher lifelines!", "اصعد سلم الـ 8 أسئلة مستعيناً بحذف إجابتين وسؤال المعلم!", "8 Tiers", "u3_l3"),
        ChemGameSpec("stoich_challenge", 14, "Stoichiometry Challenge", "تحدي الحسابات الكيميائية", "Molar mass & n = m/M speed rounds", "حساب الكتلة المولية وعدد المولات", "Compute molar masses and convert grams to moles accurately.", "احسب الكتلة المولية وحوّل الجرامات إلى مولات بدقة.", "n = m/M", "u3_l4"),
        ChemGameSpec("periodic_sorting", 15, "Periodic Ordering Race", "سباق ترتيب الجدول الدوري", "Sort elements by radius, EN & atomic number", "رتّب العناصر تصاعدياً حسب الخصائص الدورية", "Tap elements in ascending order of Atomic Number, Electronegativity, or Radius!", "اضغط العناصر بالترتيب التصاعدي للعدد الذري أو السالبية أو نصف القطر!", "Order Z/EN", "u1_l5"),
        ChemGameSpec("reaction_classifier", 16, "Reaction Classifier Workbench", "مختبر تصنيف التفاعلات", "Identify Synthesis, Decomposition, Single & Double", "صنّف الاتحاد والتفكك والإحلال والاحتراق", "Inspect balanced equations and classify the exact reaction mechanism quickly!", "افحص المعادلات الموزونة وصنّف نوع التفاعل مع تلميحات تعليمية!", "Classify", "u3_l2"),
        ChemGameSpec("titration_endpoint_game", 17, "Titration Endpoint Precision", "لعبة دقة نقطة التكافؤ", "Stop burette cleanly at pale-pink equivalence!", "أوقف السحاحة بدقة عند اللون الوردي الفاتح!", "Add NaOH in +2.5, +0.5, and +0.1 mL drops to hit equivalence without overshooting!", "أضف القاعدة بقطرات +2.5 و+0.5 و+0.1 مل لإصابة نقطة التكافؤ بدقة!", "Endpoint", "u4_l5"),
        ChemGameSpec("limiting_reactant_factory", 18, "Limiting Reactant Factory", "مصنع المتفاعل المحدد", "Find limiting reagent & predict product yield", "اكتشف المتفاعل المحدد واحسب الناتج المتوقع", "Compare reactant mole ratios to identify the limiting reactant before synthesis!", "قارن نسب المولات لتحديد المتفاعل المحدد وحساب الناتج الفعلي!", "Limit Mol", "u3_l5")
    )

    val byId: Map<String, ChemGameSpec> = games.associateBy { it.id }

    val atomTargets = listOf(
        AtomTargetSpec("⁶Li", "Lithium-6 (Neutral)", "ليثيوم-6 متعادل", 3, 3, 3, "Z=3 protons, A=6 → 3 neutrons, neutral → 3 electrons", "العدد الذري 3، الكتلي 6 ← 3 نيوترونات، متعادلة ← 3 إلكترونات"),
        AtomTargetSpec("¹²C", "Carbon-12 (Neutral)", "كربون-12 متعادل", 6, 6, 6, "Z=6 protons, A=12 → 6 neutrons, neutral → 6 electrons", "6 بروتونات و6 نيوترونات و6 إلكترونات"),
        AtomTargetSpec("¹⁴C", "Carbon-14 Isotope", "نظير كربون-14", 6, 8, 6, "Isotope keeps 6 protons & 6 electrons, adds neutrons to reach 14", "النظير يحافظ على 6 بروتونات وإلكترونات ويملك 8 نيوترونات"),
        AtomTargetSpec("¹⁶O", "Oxygen-16 (Neutral)", "أكسجين-16 متعادل", 8, 8, 8, "Z=8 protons, A=16 → 8 neutrons & 8 electrons", "8 بروتونات و8 نيوترونات و8 إلكترونات"),
        AtomTargetSpec("¹¹Na⁺", "Sodium Ion (Na⁺)", "أيون الصوديوم Na⁺", 11, 12, 10, "Z=11 protons, 12 neutrons, +1 charge means 1 fewer electron (10)", "11 بروتوناً و12 نيوتروناً، وشحنة +1 تعني 10 إلكترونات"),
        AtomTargetSpec("¹⁹F⁻", "Fluoride Ion (F⁻)", "أيون الفلوريد F⁻", 9, 10, 10, "Z=9 protons, 10 neutrons, -1 charge means 1 extra electron (10)", "9 بروتونات و10 نيوترونات، وشحنة -1 تعني 10 إلكترونات"),
        AtomTargetSpec("²⁴Mg²⁺", "Magnesium Ion (Mg²⁺)", "أيون المغنيسيوم Mg²⁺", 12, 12, 10, "Z=12 protons, 12 neutrons, +2 charge leaves 10 electrons", "12 بروتوناً و12 نيوتروناً، وفقد إلكترونين يترك 10 إلكترونات")
    )

    val electronTargets = listOf(
        ElectronTargetSpec("C", "Carbon (Z=6)", "الكربون (Z=6)", 2, 2, 2, 0, 0),
        ElectronTargetSpec("O", "Oxygen (Z=8)", "الأكسجين (Z=8)", 2, 2, 4, 0, 0),
        ElectronTargetSpec("Na", "Sodium (Z=11)", "الصوديوم (Z=11)", 2, 2, 6, 1, 0),
        ElectronTargetSpec("Mg", "Magnesium (Z=12)", "المغنيسيوم (Z=12)", 2, 2, 6, 2, 0),
        ElectronTargetSpec("Si", "Silicon (Z=14)", "السيليكون (Z=14)", 2, 2, 6, 2, 2),
        ElectronTargetSpec("Cl", "Chlorine (Z=17)", "الكلور (Z=17)", 2, 2, 6, 2, 5),
        ElectronTargetSpec("Ar", "Argon (Z=18)", "الأرغون (Z=18)", 2, 2, 6, 2, 6)
    )

    val balancingPuzzles = listOf(
        BalancingPuzzleSpec(listOf("H₂", "O₂"), listOf("H₂O"), listOf(2, 1), listOf(2), "Match Oxygen first: 2 O on left needs 2 H₂O on right!", "ابدأ بموازنة الأكسجين: O₂ على اليسار يتطلب 2 H₂O على اليمين."),
        BalancingPuzzleSpec(listOf("N₂", "H₂"), listOf("NH₃"), listOf(1, 3), listOf(2), "2 N on left → 2 NH₃ → requires 3 H₂!", "2 N على اليسار تتطلب 2 NH₃ أي 3 H₂."),
        BalancingPuzzleSpec(listOf("Fe", "O₂"), listOf("Fe₂O₃"), listOf(4, 3), listOf(2), "Even out 3 O and 2 O via LCM = 6 Oxygen atoms.", "اجعل الأكسجين 6 في الطرفين (3 O₂ و 2 Fe₂O₃)."),
        BalancingPuzzleSpec(listOf("CH₄", "O₂"), listOf("CO₂", "H₂O"), listOf(1, 2), listOf(1, 2), "4 H in methane needs 2 H₂O → count total O = 4 → 2 O₂.", "4 ذرات H تحتاج 2 H₂O فيصبح الأكسجين الكلي 4 ← 2 O₂."),
        BalancingPuzzleSpec(listOf("Mg", "HCl"), listOf("MgCl₂", "H₂"), listOf(1, 2), listOf(1, 1), "Two Cl and two H on right need coefficient 2 in front of HCl.", "ذرتا Cl وH على اليمين تحتاجان معامل 2 أمام HCl."),
        BalancingPuzzleSpec(listOf("CaCO₃", "HCl"), listOf("CaCl₂", "H₂O", "CO₂"), listOf(1, 2), listOf(1, 1, 1), "Check CaCl₂ + H₂O: 2 Cl and 2 H require 2 HCl!", "ذرتا كلور وهيدروجين في النواتج تحتاجان 2 HCl."),
        BalancingPuzzleSpec(listOf("Al", "O₂"), listOf("Al₂O₃"), listOf(4, 3), listOf(2), "Balance Oxygen first using 3 O₂ and 2 Al₂O₃ → 4 Al.", "وازن الأكسجين باستخدام 3 O₂ و2 Al₂O₃ ثم ضع 4 Al.")
    )
}
