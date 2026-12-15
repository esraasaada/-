package com.example.domain.lab

import kotlin.math.abs
import kotlin.math.log10

enum class LabCategory(val titleEn: String, val titleAr: String) {
    ACIDS_SOLUTIONS("Acids, Bases & Solutions", "الأحماض والقواعد والمحاليل"),
    REACTIONS_STOICH("Reactions & Stoichiometry", "التفاعلات والحسابات"),
    ATOMS_BONDING("Atoms, Bonding & Tests", "الذرات والروابط والاختبارات"),
    THERMO_KINETICS("Energy & Reaction Rates", "الطاقة وسرعة التفاعل"),
    GASES_EQUILIBRIUM("Gases & Equilibrium", "الغازات والاتزان")
}

enum class LabPlayMode(val labelEn: String, val labelAr: String) {
    GUIDED("Guided Mode", "الوضع الموجّه"),
    INQUIRY("Inquiry Mode", "الوضع الاستقصائي"),
    CHALLENGE("Challenge Mode", "وضع التحدي")
}

data class VirtualExperimentSpec(
    val id: String,
    val number: Int,
    val category: LabCategory,
    val titleEn: String,
    val titleAr: String,
    val equation: String,
    val safetyEn: String,
    val safetyAr: String,
    val toolsRequiredEn: List<String>,
    val toolsRequiredAr: List<String>,
    val param1LabelEn: String,
    val param1LabelAr: String,
    val param1Range: ClosedFloatingPointRange<Float>,
    val param1Default: Float,
    val param1Unit: String,
    val param2LabelEn: String,
    val param2LabelAr: String,
    val param2OptionsEn: List<String>,
    val param2OptionsAr: List<String>,
    val challengeGoalEn: String,
    val challengeGoalAr: String,
    val inquiryHintEn: String,
    val inquiryHintAr: String
)

data class LabSimulationReadout(
    val primaryMetricLabelEn: String,
    val primaryMetricLabelAr: String,
    val primaryMetricValue: String,
    val secondaryMetricLabelEn: String,
    val secondaryMetricLabelAr: String,
    val secondaryMetricValue: String,
    val phValue: Double,
    val tempCelsius: Double,
    val observationEn: String,
    val observationAr: String,
    val liquidColorHex: Long,
    val extraColorHex: Long = 0xFF00C4B8,
    val bubbleIntensity: Float = 0f,
    val challengePassed: Boolean = false
)

object VirtualLabCatalog20 {
    val experiments: List<VirtualExperimentSpec> = listOf(
        // Category 1: Acids, Bases & Solutions
        VirtualExperimentSpec(
            id = "vinegar_baking_soda", number = 1, category = LabCategory.ACIDS_SOLUTIONS,
            titleEn = "Vinegar & Baking Soda Endothermic Reaction",
            titleAr = "تفاعل الخل وبيكربونات الصوديوم الماص للحرارة",
            equation = "CH₃COOH + NaHCO₃ → CH₃COONa + H₂O + CO₂↑",
            safetyEn = "Wear safety goggles; do not cap glass flasks rigidly during gas evolution.",
            safetyAr = "ارتدِ نظارات السلامة ولا تغلق الدورق بإحكام صلب أثناء تصاعد الغاز.",
            toolsRequiredEn = listOf("Safety Goggles", "250 mL Flask", "Gas Balloon", "Digital Balance", "Thermometer"),
            toolsRequiredAr = listOf("نظارات السلامة", "دورق مخروطي", "بالون الغاز", "ميزان رقمي", "مقياس حرارة"),
            param1LabelEn = "Vinegar Volume", param1LabelAr = "حجم الخل",
            param1Range = 50f..150f, param1Default = 100f, param1Unit = "mL",
            param2LabelEn = "Baking Soda Mass", param2LabelAr = "كتلة البيكربونات",
            param2OptionsEn = listOf("5 g", "10 g", "15 g", "20 g"),
            param2OptionsAr = listOf("5 جم", "10 جم", "15 جم", "20 جم"),
            challengeGoalEn = "Adjust reagents to achieve ≥ 2.5 °C cooling drop and pH ≥ 6.0.",
            challengeGoalAr = "اضبط الكميات لتحقيق انخفاض حراري ≥ 2.5°م والوصول إلى pH ≥ 6.0.",
            inquiryHintEn = "Compare CO₂ produced when NaHCO₃ increases from 5 g to 15 g with fixed vinegar.",
            inquiryHintAr = "قارن حجم CO₂ الناتج عند زيادة البيكربونات من 5 إلى 15 جم مع ثبات الخل."
        ),
        VirtualExperimentSpec(
            id = "indicators_dissolving", number = 2, category = LabCategory.ACIDS_SOLUTIONS,
            titleEn = "Natural pH Indicators & Salt Dissolving",
            titleAr = "كواشف الرقم الهيدروجيني الطبيعية وذوبان الملح",
            equation = "HIn(aq) + H₂O ⇌ In⁻(aq) + H₃O⁺ | NaCl(s) → Na⁺(aq) + Cl⁻(aq)",
            safetyEn = "Use dropper carefully and avoid splashing indicator dyes.",
            safetyAr = "استخدم القطارة بحذر وتجنب تناثر الكاشف.",
            toolsRequiredEn = listOf("Safety Goggles", "Clear Beakers", "Dropper Pipette", "pH Probe", "Stirring Rod"),
            toolsRequiredAr = listOf("نظارات السلامة", "كؤوس زجاجية", "قطارة", "مقياس pH", "ساق تحريك"),
            param1LabelEn = "Water Volume", param1LabelAr = "حجم الماء",
            param1Range = 50f..150f, param1Default = 100f, param1Unit = "mL",
            param2LabelEn = "Test Sample", param2LabelAr = "العينة المختبرة",
            param2OptionsEn = listOf("Vinegar (Acid)", "Pure Water", "Baking Soda (Base)", "NaCl Crystal Dissolve"),
            param2OptionsAr = listOf("خل (حمض)", "ماء نقي", "بيكربونات (قاعدة)", "ذوبان ملح NaCl"),
            challengeGoalEn = "Observe basic turquoise shift (pH > 8.5) with Red Cabbage Indicator.",
            challengeGoalAr = "شاهد تحول الكاشف للون الفيروزي القاعدي (pH > 8.5).",
            inquiryHintEn = "Observe why pure NaCl dissolves into hydrated ions without changing pH 7.0.",
            inquiryHintAr = "لاحظ تفكك NaCl إلى أيونات متميئة دون تغيير الرقم الهيدروجيني عن 7.0."
        ),
        VirtualExperimentSpec(
            id = "titration_burette", number = 3, category = LabCategory.ACIDS_SOLUTIONS,
            titleEn = "Interactive Burette Acid-Base Titration",
            titleAr = "المعايرة التفاعلية بالسحاحة (حمض + قاعدة)",
            equation = "HCl(aq) + NaOH(aq) → NaCl(aq) + H₂O(l)  |  MₐVₐ = M_bV_b",
            safetyEn = "Wear goggles & gloves; drip NaOH slowly near endpoint so you don't overshoot.",
            safetyAr = "ارتدِ النظارات والقفازات؛ قطّر القاعدة ببطء قرب نقطة التكافؤ.",
            toolsRequiredEn = listOf("50 mL Burette", "Clamp Stand", "Erlenmeyer Flask", "Phenolphthalein", "Safety Goggles"),
            toolsRequiredAr = listOf("سحاحة 50 مل", "حامل معدني", "دورق مخروطي", "فبنولفثالين", "نظارات السلامة"),
            param1LabelEn = "NaOH Added from Burette", param1LabelAr = "حجم NaOH المضاف",
            param1Range = 0f..40f, param1Default = 0f, param1Unit = "mL",
            param2LabelEn = "Flask Indicator", param2LabelAr = "نوع الكاشف",
            param2OptionsEn = listOf(
                "Phenolphthalein (8.2–10.0)",
                "Bromothymol Blue (6.0–7.6)",
                "Methyl Orange (3.1–4.4)",
                "Universal Indicator (1–14)"
            ),
            param2OptionsAr = listOf(
                "الفينولفثالين (8.2–10.0)",
                "أزرق البروموثيمول (6.0–7.6)",
                "الميثيل البرتقالي (3.1–4.4)",
                "الكاشف العام (1–14)"
            ),
            challengeGoalEn = "Hit equivalence point & indicator endpoint cleanly (±0.5 mL of V_eq, pale pink / neutral green)!",
            challengeGoalAr = "توقف عند نقطة التكافؤ بدقة (±0.5 مل من الحجم المكافئ)!",
            inquiryHintEn = "25.0 mL of HCl requires V_eq = (Mₐ×25.0)/0.50 mL of 0.50 M NaOH. Switch drop size to +0.1 mL near equivalence!",
            inquiryHintAr = "يتطلب 25.0 مل من HCl حجماً مكافئاً V_eq = (Mₐ×25.0)/0.50 مل من NaOH. بدّل إلى +0.1 مل قرب التعادل!"
        ),
        VirtualExperimentSpec(
            id = "ph_dilution_series", number = 4, category = LabCategory.ACIDS_SOLUTIONS,
            titleEn = "Acid Dilution & Molarity M₁V₁ = M₂V₂",
            titleAr = "تخفيف المحاليل ومعادلة المولارية",
            equation = "M₁V₁ = M₂V₂  |  pH = -log₁₀[H⁺]",
            safetyEn = "Always add acid slowly to water, never water into concentrated strong acid.",
            safetyAr = "أضف الحمض إلى الماء ببطء دائماً وتجنب العكس.",
            toolsRequiredEn = listOf("Volumetric Flask", "Graduated Cylinder", "Wash Bottle", "pH Sensor"),
            toolsRequiredAr = listOf("دورق عياري", "مخبار مدرج", "قارورة غسل", "مستشعر pH"),
            param1LabelEn = "Final Volume V₂", param1LabelAr = "الحجم الكلي V₂",
            param1Range = 25f..500f, param1Default = 100f, param1Unit = "mL",
            param2LabelEn = "Stock HCl Molarity (25 mL)", param2LabelAr = "تركيز المخزون (25 مل)",
            param2OptionsEn = listOf("0.10 M", "0.50 M", "1.00 M"),
            param2OptionsAr = listOf("0.10 M", "0.50 M", "1.00 M"),
            challengeGoalEn = "Dilute 25 mL of 1.00 M stock to reach 0.10 M final molarity (pH = 1.00).",
            challengeGoalAr = "خفّف 25 مل من محلول 1.00 M للوصول إلى تركيز نهائي 0.10 M.",
            inquiryHintEn = "Check how each 10× volume increase raises pH of strong acid by +1.0 unit.",
            inquiryHintAr = "راقب كيف ترفع زيادة الحجم 10 أضعاف قيمة pH بمقدار +1.0."
        ),

        // Category 2: Reactions & Stoichiometry
        VirtualExperimentSpec(
            id = "limiting_reactant_balloon", number = 5, category = LabCategory.REACTIONS_STOICH,
            titleEn = "Limiting Reactant H₂ Balloon Yield",
            titleAr = "المتفاعل المحدد وتصاعد الهيدروجين Mg + HCl",
            equation = "Mg(s) + 2HCl(aq) → MgCl₂(aq) + H₂(g)↑",
            safetyEn = "Keep flames away from flammable Hydrogen gas balloons!",
            safetyAr = "أبعد أي مصدر لهب عن بالون غاز الهيدروجين القابل للاشتعال!",
            toolsRequiredEn = listOf("Erlenmeyer Flask", "Hydrogen Balloon", "Mg Ribbon", "Balance", "Goggles"),
            toolsRequiredAr = listOf("دورق مخروطي", "بالون", "شريط مغنيسيوم", "ميزان", "نظارات السلامة"),
            param1LabelEn = "Mg Mass Added", param1LabelAr = "كتلة المغنيسيوم",
            param1Range = 0.5f..4.0f, param1Default = 1.2f, param1Unit = "g",
            param2LabelEn = "1.0 M HCl Volume", param2LabelAr = "حجم حمض HCl 1.0 M",
            param2OptionsEn = listOf("50 mL (0.05 mol)", "100 mL (0.10 mol)", "200 mL (0.20 mol)"),
            param2OptionsAr = listOf("50 مل (0.05 مول)", "100 مل (0.10 مول)", "200 مل (0.20 مول)"),
            challengeGoalEn = "Find exact stoichiometric ratio producing ≥ 1.12 L H₂ with zero excess solid Mg.",
            challengeGoalAr = "حقق نسبة متكافئة تنتج ≥ 1.12 لتر H₂ دون بقاء مغنيسيوم متبقٍ.",
            inquiryHintEn = "0.10 mol HCl completely reacts with 0.05 mol Mg (1.215 g).",
            inquiryHintAr = "0.10 مول HCl تتفاعل تماماً مع 0.05 مول مغنيسيوم (1.215 جم)."
        ),
        VirtualExperimentSpec(
            id = "double_replacement_precip", number = 6, category = LabCategory.REACTIONS_STOICH,
            titleEn = "Double Replacement & Colorful Precipitates",
            titleAr = "الإحلال المزدوج وتكوّن الرواسب الملونة",
            equation = "Pb(NO₃)₂(aq) + 2KI(aq) → PbI₂(s)↓ + 2KNO₃(aq)",
            safetyEn = "Handle heavy metal salts with gloves and dispose into waste bottle, not sink.",
            safetyAr = "تعامل مع أملاح الفلزات الثقيلة بالقفازات وتخلص منها في حاوية النفايات.",
            toolsRequiredEn = listOf("Test Tubes", "Dropper Pipettes", "Lab Gloves", "Waste Beaker"),
            toolsRequiredAr = listOf("أنابيب اختبار", "قطارات", "قفازات", "كأس نفايات"),
            param1LabelEn = "Reagent Drops Added", param1LabelAr = "عدد القطرات المضافة",
            param1Range = 1f..20f, param1Default = 10f, param1Unit = "drops",
            param2LabelEn = "Ion Pair Mixed", param2LabelAr = "الزوج الأيوني المختبر",
            param2OptionsEn = listOf("Pb²⁺ + I⁻ (Golden Yellow)", "Ag⁺ + Cl⁻ (Pure White)", "Cu²⁺ + OH⁻ (Sky Blue)"),
            param2OptionsAr = listOf("رصاص + يوديد (أصفر ذهبي)", "فضة + كلوريد (أبيض)", "نحاس + هيدروكسيد (أزرق)"),
            challengeGoalEn = "Produce the vibrant Golden Rain Lead(II) Iodide (PbI₂) precipitate.",
            challengeGoalAr = "حضّر راسب يوديد الرصاص الأصفر الذهبي اللامع PbI₂.",
            inquiryHintEn = "Observe insoluble crystal particles settling rapidly to the tube base.",
            inquiryHintAr = "لاحظ ترسب الجسيمات الصلبة غير الذائبة في قاع الأنبوب."
        ),
        VirtualExperimentSpec(
            id = "single_replacement_series", number = 7, category = LabCategory.REACTIONS_STOICH,
            titleEn = "Metal Activity Series Displacement",
            titleAr = "سلسلة النشاط الكيميائي والإحلال الفلزي",
            equation = "Zn(s) + CuSO₄(aq) → ZnSO₄(aq) + Cu(s)",
            safetyEn = "Avoid skin contact with copper(II) sulfate crystals.",
            safetyAr = "تجنب ملامسة كبريتات النحاس للجلد.",
            toolsRequiredEn = listOf("Beaker", "Metal Strips", "Sandpaper", "Forceps"),
            toolsRequiredAr = listOf("كأس زجاجي", "شرائح فلزية", "ورق صنفرة", "ملقط"),
            param1LabelEn = "Contact Time", param1LabelAr = "زمن الغمر",
            param1Range = 0f..10f, param1Default = 6f, param1Unit = "min",
            param2LabelEn = "Metal + Solution Pair", param2LabelAr = "الفلز والمحلول",
            param2OptionsEn = listOf("Zn + CuSO₄ (Reacts!)", "Mg + HCl (Rapid H₂!)", "Cu + ZnSO₄ (No Reaction)"),
            param2OptionsAr = listOf("خارصين + CuSO₄ (يتفاعل)", "مغنيسيوم + HCl (سريع جداً)", "نحاس + ZnSO₄ (لا تفاعل)"),
            challengeGoalEn = "Test a pair higher on the Activity Series that displaces Cu²⁺ ions visibly.",
            challengeGoalAr = "اختر تفاعلاً يحل فيه فلز أنشط محل أيونات النحاس.",
            inquiryHintEn = "Mg > Zn > Fe > H > Cu in oxidation reactivity.",
            inquiryHintAr = "ترتيب النشاط التنازلي: Mg ثم Zn ثم H ثم Cu."
        ),
        VirtualExperimentSpec(
            id = "decomposition_h2o2", number = 8, category = LabCategory.REACTIONS_STOICH,
            titleEn = "Catalytic H₂O₂ Oxygen Decomposition",
            titleAr = "تفكك فوق أكسيد الهيدروجين بوجود الحفاز",
            equation = "2H₂O₂(aq) —(MnO₂)→ 2H₂O(l) + O₂(g)↑",
            safetyEn = "30% peroxide irritates skin; stand back as warm oxygen foam rises quickly.",
            safetyAr = "فوق الأكسيد مهيج للجلد؛ ابتعد قليلاً عند تصاعد رغوة الأكسجين الدافئة.",
            toolsRequiredEn = listOf("Graduated Cylinder", "Safety Shield", "Scoopula MnO₂", "Thermometer"),
            toolsRequiredAr = listOf("مخبار مدرج", "حاجز أمان", "ملعقة MnO₂", "مقياس حرارة"),
            param1LabelEn = "H₂O₂ Concentration", param1LabelAr = "تركيز H₂O₂",
            param1Range = 3f..30f, param1Default = 15f, param1Unit = "%",
            param2LabelEn = "Catalyst Used", param2LabelAr = "المحفز المستخدم",
            param2OptionsEn = listOf("No Catalyst (Slow)", "KI Catalyst", "MnO₂ Catalyst (Fastest)"),
            param2OptionsAr = listOf("بدون حفاز (بطيء)", "حفاز يوديد البوتاسيوم", "حفاز MnO₂ (الأسرع)"),
            challengeGoalEn = "Reach O₂ foam index ≥ 85% with MnO₂ catalytic decomposition.",
            challengeGoalAr = "حقق مؤشر رغوة أكسجين ≥ 85% باستخدام حفاز MnO₂.",
            inquiryHintEn = "Notice temperature rises too: peroxide decomposition is exothermic!",
            inquiryHintAr = "لاحظ ارتفاع الحرارة أيضاً: تفكك فوق الأكسيد طارد للحرارة!"
        ),

        // Category 3: Atoms, Bonding & Tests
        VirtualExperimentSpec(
            id = "flame_test_spectra", number = 9, category = LabCategory.ATOMS_BONDING,
            titleEn = "Atomic Emission Flame Test Lab",
            titleAr = "اختبار اللهب والطيف الذري للفلزات",
            equation = "e⁻(ground) + ΔE → e⁻(excited) → Photon(hν) + e⁻(ground)",
            safetyEn = "Tie back hair/clothing near Bunsen burner and hold loop with insulated handle.",
            safetyAr = "تأكد من إبعاد الملابس عن الموقد واستخدم سلك بلاتين معزول.",
            toolsRequiredEn = listOf("Bunsen Burner", "Nichrome Wire Loop", "HCl Rinse", "Cobalt Glass"),
            toolsRequiredAr = listOf("موقد بنسن", "سلك نيكروم", "حمض تنظيف", "زجاج أزرق"),
            param1LabelEn = "Air Valve / Flame Heat", param1LabelAr = "فتحة الهواء / الحرارة",
            param1Range = 400f..1400f, param1Default = 1100f, param1Unit = "°C",
            param2LabelEn = "Metal Cation Salt", param2LabelAr = "ملح الكاتيون المختبر",
            param2OptionsEn = listOf("Li⁺ (Crimson Red)", "Na⁺ (Golden Yellow)", "K⁺ (Lilac Violet)", "Cu²⁺ (Emerald Green)"),
            param2OptionsAr = listOf("ليثيوم (أحمر قرمزي)", "صوديوم (أصفر ذهبي)", "بوتاسيوم (بنفسجي)", "نحاس (أخضر زمردي)"),
            challengeGoalEn = "Produce the Emerald Green Copper(II) emission spectrum above 900°C.",
            challengeGoalAr = "أنتج لون اللهب الأخضر الزمردي لأيون النحاس فوق 900°م.",
            inquiryHintEn = "Each element emits a fingerprint wavelength because electron shell gaps are quantized.",
            inquiryHintAr = "كل عنصر يبعث لوناً مميزاً بسبب اختلاف مستويات الطاقة بين مداراته."
        ),
        VirtualExperimentSpec(
            id = "electrolyte_conductivity", number = 10, category = LabCategory.ATOMS_BONDING,
            titleEn = "Electrolyte vs. Non-Electrolyte Conductivity",
            titleAr = "التوصيل الكهربائي للإلكتروليتات والمحاليل",
            equation = "NaCl(aq) → Na⁺ + Cl⁻ (Strong) | C₆H₁₂O₆(aq) (Non-Ionizing)",
            safetyEn = "Turn off electrode power switch before rinsing graphite probes.",
            safetyAr = "أغلق مصدر الجهد قبل غسل أقطاب الجرافيت.",
            toolsRequiredEn = listOf("Conductivity Bulb Rig", "Carbon Electrodes", "250 mL Beaker", "Distilled Water"),
            toolsRequiredAr = listOf("دائرة المصباح الكاشف", "أقطاب كربون", "كأس زجاجي", "ماء مقطر"),
            param1LabelEn = "Solute Added", param1LabelAr = "كمية المذاب",
            param1Range = 0f..20f, param1Default = 10f, param1Unit = "g",
            param2LabelEn = "Compound Type", param2LabelAr = "نوع المركب",
            param2OptionsEn = listOf("NaCl (Strong Ionic)", "CH₃COOH (Weak Acid)", "Sugar C₆H₁₂O₆ (Covalent)"),
            param2OptionsAr = listOf("ملح الطعام (إلكتروليت قوي)", "حمض الخل (إلكتروليت ضعيف)", "السكر (لا إلكتروليت)"),
            challengeGoalEn = "Light the conductivity bulb at ≥ 90% brightness using dissociated ionic ions.",
            challengeGoalAr = "أضئ المصباح بنسبة ≥ 90% باستخدام مركب أيوني تام التأين.",
            inquiryHintEn = "Only mobile aqueous ions carry electric current between the two electrodes.",
            inquiryHintAr = "تنتقل الكهرباء في المحلول فقط عبر الأيونات الحرة المتحركة."
        ),
        VirtualExperimentSpec(
            id = "crystal_lattice_melt", number = 11, category = LabCategory.ATOMS_BONDING,
            titleEn = "Bond Strength & Melting Point Bench",
            titleAr = "مقارنة قوة الروابط ودرجات الانصهار",
            equation = "Covalent Wax (~55°C) < Sucrose (~186°C) < Ionic NaCl (~801°C)",
            safetyEn = "Use crucible tongs on hot plate; never touch hot porcelain crucible.",
            safetyAr = "استخدم ملقط البوتقة ولا تلمس السخان الساخن.",
            toolsRequiredEn = listOf("Electric Hot Plate", "Porcelain Crucible", "High-Temp Probe", "Tongs"),
            toolsRequiredAr = listOf("سخان كهربائي", "بوتقة خزفية", "مجس حراري", "ملقط"),
            param1LabelEn = "Heating Temperature", param1LabelAr = "درجة حرارة السخان",
            param1Range = 25f..900f, param1Default = 150f, param1Unit = "°C",
            param2LabelEn = "Solid Sample", param2LabelAr = "العينة الصلبة",
            param2OptionsEn = listOf("Paraffin Wax (Molecular)", "Sugar (Polar Covalent)", "Table Salt NaCl (Ionic)"),
            param2OptionsAr = listOf("شمع البرافين (جزيئي)", "السكر (تساهمي قطبي)", "ملح NaCl (شبكة أيونية)"),
            challengeGoalEn = "Exceed 805 °C to observe NaCl ionic crystal lattice melting into glowing liquid.",
            challengeGoalAr = "تجاوز 805°م لملاحظة انصهار الشبكة الأيونية لملح الطعام.",
            inquiryHintEn = "Strong electrostatic attraction in all 3 dimensions demands far more thermal energy.",
            inquiryHintAr = "تتطلب الشبكة الأيونية ثلاثية الأبعاد طاقة حرارية عالية جداً لتفكيكها."
        ),
        VirtualExperimentSpec(
            id = "density_column_mix", number = 12, category = LabCategory.ATOMS_BONDING,
            titleEn = "Polarity, Density & Miscibility Tower",
            titleAr = "القطبية والكثافة وبرج السوائل",
            equation = "ρ = m / V  |  Like Dissolves Like (Polar vs Nonpolar)",
            safetyEn = "Cap test cylinder gently; keep hydrocarbon oil away from flames.",
            safetyAr = "أبعد الزيوت الهيدروكربونية عن اللهب.",
            toolsRequiredEn = listOf("Tall Cylinder", "Pipette", "Digital Scale", "Stirrer"),
            toolsRequiredAr = listOf("مخبار طويل", "ماصة", "ميزان رقمي", "محرك"),
            param1LabelEn = "Dissolved Salt in Water", param1LabelAr = "كمية الملح المذاب بالماء",
            param1Range = 0f..35f, param1Default = 15f, param1Unit = "g",
            param2LabelEn = "Layer Combination", param2LabelAr = "السوائل المضافة",
            param2OptionsEn = listOf("Honey + Water + Vegetable Oil", "Ethanol + Water (Miscible!)"),
            param2OptionsAr = listOf("عسل + ماء + زيت نباتي", "إيثانول + ماء (يمتزجان!)"),
            challengeGoalEn = "Increase saltwater density above 1.15 g/mL by dissolving ≥ 25 g salt.",
            challengeGoalAr = "ارفع كثافة المحلول الملحي فوق 1.15 جم/مل بإذابة ≥ 25 جم ملح.",
            inquiryHintEn = "Polar water & ethanol hydrogen-bond together cleanly, whereas nonpolar oil separates on top.",
            inquiryHintAr = "يمتزج الإيثانول القطبي مع الماء بالروابط الهيدروجينية، بينما ينفصل الزيت غير القطبي."
        ),

        // Category 4: Thermochemistry & Kinetics
        VirtualExperimentSpec(
            id = "calorimetry_exo_endo", number = 13, category = LabCategory.THERMO_KINETICS,
            titleEn = "Coffee-Cup Calorimetry (Exo vs Endo)",
            titleAr = "المسعر الحراري (التفاعلات الطاردة والماصة)",
            equation = "q = m · c · ΔT  (c_water = 4.184 J/g·°C)",
            safetyEn = "Insulate foam cup lid cleanly to minimize heat loss.",
            safetyAr = "أغلق غطاء المسعر بإحكام لتقليل تسرب الحرارة.",
            toolsRequiredEn = listOf("Insulated Calorimeter", "Thermometer", "Stirrer", "Balance"),
            toolsRequiredAr = listOf("مسعر معزول", "مقياس حرارة", "ساق تحريك", "ميزان"),
            param1LabelEn = "Reactant Mass", param1LabelAr = "كتلة المادة المتفاعلة",
            param1Range = 2f..20f, param1Default = 10f, param1Unit = "g",
            param2LabelEn = "Reaction System", param2LabelAr = "النظام الحراري",
            param2OptionsEn = listOf("CaCl₂ Dissolve (Exothermic Hot)", "NH₄NO₃ Cold Pack (Endothermic Cold)"),
            param2OptionsAr = listOf("ذوبان CaCl₂ (طارد يسخن)", "نترات الأمونيوم NH₄NO₃ (ماص يبرد)"),
            challengeGoalEn = "Produce a ΔT drop below 15.0 °C using the Ammonium Nitrate cold-pack reaction.",
            challengeGoalAr = "احصل على تبريد دون 15.0°م باستخدام تفاعل الكمادة الباردة NH₄NO₃.",
            inquiryHintEn = "Notice q_reaction = -q_solution: when water cools, the system absorbed energy!",
            inquiryHintAr = "عندما تبرد المياه فإن التفاعل امتص طاقة حرارية من المحلول (ΔH > 0)."
        ),
        VirtualExperimentSpec(
            id = "rate_temperature", number = 14, category = LabCategory.THERMO_KINETICS,
            titleEn = "Temperature & Effective Collision Speed",
            titleAr = "أثر درجة الحرارة على سرعة التفاعل",
            equation = "S₂O₃²⁻ + 2H⁺ → S(s)↓ + SO₂ + H₂O",
            safetyEn = "Observe cross-mark disappearance from above; avoid inhaling sulfur fumes.",
            safetyAr = "راقب اختفاء العلامة من الأعلى وتجنب استنشاق الغاز.",
            toolsRequiredEn = listOf("Conical Flask", "Stopwatch", "Water Bath", "X-Mark Card"),
            toolsRequiredAr = listOf("دورق", "ساعة إيقاف", "حمام مائي", "بطاقة علامة X"),
            param1LabelEn = "Bath Temperature", param1LabelAr = "حرارة الحمام المائي",
            param1Range = 10f..70f, param1Default = 35f, param1Unit = "°C",
            param2LabelEn = "Acid Molarity", param2LabelAr = "تركيز الحمض",
            param2OptionsEn = listOf("0.5 M HCl", "1.0 M HCl", "2.0 M HCl"),
            param2OptionsAr = listOf("0.5 M HCl", "1.0 M HCl", "2.0 M HCl"),
            challengeGoalEn = "Cut reaction time below 8 seconds using ≥ 55 °C and 2.0 M concentration!",
            challengeGoalAr = "خفّض زمن التفاعل لأقل من 8 ثوانٍ برفع الحرارة ≥ 55°م والتركيز 2.0 M!",
            inquiryHintEn = "Rule of thumb: every +10 °C roughly doubles effective collision rate.",
            inquiryHintAr = "كل زيادة بمقدار 10 درجات مئوية تضاعف تقريباً معدل التصادمات الفعالة."
        ),
        VirtualExperimentSpec(
            id = "rate_surface_area", number = 15, category = LabCategory.THERMO_KINETICS,
            titleEn = "Surface Area & Acid Rate (CaCO₃ + HCl)",
            titleAr = "مساحة السطح وسرعة تفاعل كربونات الكالسيوم",
            equation = "CaCO₃(s) + 2HCl(aq) → CaCl₂(aq) + H₂O(l) + CO₂(g)↑",
            safetyEn = "Wear goggles; use fume hood if large powdered samples react vigorously.",
            safetyAr = "ارتدِ النظارات الواقية عند فوران المسحوق السريع.",
            toolsRequiredEn = listOf("Flask on Balance", "Cotton Plug", "Mortar & Pestle", "Stopwatch"),
            toolsRequiredAr = listOf("دورق فوق ميزان", "سدادة قطن", "هاون للطحن", "ساعة إيقاف"),
            param1LabelEn = "HCl Concentration", param1LabelAr = "تركيز HCl",
            param1Range = 0.5f..3.0f, param1Default = 1.5f, param1Unit = "M",
            param2LabelEn = "Marble Particle Size", param2LabelAr = "حجم حبيبات الرخام",
            param2OptionsEn = listOf("Single Large Lump", "Medium Chips", "Fine Crushed Powder"),
            param2OptionsAr = listOf("قطعة كبيرة واحدة", "رقائق متوسطة", "مسحوق ناعم مطحون"),
            challengeGoalEn = "Achieve maximum CO₂ evolution rate (≥ 85% speed index) with Fine Powder.",
            challengeGoalAr = "حقق أقصى سرعة تصاعد للغاز (≥ 85%) باستخدام المسحوق الناعم.",
            inquiryHintEn = "Total mass stays 10 g, yet powder exposes hundreds of times more surface area to acid!",
            inquiryHintAr = "الكتلة ثابتة ولكن الطحن يعرّض آلاف الأضعاف من السطح للتصادم مع الحمض!"
        ),
        VirtualExperimentSpec(
            id = "catalyst_energy_hill", number = 16, category = LabCategory.THERMO_KINETICS,
            titleEn = "Catalyst Activation Energy (Ea) Profile",
            titleAr = "تأثير العامل الحفاز على طاقة التنشيط Ea",
            equation = "Reactants → [Transition State]* → Products  (Ea ↓ with Catalyst)",
            safetyEn = "Simulation module: inspect energy barrier values safely.",
            safetyAr = "وحدة محاكاة آمنة لدراسة منحنيات الطاقة.",
            toolsRequiredEn = listOf("Energy Analyzer", "Reaction Chamber", "Catalyst Cartridge"),
            toolsRequiredAr = listOf("محلل الطاقة", "غرفة التفاعل", "محفز"),
            param1LabelEn = "Collision Kinetic Energy", param1LabelAr = "طاقة تصادم الجسيمات",
            param1Range = 20f..100f, param1Default = 55f, param1Unit = "kJ",
            param2LabelEn = "Pathway Mode", param2LabelAr = "مسار التفاعل",
            param2OptionsEn = listOf("Uncatalyzed (Ea = 75 kJ)", "Pt/MnO₂ Catalyst (Ea = 42 kJ)"),
            param2OptionsAr = listOf("بدون حفاز (Ea = 75 kJ)", "بوجود حفاز (Ea = 42 kJ)"),
            challengeGoalEn = "Enable reaction at 55 kJ kinetic energy by turning on the Catalyst!",
            challengeGoalAr = "اجعل التفاعل ينجح عند طاقة 55 kJ عبر تفعيل العامل الحفاز!",
            inquiryHintEn = "Observe that Reactants (40 kJ) and Products (15 kJ) keep ΔH = -25 kJ identical.",
            inquiryHintAr = "لاحظ أن طاقة المتفاعلات والنواتج ΔH تبقى ثابتة تماماً."
        ),

        // Category 5: Gases & Equilibrium
        VirtualExperimentSpec(
            id = "boyles_law_piston", number = 17, category = LabCategory.GASES_EQUILIBRIUM,
            titleEn = "Boyle's Law Syringe Piston (P₁V₁ = P₂V₂)",
            titleAr = "قانون بويل للغازات (المكبس والضغط والحجم)",
            equation = "P₁V₁ = P₂V₂   (at constant T and n)",
            safetyEn = "Do not exceed cylinder 4.0 atm safety seal limit.",
            safetyAr = "لا تتجاوز حد الأمان 4.0 atm داخل الأسطوانة.",
            toolsRequiredEn = listOf("Gas Syringe", "Pressure Gauge", "Thermo Lock 298 K"),
            toolsRequiredAr = listOf("مكبس غاز مدرج", "مقياس ضغط", "مثبت حرارة 298 K"),
            param1LabelEn = "Piston Volume V₂", param1LabelAr = "حجم المكبس V₂",
            param1Range = 1.0f..8.0f, param1Default = 4.0f, param1Unit = "L",
            param2LabelEn = "Initial State (V₁ = 4 L)", param2LabelAr = "الحالة الابتدائية",
            param2OptionsEn = listOf("P₁ = 1.0 atm (1 mol)", "P₁ = 1.5 atm (1.5 mol)"),
            param2OptionsAr = listOf("P₁ = 1.0 atm", "P₁ = 1.5 atm"),
            challengeGoalEn = "Compress the 4.0 L @ 1.0 atm gas to reach exact pressure P₂ = 2.0 atm.",
            challengeGoalAr = "اضغط الغاز (4.0 L, 1.0 atm) ليصل الضغط بدقة إلى 2.0 atm.",
            inquiryHintEn = "Halving container volume doubles particle collisions per second against walls.",
            inquiryHintAr = "تقليص الحجم للنصف يضاعف تصادمات الجزيئات مع الجدران."
        ),
        VirtualExperimentSpec(
            id = "charles_law_balloon", number = 18, category = LabCategory.GASES_EQUILIBRIUM,
            titleEn = "Charles's Law Thermal Balloon (V₁/T₁ = V₂/T₂)",
            titleAr = "قانون شارل (تمدد الغاز بالحرارة بالكلفن)",
            equation = "V₁ / T₁(K) = V₂ / T₂(K)   [T(K) = °C + 273]",
            safetyEn = "Use tongs around hot oil/water baths; watch flexible balloon size carefully.",
            safetyAr = "استخدم الملقط قرب الحمام الساخن وراقب تمدد البالون.",
            toolsRequiredEn = listOf("Elastic Gas Balloon", "Thermal Bath", "Kelvin Probe", "Volume Scale"),
            toolsRequiredAr = listOf("بالون مرن", "حمام حراري", "مجس كلفن", "مقياس حجم"),
            param1LabelEn = "Temperature (Kelvin)", param1LabelAr = "درجة الحرارة (كلفن)",
            param1Range = 200f..600f, param1Default = 300f, param1Unit = "K",
            param2LabelEn = "Gas Sample", param2LabelAr = "نوع الغاز",
            param2OptionsEn = listOf("Helium (V₁ = 2.0 L @ 300 K)", "Nitrogen (V₁ = 3.0 L @ 300 K)"),
            param2OptionsAr = listOf("هيليوم (2.0 L عند 300 K)", "نيتروجين (3.0 L عند 300 K)"),
            challengeGoalEn = "Double Helium balloon volume from 2.0 L to 4.0 L by setting T₂ = 600 K!",
            challengeGoalAr = "ضاعف حجم بالون الهيليوم من 2.0 L إلى 4.0 L عبر رفع الحرارة إلى 600 K!",
            inquiryHintEn = "Cooling down toward 200 K shrinks the balloon directly because average molecular speed slows.",
            inquiryHintAr = "التبريد يبطئ الجزيئات فيتقلص حجم البالون طردياً مع كلفن."
        ),
        VirtualExperimentSpec(
            id = "kmt_phase_chamber", number = 19, category = LabCategory.GASES_EQUILIBRIUM,
            titleEn = "Kinetic Molecular Theory & Phase Changes",
            titleAr = "نظرية الحركة الجزيئية وتحولات الحالة",
            equation = "Solid (< 0°C) ⇌ Liquid (0–100°C) ⇌ Steam (> 100°C)",
            safetyEn = "Watch steam valve pressure when boiling water above 100 °C.",
            safetyAr = "راقب صمام البخار عند تسخين الماء فوق 100°م.",
            toolsRequiredEn = listOf("Sealed Phase Chamber", "Digital Heater", "Thermometer", "Motion Viewer"),
            toolsRequiredAr = listOf("غرفة حالات المادة", "سخان رقمي", "مقياس حرارة", "عارض حركة الجزيئات"),
            param1LabelEn = "Chamber Temperature", param1LabelAr = "حرارة الغرفة المغلقة",
            param1Range = -30f..150f, param1Default = 25f, param1Unit = "°C",
            param2LabelEn = "Substance Studied", param2LabelAr = "المادة المختبرة",
            param2OptionsEn = listOf("Water H₂O (mp 0°C, bp 100°C)", "Ethanol (mp -114°C, bp 78°C)"),
            param2OptionsAr = listOf("الماء (انصهار 0°، غليان 100°)", "الإيثانول (غليان 78°م)"),
            challengeGoalEn = "Heat Ethanol to 85 °C while Water remains Liquid — compare IMF strengths!",
            challengeGoalAr = "سخّن الإيثانول إلى 85°م ليتبخر بينما يبقى الماء سائلاً وقارن التجاذب البيني!",
            inquiryHintEn = "Observe particles transition from vibrating crystal → sliding fluid → fast flying gas.",
            inquiryHintAr = "شاهد تحول الجسيمات من اهتزاز مقيد ← انزلاق سائل ← حركة غازية سريعة."
        ),
        VirtualExperimentSpec(
            id = "reversible_equilibrium", number = 20, category = LabCategory.GASES_EQUILIBRIUM,
            titleEn = "Le Chatelier Equilibrium Shift (N₂O₄ ⇌ 2NO₂)",
            titleAr = "مبدأ لوشاتيليه والاتزان الكيميائي",
            equation = "N₂O₄(g, Colorless) + Heat ⇌ 2NO₂(g, Reddish-Brown)",
            safetyEn = "Always keep NO₂/N₂O₄ ampoules sealed permanently.",
            safetyAr = "حافظ على أنابيب الغاز محكمة الغلق دائماً.",
            toolsRequiredEn = listOf("Sealed Gas Tubes", "Ice Bath", "Hot Water Bath", "Colorimeter"),
            toolsRequiredAr = listOf("أنابيب غاز مغلقة", "حمام ثلجي", "حمام ساخن", "مقياس شدة اللون"),
            param1LabelEn = "Equilibrium Temperature", param1LabelAr = "درجة حرارة التوازن",
            param1Range = 0f..90f, param1Default = 25f, param1Unit = "°C",
            param2LabelEn = "Stress Applied", param2LabelAr = "المؤثر المطبق",
            param2OptionsEn = listOf("Thermal Shift (T Control)", "Compress Pressure (Shifts Left)"),
            param2OptionsAr = listOf("تغيير الحرارة", "زيادة الضغط (ينزاح لليسار)"),
            challengeGoalEn = "Shift equilibrium strongly toward deep reddish-brown NO₂ by heating ≥ 70 °C!",
            challengeGoalAr = "ادفع الاتزان نحو غاز NO₂ البني المحمر بالتسخين ≥ 70°م!",
            inquiryHintEn = "Since forward dissociation is endothermic, adding heat drives equilibrium right.",
            inquiryHintAr = "بما أن التفكك الأمامي ماص للحرارة، فإن التسخين يدفع الاتزان نحو النواتج."
        )
    ) + VirtualLabExtended8.experiments

    val byId: Map<String, VirtualExperimentSpec> = experiments.associateBy { it.id }

    fun titrationPhForNaohAdded(addedMl: Float, acidMolarity: Double = 0.50): Double {
        // Simulates 25.0 mL of HCl (acidMolarity) titrated with 0.50 M NaOH
        val va = 25.0
        val ma = acidMolarity.coerceIn(0.10, 1.00)
        val mb = 0.50
        val vb = addedMl.toDouble().coerceIn(0.0, 50.0)
        val totalVol = va + vb
        val molH = ma * va / 1000.0
        val molOH = mb * vb / 1000.0
        return when {
            abs(molH - molOH) < 1e-6 -> 7.00
            molH > molOH -> {
                val hConc = (molH - molOH) / (totalVol / 1000.0)
                (-log10(hConc.coerceAtLeast(1e-7))).coerceIn(0.3, 6.95)
            }
            else -> {
                val ohConc = (molOH - molH) / (totalVol / 1000.0)
                val pOH = -log10(ohConc.coerceAtLeast(1e-7))
                (14.0 - pOH).coerceIn(7.05, 13.7)
            }
        }
    }

    fun evaluateReadout(
        spec: VirtualExperimentSpec,
        param1: Float,
        param2Index: Int,
        progress: Float,
        acidMolarity: Double = 0.50
    ): LabSimulationReadout {
        val p = progress.coerceIn(0f, 1f)
        return when (spec.id) {
            "vinegar_baking_soda" -> {
                val vinegar = param1.toInt()
                val sodaG = listOf(5, 10, 15, 20).getOrElse(param2Index) { 10 }
                val molesAcid = (vinegar / 1000.0) * 0.83
                val molesSoda = sodaG / 84.01
                val reacted = minOf(molesAcid, molesSoda)
                val co2L = reacted * 24.0 * p
                val temp = 22.0 - (reacted * 38.0).coerceAtMost(4.5) * p
                val excess = sodaG > 8 && vinegar < 120
                val endPh = (2.5 + (reacted / 0.08).coerceAtMost(1.0) * 4.2 + (if (excess) 0.5 else 0.0)) * p + 2.5 * (1f - p)
                LabSimulationReadout(
                    "CO₂ Gas Yield", "كمية غاز CO₂", "${String.format(java.util.Locale.US, "%.2f", co2L)} L",
                    "pH & ΔT", "pH والحرارة", "pH ${String.format(java.util.Locale.US, "%.1f", endPh)} | ${String.format(java.util.Locale.US, "%.1f", temp)}°C",
                    endPh, temp,
                    if (p > 0.1f) "Vigorous fizzing cools flask to ${String.format(java.util.Locale.US, "%.1f", temp)}°C and inflates balloon!" else "Ready to mix CH₃COOH + NaHCO₃.",
                    if (p > 0.1f) "تصاعدت فقاعات CO₂ وانخفضت الحرارة إلى ${String.format(java.util.Locale.US, "%.1f", temp)}°م!" else "جاهز لخلط الخل وبيكربونات الصوديوم.",
                    0xFF00C4B8, 0xFF7C3AED, bubbleIntensity = p,
                    challengePassed = p > 0.8f && (22.0 - temp) >= 2.5 && endPh >= 6.0
                )
            }
            "indicators_dissolving" -> {
                val ph = when (param2Index) {
                    0 -> 7.0 - 4.5 * p
                    1 -> 7.0
                    2 -> 7.0 + 2.3 * p
                    else -> 7.0
                }
                val colorHex = when (param2Index) {
                    0 -> if (p > 0.25f) 0xFFEF4444L else 0xFF8B5CF6L
                    1 -> 0xFF8B5CF6L
                    2 -> if (p > 0.25f) 0xFF00C4B8L else 0xFF8B5CF6L
                    else -> 0xFF38BDF8L
                }
                val sampleEn = when (param2Index) {
                    0 -> "Acid Red / Pink"
                    1 -> "Neutral Violet"
                    2 -> "Base Turquoise"
                    else -> "${(p * 100).toInt()}% Hydrated"
                }
                val sampleAr = when (param2Index) {
                    0 -> "أحمر / وردي حمضي"
                    1 -> "بنفسجي متعادل"
                    2 -> "فيروزي قاعدي"
                    else -> "ذوبان ${(p * 100).toInt()}%"
                }
                val obsEn = when (param2Index) {
                    0 -> "Vinegar donates H₃O⁺ ions, shifting Red Cabbage indicator from violet to bright red (pH ${String.format(java.util.Locale.US, "%.2f", ph)})."
                    1 -> "Pure water remains balanced ([H⁺] = [OH⁻]), keeping indicator violet at pH 7.00."
                    2 -> "Baking soda base increases OH⁻, shifting indicator to vibrant turquoise (pH ${String.format(java.util.Locale.US, "%.2f", ph)})."
                    else -> "Polar H₂O molecules hydrate Na⁺ and Cl⁻ crystal ions while keeping neutral pH 7.00."
                }
                val obsAr = when (param2Index) {
                    0 -> "يمنح الخل أيونات H₃O⁺ فيتحول كاشف الملفوف للأحمر (pH ${String.format(java.util.Locale.US, "%.2f", ph)})."
                    1 -> "يبقى الماء النقي متعادلاً باللون البنفسجي عند pH 7.00."
                    2 -> "ترفع بيكربونات الصوديوم أيونات OH⁻ فيتحول الكاشف للفيروزي (pH ${String.format(java.util.Locale.US, "%.2f", ph)})."
                    else -> "تحيط جزيئات الماء القطبية بأيونات Na⁺ وCl⁻ فتذيب البلورة عند pH 7.00."
                }
                LabSimulationReadout(
                    "Indicator / Dissolve", "الكاشف / الذوبان", "$sampleEn ($sampleAr)",
                    "Measured pH", "قيمة pH", String.format(java.util.Locale.US, "%.2f", ph),
                    ph, 22.5, obsEn, obsAr, colorHex,
                    bubbleIntensity = if (param2Index == 2) p * 0.25f else 0f,
                    challengePassed = p > 0.5f && param2Index == 2 && ph > 8.5
                )
            }
            "titration_burette" -> {
                val eqVol = ((25.0 * acidMolarity) / 0.50).toFloat()
                val ph = titrationPhForNaohAdded(param1, acidMolarity)
                val liquidColor = when (param2Index) {
                    0 -> when { // Phenolphthalein: colorless < 8.2, pale pink 8.2..10.0, magenta > 10.0
                        ph < 8.0 -> 0xFFE3F4F6
                        abs(param1 - eqVol) <= 0.65f || ph in 8.0..10.2 -> 0xFFF9A8D4
                        else -> 0xFFDB2777
                    }
                    1 -> when { // Bromothymol Blue: yellow < 6.0, green 6.0..7.6, blue > 7.6
                        ph < 6.0 -> 0xFFFACC15
                        ph <= 7.8 -> 0xFF10B981
                        else -> 0xFF2563EB
                    }
                    2 -> when { // Methyl Orange: red < 3.1, orange 3.1..4.4, yellow > 4.4
                        ph < 3.1 -> 0xFFEF4444
                        ph <= 4.4 -> 0xFFF97316
                        else -> 0xFFFDE047
                    }
                    else -> when { // Universal Indicator
                        ph < 4.5 -> 0xFFEF4444
                        ph < 6.5 -> 0xFFF59E0B
                        ph <= 7.6 -> 0xFF10B981
                        else -> 0xFF3B82F6
                    }
                }
                val nearEq = abs(param1 - eqVol) <= 0.55f
                val eqStr = String.format(java.util.Locale.US, "%.1f", eqVol)
                val obsEn = when {
                    param1 <= 0.05f -> "Initial analyte: 25.0 mL HCl (${String.format(java.util.Locale.US, "%.2f", acidMolarity)} M) at pH ${String.format(java.util.Locale.US, "%.2f", ph)}. Equivalence Point = $eqStr mL. Add NaOH drops from burette!"
                    nearEq -> "EQUIVALENCE & ENDPOINT HIT at ${String.format(java.util.Locale.US, "%.1f", param1)} mL (pH ${String.format(java.util.Locale.US, "%.2f", ph)})! Equivalence Point (pH=7.00 at $eqStr mL) vs Indicator shift shown clearly."
                    param1 < eqVol - 0.55f -> "Still acidic (${String.format(java.util.Locale.US, "%.1f", param1)} / $eqStr mL, pH ${String.format(java.util.Locale.US, "%.2f", ph)}). Drip slower near $eqStr mL!"
                    else -> "OVERSHOOT past $eqStr mL (${String.format(java.util.Locale.US, "%.1f", param1)} mL, pH ${String.format(java.util.Locale.US, "%.2f", ph)}). Reset burette and switch to +0.1 mL drops near equivalence!"
                }
                val obsAr = when {
                    param1 <= 0.05f -> "المحلول الابتدائي: 25.0 مل HCl (${String.format(java.util.Locale.US, "%.2f", acidMolarity)} M)، pH=${String.format(java.util.Locale.US, "%.2f", ph)}. نقطة التكافؤ المتوقعة = $eqStr مل. ابدأ التقطير!"
                    nearEq -> "إصابة دقيقة لنقطة التكافؤ والنهاية عند ${String.format(java.util.Locale.US, "%.1f", param1)} مل (pH ${String.format(java.util.Locale.US, "%.2f", ph)})!"
                    param1 < eqVol - 0.55f -> "المحلول لا يزال حمضياً (${String.format(java.util.Locale.US, "%.1f", param1)} / $eqStr مل، pH=${String.format(java.util.Locale.US, "%.2f", ph)}). قطّر ببطء!"
                    else -> "تجاوزت نقطة التكافؤ ($eqStr مل ← pH=${String.format(java.util.Locale.US, "%.2f", ph)})! أعد التصفير واستخدم قطرة +0.1 مل."
                }
                LabSimulationReadout(
                    "Burette NaOH", "سحاحة NaOH", "${String.format(java.util.Locale.US, "%.1f", param1)} mL",
                    "Flask pH | V_eq", "pH | التكافؤ", "${String.format(java.util.Locale.US, "%.2f", ph)} | ${eqStr}mL",
                    ph, 22.0, obsEn, obsAr, liquidColor, bubbleIntensity = 0f,
                    challengePassed = nearEq
                )
            }
            "ph_dilution_series" -> {
                val stockM = listOf(0.10, 0.50, 1.00).getOrElse(param2Index) { 1.00 }
                val m2 = (stockM * 25.0 / param1).coerceIn(0.005, 1.0)
                val ph = (-log10(m2)).coerceIn(0.0, 7.0)
                LabSimulationReadout(
                    "Final Molarity M₂", "التركيز النهائي", "${String.format("%.3f", m2)} M",
                    "Diluted pH", "الرقم الهيدروجيني", String.format("%.2f", ph),
                    ph, 22.0,
                    "25 mL of ${stockM} M diluted to ${param1.toInt()} mL lowers H⁺ density → M₂ = ${String.format("%.3f", m2)} M.",
                    "تخفيف 25 مل من ${stockM} M إلى ${param1.toInt()} مل يعطي تركيزاً ${String.format("%.3f", m2)} M.",
                    0xFF60A5FA, challengePassed = stockM == 1.0 && abs(m2 - 0.10) < 0.015
                )
            }
            "limiting_reactant_balloon" -> {
                val hclVol = listOf(50, 100, 200).getOrElse(param2Index) { 100 }
                val molHCl = (hclVol / 1000.0) * 1.0
                val molMg = param1 / 24.305
                val molH2 = minOf(molMg, molHCl / 2.0) * p
                val volH2 = molH2 * 22.4
                val limitEn = if (molMg > molHCl / 2.0 + 0.003) "HCl limiting (excess Mg left)" else if (molHCl / 2.0 > molMg + 0.003) "Mg limiting (excess HCl)" else "Exact Stoichiometric Balance!"
                val limitAr = if (molMg > molHCl / 2.0 + 0.003) "HCl هو المحدد وبقي فائض Mg" else if (molHCl / 2.0 > molMg + 0.003) "Mg هو المحدد وبقي فائض HCl" else "نسبة متكافئة مثالية!"
                LabSimulationReadout(
                    "H₂ Gas (STP)", "غاز الهيدروجين", "${String.format("%.2f", volH2)} L",
                    "Limiting Reagent", "المتفاعل المحدد", if (molMg > molHCl / 2.0) "HCl" else "Mg",
                    2.0, 22.0 + p * 12.0, limitEn, limitAr, 0xFF38BDF8, bubbleIntensity = p,
                    challengePassed = p > 0.8f && volH2 >= 1.10 && molMg <= molHCl / 2.0 + 0.005
                )
            }
            "double_replacement_precip" -> {
                val col = when (param2Index) {
                    0 -> 0xFFFACC15L // PbI2 Golden Yellow
                    1 -> 0xFFF8FAFC // AgCl White
                    else -> 0xFF0EA5E9 // Cu(OH)2 Sky Blue
                }
                val formula = listOf("PbI₂(s)", "AgCl(s)", "Cu(OH)₂(s)").getOrElse(param2Index) { "PbI₂(s)" }
                val massG = (param1 / 20f) * 1.8f * p
                LabSimulationReadout(
                    "Precipitate", "الراسب الناتج", formula,
                    "Solid Mass", "كتلة الراسب", "${String.format("%.2f", massG)} g",
                    7.0, 22.0,
                    "Two clear solutions exchanged ions instantly forming solid $formula.",
                    "تبادل المحلولان الأيونات ليتكون راسب $formula واضح في قاع الأنبوب.",
                    col, bubbleIntensity = 0f,
                    challengePassed = p > 0.7f && param2Index == 0 && param1 >= 8f
                )
            }
            "single_replacement_series" -> {
                val reacts = param2Index != 2
                val activeIntensity = if (reacts) p else 0f
                LabSimulationReadout(
                    "Reaction Status", "حالة التفاعل", if (reacts) "Displaced ✓" else "No Reaction",
                    "Progress", "التقدم", "${(activeIntensity * 100).toInt()}%",
                    if (param2Index == 1) 1.5 else 5.5, 22.0 + activeIntensity * 9.0,
                    if (param2Index == 0) "Zn oxidized to Zn²⁺ while reddish Cu plated on strip!" else if (param2Index == 1) "Mg vigorously bubbles H₂ gas in HCl!" else "Cu sits below Zn on Activity Series — zero change.",
                    if (param2Index == 0) "تأكسد الخارصين وترسب النحاس الأحمر على الشريحة!" else if (param2Index == 1) "تصاعد سريع لفقاعات الهيدروجين!" else "النحاس أقل نشاطاً من الخارصين فلا يحدث إحلال.",
                    if (param2Index == 0) 0xFF93C5FD else 0xFFE2E8F0, bubbleIntensity = if (param2Index == 1) activeIntensity else 0f,
                    challengePassed = p > 0.7f && param2Index == 0
                )
            }
            "decomposition_h2o2" -> {
                val mult = listOf(0.15f, 0.65f, 1.0f).getOrElse(param2Index) { 1f }
                val foamIndex = ((param1 / 30f) * mult * p * 100f).coerceIn(0f, 100f)
                LabSimulationReadout(
                    "O₂ Foam Index", "مؤشر رغوة الأكسجين", "${foamIndex.toInt()}%",
                    "Peak Temp", "أعلى حرارة", "${String.format("%.1f", 22.0 + foamIndex * 0.45)}°C",
                    7.0, 22.0 + foamIndex * 0.45,
                    "Oxygen bubbles surge upward while exothermic heat warms the steam plume!",
                    "تندفع رغوة الأكسجين بقوة مع ارتفاع حرارة التفاعل!",
                    0xFFFDE68A, bubbleIntensity = (foamIndex / 100f),
                    challengePassed = foamIndex >= 85f && param2Index == 2
                )
            }
            "flame_test_spectra" -> {
                val (col, labelEn, labelAr) = when (param2Index) {
                    0 -> Triple(0xFFEF4444L, "Crimson Red (671 nm)", "أحمر قرمزي (Li⁺)")
                    1 -> Triple(0xFFFACC15L, "Golden Yellow (589 nm)", "أصفر ذهبي (Na⁺)")
                    2 -> Triple(0xFFC084FCL, "Lilac Violet (404 nm)", "بنفسجي (K⁺)")
                    else -> Triple(0xFF10B981L, "Emerald Green (515 nm)", "أخضر زمردي (Cu²⁺)")
                }
                val intense = param1 >= 900f
                LabSimulationReadout(
                    "Flame Color", "لون اللهب", labelEn,
                    "Flame Heat", "حرارة اللهب", "${param1.toInt()} °C",
                    7.0, param1.toDouble(),
                    if (intense) "Hot blue burner excites valence electrons cleanly → $labelEn." else "Open air valve > 900°C for crisp emission spectrum.",
                    if (intense) "الحرارة المرتفعة تثير الإلكترونات بوضوح → $labelAr." else "ارفع الحرارة فوق 900°م لوضوح الطيف.",
                    col, challengePassed = param2Index == 3 && param1 >= 900f && p > 0.5f
                )
            }
            "electrolyte_conductivity" -> {
                val brightness = when (param2Index) {
                    0 -> ((param1 / 12f) * 100f).coerceIn(10f, 100f) * p
                    1 -> ((param1 / 20f) * 32f) * p
                    else -> 0f
                }
                LabSimulationReadout(
                    "Bulb Brightness", "إضاءة المصباح", "${brightness.toInt()}%",
                    "Free Ions", "الأيونات الحرة", if (param2Index == 0) "High Na⁺/Cl⁻" else if (param2Index == 1) "Partial H⁺" else "0 (Molecular)",
                    if (param2Index == 1) 3.0 else 7.0, 22.0,
                    if (param2Index == 0) "Dissociated Na⁺ and Cl⁻ carry strong current → bright glow!" else if (param2Index == 1) "Weak acid ionizes partially → dim bulb." else "Covalent sugar molecules carry zero charge → bulb stays off.",
                    if (param2Index == 0) "الأيونات الحرة تنقل التيار بقوة فيتوهج المصباح!" else if (param2Index == 1) "التأين الجزئي يعطي إضاءة خافتة." else "جزيئات السكر غير متأينة فلا يضيء المصباح.",
                    if (brightness > 60) 0xFFFDE047 else 0xFFE2E8F0,
                    challengePassed = param2Index == 0 && brightness >= 90f
                )
            }
            "crystal_lattice_melt" -> {
                val mp = listOf(55f, 186f, 801f).getOrElse(param2Index) { 801f }
                val melted = param1 >= mp
                LabSimulationReadout(
                    "Physical State", "الحالة الفيزيائية", if (melted) "Melted Liquid" else "Solid Crystal",
                    "Sample MP", "درجة الانصهار", "${mp.toInt()} °C",
                    7.0, param1.toDouble(),
                    if (melted) "Thermal energy overcame bonds at ${mp.toInt()} °C!" else "Still solid crystal — heat past ${mp.toInt()} °C to melt.",
                    if (melted) "تغلبت الحرارة على قوى التماسك عند ${mp.toInt()}°م وانصهرت المادة!" else "لا تزال صلبة — ارفع الحرارة فوق ${mp.toInt()}°م.",
                    if (melted) 0xFFFB923C else 0xFFCBD5E1,
                    challengePassed = param2Index == 2 && melted && p > 0.5f
                )
            }
            "density_column_mix" -> {
                val density = 1.00 + (param1 / 100.0) * 0.72
                LabSimulationReadout(
                    "Aqueous Density", "كثافة المحلول", "${String.format("%.2f", density)} g/mL",
                    "Layer Count", "الطبقات", if (param2Index == 0) "3 Distinct" else "Miscible (1)",
                    7.0, 22.0,
                    if (param2Index == 0) "Nonpolar oil floats over polar water (ρ=${String.format("%.2f", density)}) above honey." else "Polar ethanol & water mix completely via H-bonds.",
                    if (param2Index == 0) "يطفو الزيت غير القطبي فوق الماء المالِح وفوقهما العسل بالأسفل." else "يمتزج الإيثانول بالماء تماماً بالروابط الهيدروجينية.",
                    0xFF38BDF8, challengePassed = param2Index == 0 && density >= 1.15 && p > 0.5f
                )
            }
            "calorimetry_exo_endo" -> {
                val delta = if (param2Index == 0) +(param1 * 1.45 * p) else -(param1 * 0.72 * p)
                val finalT = 22.0 + delta
                LabSimulationReadout(
                    "Temperature ΔT", "التغير الحراري", "${if (delta >= 0) "+" else ""}${String.format("%.1f", delta)} °C",
                    "Final Temp", "الحرارة النهائية", "${String.format("%.1f", finalT)} °C",
                    7.0, finalT,
                    if (param2Index == 0) "Exothermic (ΔH < 0): CaCl₂ hydration releases heat to calorimeter water." else "Endothermic (ΔH > 0): NH₄NO₃ dissolving absorbs heat, chilling the cup!",
                    if (param2Index == 0) "طارد للحرارة (ΔH < 0): ترتفع قراءة المسعر الحراري." else "ماص للحرارة (ΔH > 0): تنخفض الحرارة كما في الكمادة الباردة!",
                    if (delta >= 0) 0xFFF97316 else 0xFF0EA5E9,
                    challengePassed = param2Index == 1 && finalT <= 15.0 && p > 0.7f
                )
            }
            "rate_temperature", "rate_surface_area" -> {
                val speed = if (spec.id == "rate_temperature") {
                    (((param1 / 70f) * 0.6f + (param2Index + 1) / 3f * 0.4f) * 100f * p).coerceIn(5f, 100f)
                } else {
                    (((param1 / 3f) * 0.45f + (param2Index + 1) / 3f * 0.55f) * 100f * p).coerceIn(5f, 100f)
                }
                val sec = (45.0 / (speed / 15.0).coerceAtLeast(0.5)).coerceIn(3.5, 45.0)
                LabSimulationReadout(
                    "Rate Speed Index", "مؤشر سرعة التفاعل", "${speed.toInt()}%",
                    "Reaction Time", "الزمن المستغرق", "${String.format("%.1f", sec)} s",
                    2.0, if (spec.id == "rate_temperature") param1.toDouble() else 24.0,
                    "Higher effective collisions/sec drastically shorten completion time (${String.format("%.1f", sec)} s).",
                    "زيادة التصادمات الفعالة تسرّع انتهاء التفاعل إلى ${String.format("%.1f", sec)} ثانية.",
                    0xFF14B8A6, bubbleIntensity = speed / 100f,
                    challengePassed = if (spec.id == "rate_temperature") param1 >= 55f && param2Index == 2 && sec <= 8.0 && p > 0.7f else param2Index == 2 && speed >= 85f
                )
            }
            "catalyst_energy_hill" -> {
                val ea = if (param2Index == 1) 42f else 75f
                val succeeds = param1 >= ea
                LabSimulationReadout(
                    "Activation Barrier Ea", "طاقة التنشيط Ea", "${ea.toInt()} kJ",
                    "Status", "حالة التفاعل", if (succeeds) "Proceeds ✓" else "Too Low (< Ea)",
                    7.0, 22.0,
                    if (succeeds) "Molecules cross Ea = ${ea.toInt()} kJ barrier! Catalyst left ΔH = -25 kJ unchanged." else "Kinetic energy ${param1.toInt()} kJ is below Ea = ${ea.toInt()} kJ — turn on Catalyst or raise energy!",
                    if (succeeds) "نجحت الجسيمات في عبور حاجز Ea=${ea.toInt()} kJ مع بقاء ΔH ثابتة!" else "الطاقة أقل من حاجز Ea؛ فعّل العامل الحفاز لخفض الحاجز!",
                    if (succeeds) 0xFF10B981 else 0xFFF59E0B,
                    challengePassed = param2Index == 1 && succeeds && p > 0.5f
                )
            }
            "boyles_law_piston" -> {
                val p1 = if (param2Index == 0) 1.0 else 1.5
                val p2 = (p1 * 4.0) / param1.toDouble()
                LabSimulationReadout(
                    "Gas Pressure P₂", "ضغط الغاز P₂", "${String.format("%.2f", p2)} atm",
                    "P × V Constant", "ثابت بويل P×V", "${String.format("%.1f", p2 * param1)} L·atm",
                    7.0, 25.0,
                    "Smaller volume crowds particles against walls: P₂ = ${String.format("%.2f", p2)} atm.",
                    "تقليل الحجم يزيد تصادمات الجدران طردياً: P₂ = ${String.format("%.2f", p2)} atm.",
                    0xFF38BDF8, challengePassed = param2Index == 0 && abs(p2 - 2.0) < 0.05
                )
            }
            "charles_law_balloon" -> {
                val v1 = if (param2Index == 0) 2.0 else 3.0
                val v2 = v1 * (param1 / 300.0)
                LabSimulationReadout(
                    "Balloon Volume V₂", "حجم البالون V₂", "${String.format("%.2f", v2)} L",
                    "Kelvin Temp", "حرارة كلفن", "${param1.toInt()} K",
                    7.0, param1 - 273.0,
                    "At ${param1.toInt()} K, faster gas molecules expand balloon to ${String.format("%.2f", v2)} L.",
                    "عند ${param1.toInt()} كلفن تتمدد الجزيئات بالبالون ليصبح الحجم ${String.format("%.2f", v2)} لتر.",
                    0xFFA855F7, challengePassed = param2Index == 0 && param1 >= 595f && p > 0.4f
                )
            }
            "kmt_phase_chamber" -> {
                val isWater = param2Index == 0
                val mp = if (isWater) 0f else -114f
                val bp = if (isWater) 100f else 78f
                val stateEn = when {
                    param1 < mp -> "Solid Crystal"
                    param1 < bp -> "Liquid Fluid"
                    else -> "Gas Vapor!"
                }
                val stateAr = when {
                    param1 < mp -> "صلب متراص"
                    param1 < bp -> "سائل منزلق"
                    else -> "غاز متباعد!"
                }
                LabSimulationReadout(
                    "Phase State", "الحالة الفيزيائية", "$stateEn ($stateAr)",
                    "Temp °C", "الحرارة °م", "${param1.toInt()} °C",
                    7.0, param1.toDouble(),
                    "Water H-bonds hold liquid up to 100 °C while Ethanol boils earlier at 78 °C.",
                    "تؤخر الروابط الهيدروجينية القوية غليان الماء إلى 100°م مقارنة بالإيثانول (78°م).",
                    if (param1 >= bp) 0xFF93C5FD else 0xFF06B6D4,
                    challengePassed = !isWater && param1 in 80f..98f
                )
            }
            "reversible_equilibrium" -> {
                val shiftNo2 = ((param1 / 90f) * (if (param2Index == 1) 0.45f else 1.0f) * 100f * p).coerceIn(10f, 98f)
                val brownColor = if (shiftNo2 > 60f) 0xFF9A3412 else if (shiftNo2 > 35f) 0xFFD97706 else 0xFFFEF3C7
                LabSimulationReadout(
                    "NO₂ Brown %", "نسبة غاز NO₂", "${shiftNo2.toInt()}%",
                    "Shift Direction", "اتجاه الإزاحة", if (param1 > 45f && param2Index == 0) "Right → NO₂" else "Left ← N₂O₄",
                    7.0, param1.toDouble(),
                    "Heating endothermic dissociation darkens ampoule toward brown NO₂; cooling or high pressure turns pale!",
                    "التسخين يدفع الاتزان نحو NO₂ البني المحمر، بينما التبريد أو الضغط يدفعه نحو N₂O₄.",
                    brownColor, challengePassed = param2Index == 0 && param1 >= 70f && p > 0.6f
                )
            }
            else -> VirtualLabExtended8.evaluateExtendedReadout(spec, param1, param2Index, p)
        }
    }
}
