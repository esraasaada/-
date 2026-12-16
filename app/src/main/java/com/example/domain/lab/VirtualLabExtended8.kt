package com.example.domain.lab

import java.util.Locale
import kotlin.math.abs

data class LabEvaluationQuestion(
    val promptEn: String,
    val promptAr: String,
    val optionsEn: List<String>,
    val optionsAr: List<String>,
    val correctIndex: Int,
    val explanationEn: String,
    val explanationAr: String
)

data class LabInquiryBundle(
    val predictionOptionsEn: List<String>,
    val predictionOptionsAr: List<String>,
    val question1: LabEvaluationQuestion,
    val question2: LabEvaluationQuestion
)

data class LabTrialEntry(
    val trialNumber: Int,
    val param1Text: String,
    val param2Text: String,
    val primaryText: String,
    val secondaryText: String,
    val phText: String,
    val tempText: String,
    val numericX: Float,
    val numericY: Float
)

data class LabChartSeries(
    val titleEn: String,
    val titleAr: String,
    val xLabelEn: String,
    val xLabelAr: String,
    val yLabelEn: String,
    val yLabelAr: String,
    val points: List<Pair<Float, Float>>,
    val markerX: Float?,
    val markerY: Float?,
    val referenceLineY: Float? = null,
    val referenceLabel: String = ""
)

object VirtualLabExtended8 {
    val experiments: List<VirtualExperimentSpec> = listOf(
        VirtualExperimentSpec(
            id = "atom_isotopes_lab",
            number = 21,
            category = LabCategory.ATOMS_BONDING,
            titleEn = "Atomic Structure & Isotopes Mass Analyzer",
            titleAr = "بنية الذرة وتحليل كتلة النظائر",
            equation = "A = Z(protons) + N(neutrons)  |  ¹²C vs ¹⁴C",
            safetyEn = "Digital nuclear structure simulator; no radiation hazard present.",
            safetyAr = "محاكي بنية ذرية رقمي آمن تماماً لدراسة النظائر.",
            toolsRequiredEn = listOf("Isotope Selector", "Mass Balance", "Stability Meter"),
            toolsRequiredAr = listOf("منتقي النظائر", "ميزان الكتلة الذرية", "مقياس الاستقرار"),
            param1LabelEn = "Neutron Count (N)",
            param1LabelAr = "عدد النيوترونات (N)",
            param1Range = 5f..14f,
            param1Default = 6f,
            param1Unit = "n⁰",
            param2LabelEn = "Base Element (Atomic Number Z)",
            param2LabelAr = "العنصر الأساسي (العدد الذري Z)",
            param2OptionsEn = listOf("Carbon (Z = 6)", "Oxygen (Z = 8)", "Sodium (Z = 11)"),
            param2OptionsAr = listOf("الكربون (Z = 6)", "الأكسجين (Z = 8)", "الصوديوم (Z = 11)"),
            challengeGoalEn = "Construct radioactive Carbon-14 isotope (Z = 6, N = 8).",
            challengeGoalAr = "كوّن نظير الكربون-14 المشع (Z = 6، N = 8).",
            inquiryHintEn = "Isotopes keep the exact same proton count Z and chemical identity while neutron count N shifts mass A.",
            inquiryHintAr = "تحافظ النظائر على العدد الذري Z والخصائص الكيميائية بينما يغيّر عدد النيوترونات N العدد الكتلي A."
        ),
        VirtualExperimentSpec(
            id = "electron_config_lab",
            number = 22,
            category = LabCategory.ATOMS_BONDING,
            titleEn = "Electron Shells & Valence Aufbau Builder",
            titleAr = "التوزيع الإلكتروني وإلكترونات التكافؤ",
            equation = "Shells: 2, 8, 8, 2  |  1s² 2s² 2p⁶ 3s² 3p⁶ 4s²",
            safetyEn = "Inspect quantum shell diagrams safely on the virtual bench.",
            safetyAr = "استكشف المدارات الإلكترونية ومستويات الطاقة بأمان.",
            toolsRequiredEn = listOf("Electron Gun", "Bohr Ring Display", "Orbital Chart"),
            toolsRequiredAr = listOf("مصدر إلكترونات", "عارض مدارات بور", "مخطط الأفلاك"),
            param1LabelEn = "Atomic Number / Electrons (Z)",
            param1LabelAr = "العدد الذري / الإلكترونات (Z)",
            param1Range = 1f..20f,
            param1Default = 11f,
            param1Unit = "e⁻",
            param2LabelEn = "Notation Mode",
            param2LabelAr = "نمط العرض",
            param2OptionsEn = listOf("Bohr Shells (n=1..4)", "Subshell Aufbau (spdf)"),
            param2OptionsAr = listOf("مستويات بور الرئيسية", "توزيع تحت المستويات spdf"),
            challengeGoalEn = "Build Calcium (Z = 20) to verify 2 valence electrons in Shell 4 (2, 8, 8, 2).",
            challengeGoalAr = "ابنِ توزيع الكالسيوم (Z = 20) للتحقق من وجود إلكتروني تكافؤ في المستوى الرابع.",
            inquiryHintEn = "Compare elements in the same vertical group (like Li Z=3 and Na Z=11): both have 1 valence electron.",
            inquiryHintAr = "قارن عناصر المجموعة الواحدة مثل Li (Z=3) و Na (Z=11): كلاهما يمتلك إلكترون تكافؤ واحداً."
        ),
        VirtualExperimentSpec(
            id = "periodic_trends_lab",
            number = 23,
            category = LabCategory.ATOMS_BONDING,
            titleEn = "Periodic Trends Explorer (Radius, IE, EN)",
            titleAr = "محاكاة تدرج خصائص الجدول الدوري",
            equation = "Period →: Radius ↓, IE ↑, EN ↑  |  Group ↓: Radius ↑",
            safetyEn = "Wear protective goggles when viewing reactive alkali elements in Period 3.",
            safetyAr = "محاكاة مقارنة آمنة لخصائص عناصر الدورتين الثانية والثالثة.",
            toolsRequiredEn = listOf("Atomic Radius Caliper", "Ionization Analyzer", "Pauling Scale"),
            toolsRequiredAr = listOf("مقياس نصف القطر الذري", "محلل طاقة التأين", "مقياس باولنغ"),
            param1LabelEn = "Element Atomic Number (Z)",
            param1LabelAr = "العدد الذري للعنصر (Z)",
            param1Range = 3f..18f,
            param1Default = 11f,
            param1Unit = "Z",
            param2LabelEn = "Measured Periodic Trend",
            param2LabelAr = "الخاصية المقاسة",
            param2OptionsEn = listOf("Atomic Radius (pm)", "1st Ionization Energy (kJ/mol)", "Electronegativity (Pauling)"),
            param2OptionsAr = listOf("نصف القطر الذري (pm)", "طاقة التأين الأولى (kJ/mol)", "السالبية الكهربائية"),
            challengeGoalEn = "Locate Fluorine (Z = 9) under Electronegativity to measure peak value 3.98.",
            challengeGoalAr = "اختر الفلور (Z = 9) تحت مقياس السالبية الكهربائية لقياس القيمة القصوى 3.98.",
            inquiryHintEn = "Observe why Z = 11 (Na) jumps suddenly larger in radius after Z = 10 (Ne): a new n=3 shell opens!",
            inquiryHintAr = "لاحظ القفزة المفاجئة في نصف القطر عند Z=11 (الصوديوم) بسبب فتح مستوى طاقة رئيسي جديد n=3!"
        ),
        VirtualExperimentSpec(
            id = "ionic_covalent_lab",
            number = 24,
            category = LabCategory.ATOMS_BONDING,
            titleEn = "Electronegativity & Ionic vs Covalent Bonding",
            titleAr = "السالبية الكهربائية والروابط الأيونية والتساهمية",
            equation = "ΔEN = |EN₂ − EN₁|  →  Nonpolar < 0.4 ≤ Polar < 1.7 ≤ Ionic",
            safetyEn = "Digital bond polarity simulator.",
            safetyAr = "محاكي قطبية الروابط وتوزيع الكثافة الإلكترونية.",
            toolsRequiredEn = listOf("EN Probe", "Electron Cloud Viewer", "Dipole Vector"),
            toolsRequiredAr = listOf("مجس السالبية", "عارض السحابة الإلكترونية", "متجه العزم القطبي"),
            param1LabelEn = "Partner Atom Electronegativity",
            param1LabelAr = "سالبية الذرة الشريكة",
            param1Range = 0.8f..4.0f,
            param1Default = 3.16f,
            param1Unit = "EN",
            param2LabelEn = "Primary Atom Selected",
            param2LabelAr = "الذرة الأساسية المختارة",
            param2OptionsEn = listOf("Sodium Na (EN = 0.93)", "Carbon C (EN = 2.55)", "Hydrogen H (EN = 2.20)"),
            param2OptionsAr = listOf("صوديوم Na (0.93)", "كربون C (2.55)", "هيدروجين H (2.20)"),
            challengeGoalEn = "Adjust partner EN with Hydrogen (2.20) to produce a Polar Covalent bond (0.5 ≤ ΔEN ≤ 1.5).",
            challengeGoalAr = "اضبط سالبية الشريك مع الهيدروجين لتكوين رابطة تساهمية قطبية (0.5 ≤ ΔEN ≤ 1.5).",
            inquiryHintEn = "When ΔEN ≥ 1.7, electron cloud transfers almost completely forming an ionic cation-anion pair.",
            inquiryHintAr = "عندما يكون ΔEN ≥ 1.7 تنتقل الإلكترونات كلياً تقريباً لتنشأ رابطة أيونية."
        ),
        VirtualExperimentSpec(
            id = "vsepr_shapes_lab",
            number = 25,
            category = LabCategory.ATOMS_BONDING,
            titleEn = "VSEPR Molecular Shapes & Bond Angles",
            titleAr = "نظرية VSEPR والأشكال الجزيئية والزوايا",
            equation = "Repulsion: Lone-Lone > Lone-Bond > Bond-Bond",
            safetyEn = "Interactive 2.5D valence-shell repulsion model.",
            safetyAr = "نموذج تفاعلي لتنافر أزواج إلكترونات التكافؤ.",
            toolsRequiredEn = listOf("Central Atom Hub", "Bond Pegs", "Lone Pair Orbitals", "Protractor"),
            toolsRequiredAr = listOf("ذرة مركزية", "روابط كيميائية", "أزواج حرة", "منقلة زوايا"),
            param1LabelEn = "Bonding Atom Regions",
            param1LabelAr = "عدد الذرات المرتبطة",
            param1Range = 2f..4f,
            param1Default = 4f,
            param1Unit = "bonds",
            param2LabelEn = "Lone Electron Pairs on Central Atom",
            param2LabelAr = "الأزواج الإلكترونية الحرة",
            param2OptionsEn = listOf("0 Lone Pairs", "1 Lone Pair", "2 Lone Pairs"),
            param2OptionsAr = listOf("0 زوج حر", "1 زوج حر", "2 زوج حر"),
            challengeGoalEn = "Configure Water (H₂O) geometry: 2 bonding pairs + 2 lone pairs → Bent 104.5°.",
            challengeGoalAr = "اضبط شكل جزيء الماء H₂O: رابطتان + زوجان حران ← منحنٍ بزاوية 104.5°.",
            inquiryHintEn = "Notice how adding 1 lone pair squeezes tetrahedral 109.5° down to 107° (NH₃), and 2 lone pairs to 104.5°!",
            inquiryHintAr = "لاحظ كيف تضغط الأزواج الحرة زاوية رباعي الأوجه من 109.5° إلى 107° ثم 104.5°!"
        ),
        VirtualExperimentSpec(
            id = "imf_boiling_lab",
            number = 26,
            category = LabCategory.GASES_EQUILIBRIUM,
            titleEn = "Intermolecular Forces & Boiling Point Bench",
            titleAr = "القوى بين الجزيئية ودرجة الغليان",
            equation = "London Dispersion < Dipole-Dipole < Hydrogen Bonding",
            safetyEn = "Do not exceed pressure seal warning above 390 K in sealed flasks.",
            safetyAr = "راقب مؤشر الضغط عند تسخين العينة فوق 390 كلفن.",
            toolsRequiredEn = listOf("Thermal Chamber", "Kelvin Sensor", "IMF Force Gauge"),
            toolsRequiredAr = listOf("حجرة حرارية", "مجس كلفن", "مقياس قوى التجاذب"),
            param1LabelEn = "Chamber Temperature (K)",
            param1LabelAr = "درجة حرارة الغرفة (كلفن)",
            param1Range = 80f..400f,
            param1Default = 250f,
            param1Unit = "K",
            param2LabelEn = "Molecular Sample",
            param2LabelAr = "العينة الجزيئية",
            param2OptionsEn = listOf("CH₄ (London, bp 111 K)", "HCl (Dipole, bp 188 K)", "H₂O (H-Bond, bp 373 K)"),
            param2OptionsAr = listOf("ميثان CH₄ (تشتت، 111 K)", "كلوريد الهيدروجين HCl (ثنائي قطب، 188 K)", "ماء H₂O (رابطة هيدروجينية، 373 K)"),
            challengeGoalEn = "Set chamber between 200 K and 350 K with HCl so HCl vaporizes while H₂O would stay liquid.",
            challengeGoalAr = "اضبط الحرارة بين 200 و350 K مع HCl لتتأكد من تبخره بينما يبقى الماء سائلاً.",
            inquiryHintEn = "Strong N-H, O-H, and F-H hydrogen bonds drastically elevate boiling temperatures.",
            inquiryHintAr = "ترفع الروابط الهيدروجينية درجة الغليان بشكل كبير مقارنة بقوى التشتت الضعيفة."
        ),
        VirtualExperimentSpec(
            id = "conservation_balance_lab",
            number = 27,
            category = LabCategory.REACTIONS_STOICH,
            titleEn = "Law of Conservation of Mass (Sealed vs Open Flask)",
            titleAr = "قانون حفظ الكتلة (دورق مغلق مقابل مفتوح)",
            equation = "CaCO₃(s) + 2HCl(aq) → CaCl₂(aq) + H₂O(l) + CO₂(g)↑",
            safetyEn = "Use flexible balloon seal over sealed reaction vessel to prevent pressure build-up.",
            safetyAr = "استخدم بالوناً مرناً لإغلاق الدورق دون تعريضه لضغط مفرط.",
            toolsRequiredEn = listOf("0.01 g Digital Balance", "Balloon-Sealed Flask", "Open Beaker"),
            toolsRequiredAr = listOf("ميزان حساس 0.01 جم", "دورق مغلق ببالون", "كأس مفتوح"),
            param1LabelEn = "Initial Total Reactant Mass",
            param1LabelAr = "الكتلة الكلية للمتفاعلات",
            param1Range = 10f..60f,
            param1Default = 30f,
            param1Unit = "g",
            param2LabelEn = "Reaction System Type",
            param2LabelAr = "نوع النظام",
            param2OptionsEn = listOf("Closed Sealed System (Trap Gas)", "Open System (Gas Escapes)"),
            param2OptionsAr = listOf("نظام مغلق (حجز الغاز)", "نظام مفتوح (هروب CO₂)"),
            challengeGoalEn = "Prove Δm = 0.00 g conservation using ≥ 30 g reactants in a Closed Sealed System.",
            challengeGoalAr = "أثبت أن التغير بالكتلة Δm = 0.00 جم باستخدام ≥ 30 جم في النظام المغلق.",
            inquiryHintEn = "Mass only appears to decrease in an open flask because invisible CO₂ molecules leave the scale!",
            inquiryHintAr = "يبدو أن الكتلة تنقص في الدورق المفتوح فقط لأن غاز CO₂ يتسرب إلى الهواء!"
        ),
        VirtualExperimentSpec(
            id = "physical_chemical_changes_lab",
            number = 28,
            category = LabCategory.REACTIONS_STOICH,
            titleEn = "Physical vs Chemical Change Evidence Bench",
            titleAr = "التمييز بين التغيرات الفيزيائية والكيميائية",
            equation = "H₂O(s) → H₂O(l) [Physical]  |  4Fe + 3O₂ → 2Fe₂O₃ [Chemical]",
            safetyEn = "Avoid touching hot ceramic plates during thermal decomposition tests.",
            safetyAr = "تجنب لمس لوح التسخين أثناء اختبار التحلل الحراري.",
            toolsRequiredEn = listOf("Thermal Stage", "Indicator Strip", "Magnifier", "Thermometer"),
            toolsRequiredAr = listOf("منصة تسخين", "شريط كشف", "عدسة مكبرة", "مقياس حرارة"),
            param1LabelEn = "Applied Energy / Moisture %",
            param1LabelAr = "نسبة الطاقة / الرطوبة المطبقة",
            param1Range = 0f..100f,
            param1Default = 75f,
            param1Unit = "%",
            param2LabelEn = "Material Test Case",
            param2LabelAr = "الحالة المختبرة",
            param2OptionsEn = listOf(
                "Ice Melting → Water (Physical)",
                "Iron Nail Rusting → Fe₂O₃ (Chemical)",
                "Sugar Heating → Carbon Caramel (Chemical)",
                "Dry Ice Subliming → CO₂(g) (Physical)"
            ),
            param2OptionsAr = listOf(
                "انصهار الجليد (تغير فيزيائي)",
                "صدأ الحديد (تغير كيميائي)",
                "احتراق السكر وتفحمه (تغير كيميائي)",
                "تسامي الجليد الجاف (تغير فيزيائي)"
            ),
            challengeGoalEn = "Activate a Chemical Change (Rusting or Sugar Caramelizing) at ≥ 70% energy to detect new substances.",
            challengeGoalAr = "فعّل تغيراً كيميائياً (صدأ الحديد أو تفحم السكر) عند طاقة ≥ 70% لرصد مواد جديدة.",
            inquiryHintEn = "Reversible state changes keep the same chemical formula; color shift, gas/odor, or rust indicate chemical change.",
            inquiryHintAr = "التغير الفيزيائي يحفظ الصيغة الكيميائية، أما تغير اللون الدائم أو تكوّن مادة جديدة فيدل على تغير كيميائي."
        )
    )

    fun evaluateExtendedReadout(
        spec: VirtualExperimentSpec,
        param1: Float,
        param2Index: Int,
        progress: Float
    ): LabSimulationReadout {
        val p = progress.coerceIn(0f, 1f)
        return when (spec.id) {
            "atom_isotopes_lab" -> {
                val z = listOf(6, 8, 11).getOrElse(param2Index) { 6 }
                val sym = listOf("C", "O", "Na").getOrElse(param2Index) { "C" }
                val n = param1.toInt()
                val massA = z + n
                val ratio = n.toDouble() / z.toDouble()
                val stable = ratio in 0.95..1.20
                LabSimulationReadout(
                    "Isotope Mass (A)", "العدد الكتلي", "$sym-$massA (p⁺=$z, n⁰=$n)",
                    "Nucleus Status", "استقرار النواة", if (stable) "Stable" else "Radioactive",
                    7.0, 22.0,
                    if (stable) "$sym-$massA has $z protons and $n neutrons inside a balanced stable nucleus."
                    else "$sym-$massA has neutron-proton imbalance (N/Z = ${String.format(Locale.US, "%.2f", ratio)}) and undergoes decay!",
                    if (stable) "نظير $sym-$massA يمتلك $z بروتون و $n نيوترون بنواة مستقرة."
                    else "نظير $sym-$massA غير مستقر نووياً بسبب اختلال نسبة النيوترونات إلى البروتونات!",
                    if (stable) 0xFF0EA5E9 else 0xFFF59E0B,
                    challengePassed = z == 6 && n == 8
                )
            }
            "electron_config_lab" -> {
                val z = param1.toInt().coerceIn(1, 20)
                val s1 = minOf(z, 2)
                val s2 = minOf((z - 2).coerceAtLeast(0), 8)
                val s3 = minOf((z - 10).coerceAtLeast(0), 8)
                val s4 = (z - 18).coerceAtLeast(0)
                val shells = listOf(s1, s2, s3, s4).filter { it > 0 }
                val valence = shells.lastOrNull() ?: z
                val subshellStr = buildString {
                    var rem = z
                    val defs = listOf("1s" to 2, "2s" to 2, "2p" to 6, "3s" to 2, "3p" to 6, "4s" to 2)
                    for ((lbl, cap) in defs) {
                        if (rem <= 0) break
                        val put = minOf(rem, cap)
                        if (isNotEmpty()) append(" ")
                        append("$lbl^$put")
                        rem -= put
                    }
                }
                val configDisplay = if (param2Index == 0) shells.joinToString(", ") else subshellStr
                LabSimulationReadout(
                    "Configuration", "التوزيع الإلكتروني", configDisplay,
                    "Valence e⁻", "إلكترونات التكافؤ", "$valence valence e⁻",
                    7.0, 22.0,
                    "Z = $z arranges electrons as [$configDisplay] with $valence valence electrons determining bonding!",
                    "العدد الذري $z يتوزع كـ [$configDisplay] وعدد إلكترونات التكافؤ = $valence.",
                    0xFF06B6D4,
                    challengePassed = z == 20 && p >= 0f
                )
            }
            "periodic_trends_lab" -> {
                val z = param1.toInt().coerceIn(3, 18)
                val symbols = mapOf(
                    3 to "Li", 4 to "Be", 5 to "B", 6 to "C", 7 to "N", 8 to "O", 9 to "F", 10 to "Ne",
                    11 to "Na", 12 to "Mg", 13 to "Al", 14 to "Si", 15 to "P", 16 to "S", 17 to "Cl", 18 to "Ar"
                )
                val radiusPm = mapOf(
                    3 to 152, 4 to 112, 5 to 87, 6 to 67, 7 to 56, 8 to 48, 9 to 42, 10 to 38,
                    11 to 186, 12 to 160, 13 to 143, 14 to 111, 15 to 98, 16 to 88, 17 to 79, 18 to 71
                )
                val ieKj = mapOf(
                    3 to 520, 4 to 900, 5 to 801, 6 to 1086, 7 to 1402, 8 to 1314, 9 to 1681, 10 to 2081,
                    11 to 496, 12 to 738, 13 to 578, 14 to 787, 15 to 1012, 16 to 1000, 17 to 1251, 18 to 1521
                )
                val enVal = mapOf(
                    3 to 0.98, 4 to 1.57, 5 to 2.04, 6 to 2.55, 7 to 3.04, 8 to 3.44, 9 to 3.98, 10 to 0.0,
                    11 to 0.93, 12 to 1.31, 13 to 1.61, 14 to 1.90, 15 to 2.19, 16 to 2.58, 17 to 3.16, 18 to 0.0
                )
                val sym = symbols[z] ?: "El"
                val valStr = when (param2Index) {
                    0 -> "${radiusPm[z] ?: 100} pm"
                    1 -> "${ieKj[z] ?: 800} kJ/mol"
                    else -> String.format(Locale.US, "%.2f", enVal[z] ?: 1.0)
                }
                LabSimulationReadout(
                    "Element $sym (Z=$z)", "العنصر $sym", valStr,
                    "Period", "الدورة", if (z <= 10) "Period 2" else "Period 3",
                    7.0, 22.0,
                    "Effective nuclear charge Zeff increases across a period, pulling valence shells tighter!",
                    "زيادة الشحنة النووية الفعالة عبر الدورة الواحدة تجذب الإلكترونات بقوة أكبر فتقلص نصف القطر!",
                    if (param2Index == 2 && z == 9) 0xFF10B981 else 0xFF0284C7,
                    challengePassed = z == 9 && param2Index == 2
                )
            }
            "ionic_covalent_lab" -> {
                val baseEn = listOf(0.93, 2.55, 2.20).getOrElse(param2Index) { 2.20 }
                val delta = abs(param1.toDouble() - baseEn)
                val typeEn = when {
                    delta < 0.4 -> "Nonpolar Covalent"
                    delta < 1.7 -> "Polar Covalent"
                    else -> "Ionic Transfer"
                }
                val typeAr = when {
                    delta < 0.4 -> "تساهمية غير قطبية"
                    delta < 1.7 -> "تساهمية قطبية"
                    else -> "رابطة أيونية"
                }
                LabSimulationReadout(
                    "Bond Classification", "تصنيف الرابطة", "$typeEn ($typeAr)",
                    "ΔEN Difference", "فرق السالبية ΔEN", String.format(Locale.US, "%.2f", delta),
                    7.0, 22.0,
                    "Electronegativity difference ΔEN = ${String.format(Locale.US, "%.2f", delta)} determines how strongly electrons are shared or transferred.",
                    "فرق السالبية ΔEN = ${String.format(Locale.US, "%.2f", delta)} يحدد ما إذا كانت الإلكترونات تتشارك أم تنتقل كلياً.",
                    if (delta >= 1.7) 0xFFF59E0B else if (delta >= 0.4) 0xFF6366F1 else 0xFF14B8A6,
                    challengePassed = param2Index == 2 && delta in 0.5..1.5
                )
            }
            "vsepr_shapes_lab" -> {
                val bonds = param1.toInt().coerceIn(2, 4)
                val lone = param2Index.coerceIn(0, 2)
                val (shapeEn, shapeAr, angle) = when (bonds to lone) {
                    2 to 0 -> Triple("Linear", "خطي", "180°")
                    2 to 1 -> Triple("Bent (Trigonal)", "منحنٍ", "117°")
                    2 to 2 -> Triple("Bent (Water H₂O)", "منحنٍ (جزيء الماء)", "104.5°")
                    3 to 0 -> Triple("Trigonal Planar", "مثلث مستوٍ", "120°")
                    3 to 1 -> Triple("Trigonal Pyramidal (NH₃)", "هرمي ثلاثي", "107°")
                    4 to 0 -> Triple("Tetrahedral (CH₄)", "رباعي الأوجه منتظم", "109.5°")
                    else -> Triple("Compressed Asymmetric", "منحني متنافر", "~102°")
                }
                LabSimulationReadout(
                    "Molecular Shape", "الشكل الجزيئي", "$shapeEn ($shapeAr)",
                    "Bond Angle", "زاوية الرابطة", angle,
                    7.0, 22.0,
                    "With $bonds bonded pairs and $lone lone pairs, electron domains minimize repulsion at $angle.",
                    "مع $bonds أزواج رابطة و $lone أزواج حرة تستقر الزاوية عند $angle.",
                    0xFF6366F1,
                    challengePassed = bonds == 2 && lone == 2
                )
            }
            "imf_boiling_lab" -> {
                val bp = listOf(111f, 188f, 373f).getOrElse(param2Index) { 188f }
                val stateEn = if (param1 >= bp) "Gas Vapor (Boiled!)" else "Liquid Condensed"
                val stateAr = if (param1 >= bp) "غاز متبخر" else "سائل متماسك"
                LabSimulationReadout(
                    "Physical Phase", "الحالة الفيزيائية", "$stateEn ($stateAr)",
                    "Normal Boiling Pt", "درجة الغليان", "${bp.toInt()} K",
                    7.0, (param1 - 273f).toDouble(),
                    "Chamber at ${param1.toInt()} K vs boiling threshold ${bp.toInt()} K.",
                    "حرارة الغرفة ${param1.toInt()} K مقارنة بنقطة الغليان ${bp.toInt()} K.",
                    if (param1 >= bp) 0xFF93C5FD else 0xFF0284C7,
                    bubbleIntensity = if (param1 >= bp) p * 0.8f else 0f,
                    challengePassed = param2Index == 1 && param1 in 200f..350f
                )
            }
            "conservation_balance_lab" -> {
                val closed = param2Index == 0
                val lostGas = if (closed) 0.0 else (param1 * 0.28 * p)
                val finalMass = param1 - lostGas
                LabSimulationReadout(
                    "Scale Final Mass", "قراءة الميزان النهائية", "${String.format(Locale.US, "%.2f", finalMass)} g",
                    "Mass Change Δm", "التغير في الكتلة", "${String.format(Locale.US, "%.2f", -lostGas)} g",
                    7.0, 22.0,
                    if (closed) "Sealed balloon traps every CO₂ molecule: mass stays exact (${String.format(Locale.US, "%.2f", finalMass)} g)!"
                    else "Open flask loses ${String.format(Locale.US, "%.2f", lostGas)} g of escaping CO₂ gas into the room!",
                    if (closed) "البالون المغلق يحجز كل جزيئات CO₂ فتبقى الكتلة محفوظة تماماً!"
                    else "يفقد الدورق المفتوح ${String.format(Locale.US, "%.2f", lostGas)} جم من غاز CO₂ الهارب!",
                    if (closed) 0xFF10B981 else 0xFFF59E0B,
                    bubbleIntensity = p * 0.55f,
                    challengePassed = closed && param1 >= 30f && p > 0.5f
                )
            }
            else -> { // physical_chemical_changes_lab
                val isChem = param2Index == 1 || param2Index == 2
                val evidenceEn = when (param2Index) {
                    0 -> "Reversible state change (Solid → Liquid); formula remains H₂O."
                    1 -> "Reddish-brown Fe₂O₃ rust layer formed irreversibly with oxygen!"
                    2 -> "Black carbon & caramel odor formed via chemical breakdown!"
                    else -> "Direct Solid → Gas sublimation; CO₂ molecules unchanged."
                }
                val evidenceAr = when (param2Index) {
                    0 -> "انصهار عكسي من صلب إلى سائل؛ الصيغة H₂O لم تتغير."
                    1 -> "تكوّن أكسيد الحديد البني المحمر كمادة جديدة لا تعود بسهولة!"
                    2 -> "تفحم كيميائي أنتج كربوناً أسود ورائحة جديدة!"
                    else -> "تسامٍ مباشر للثاني أكسيد الكربون دون تكوّن مادة جديدة."
                }
                LabSimulationReadout(
                    "Change Type", "نوع التغير", if (isChem) "Chemical Change" else "Physical Change",
                    "Progress", "شدة التغير", "${(param1 * p).toInt()}%",
                    7.0, 22.0 + if (param2Index == 2) param1 * 1.4 else 0.0,
                    evidenceEn, evidenceAr,
                    if (param2Index == 1) 0xFFB45309 else if (param2Index == 2) 0xFF334155 else 0xFF38BDF8,
                    bubbleIntensity = if (param2Index == 3) p * 0.6f else 0f,
                    challengePassed = isChem && param1 >= 70f && p > 0.5f
                )
            }
        }
    }

    fun inquiryBundleFor(spec: VirtualExperimentSpec): LabInquiryBundle {
        return when (spec.category) {
            LabCategory.ACIDS_SOLUTIONS -> LabInquiryBundle(
                predictionOptionsEn = listOf(
                    "pH changes sharply near neutralization / dilution steps",
                    "pH remains constant regardless of reagent volume",
                    "Stronger acid/base molarity reduces volume required"
                ),
                predictionOptionsAr = listOf(
                    "يتغير الرقم الهيدروجيني pH بحدة قرب نقطة التعادل أو مع التخفيف",
                    "يبقى pH ثابتاً مهما تغيرت الكمية",
                    "المحلول الأعلى تركيزاً يحتاج حجماً أقل للمعادلة"
                ),
                question1 = LabEvaluationQuestion(
                    promptEn = "In ${spec.titleEn}, what causes the pH meter and indicator color to shift?",
                    promptAr = "في تجربة ${spec.titleAr}، ما السبب العلمي لتغير pH ولون الكاشف؟",
                    optionsEn = listOf(
                        "Change in relative [H⁺] and [OH⁻] ion concentrations",
                        "Evaporation of pure glass molecules",
                        "Magnetic attraction inside the beaker"
                    ),
                    optionsAr = listOf(
                        "تغير النسبة بين تركيز أيونات H⁺ و OH⁻ في المحلول",
                        "تبخر جزيئات الزجاج",
                        "التجاذب المغناطيسي داخل الكأس"
                    ),
                    correctIndex = 0,
                    explanationEn = "Acid-base shifts depend directly on [H₃O⁺] vs [OH⁻] balance.",
                    explanationAr = "يعتمد تغير pH ولون الكاشف على توازن أيونات الهيدرونيوم والهيدروكسيد."
                ),
                question2 = LabEvaluationQuestion(
                    promptEn = "Why must measurements near the endpoint or target molarity be performed slowly?",
                    promptAr = "لماذا يجب إضافة القطرات ببطء قرب نقطة التكافؤ أو الهدف المولاري؟",
                    optionsEn = listOf(
                        "Because pH steepens dramatically over a single drop near equivalence",
                        "Because burettes dissolve if emptied fast",
                        "To cool down the thermometer to zero"
                    ),
                    optionsAr = listOf(
                        "لأن قيمة pH تقفز بحدة شديدة عند إضافة قطرة واحدة قرب نقطة التكافؤ",
                        "لأن السحاحة تذوب عند الفتح السريع",
                        "لخفض الحرارة إلى الصفر المئوي"
                ),
                    correctIndex = 0,
                    explanationEn = "Near stoichiometric equivalence, tiny mL additions trigger huge pH jumps.",
                    explanationAr = "قرب نقطة التكافؤ تحدث قفزة كبيرة في pH من قطرة واحدة، لذا يجب التقطير ببطء."
                )
            )
            LabCategory.REACTIONS_STOICH -> LabInquiryBundle(
                predictionOptionsEn = listOf(
                    "Limiting reactant determines maximum product yield & conserved mass",
                    "Excess reactant controls 100% of gas/precipitate formed",
                    "Sealed containers create extra mass out of nothing"
                ),
                predictionOptionsAr = listOf(
                    "المتفاعل المحدد يتحكم بأقصى كمية نواتج وتُحفظ الكتلة في النظام المغلق",
                    "المتفاعل الفائض ينتج كتلة إضافية دائماً",
                    "تنشأ كتلة جديدة من العدم في الدورق المغلق"
                ),
                question1 = LabEvaluationQuestion(
                    promptEn = "Which factor ultimately caps the total moles of product formed in a reaction?",
                    promptAr = "ما العامل الذي يحدد أقصى كمية من النواتج يمكن الحصول عليها؟",
                    optionsEn = listOf(
                        "The limiting reactant consumed first",
                        "The color of the laboratory bench",
                        "Adding a bigger flask without more reagent"
                    ),
                    optionsAr = listOf(
                        "المتفاعل المحدد الذي يُستهلك بالكامل أولاً",
                        "لون طاولة المختبر",
                        "استخدام دورق أكبر دون زيادة المواد"
                    ),
                    correctIndex = 0,
                    explanationEn = "Once the limiting reactant runs out, product formation stops immediately.",
                    explanationAr = "بمجرد نفاد المتفاعل المحدد يتوقف التفاعل عن إنتاج نواتج إضافية."
                ),
                question2 = LabEvaluationQuestion(
                    promptEn = "What happens if gaseous products escape from an unsealed reaction vessel?",
                    promptAr = "ماذا يحدث عند تصاعد الغاز من وعاء تفاعل مفتوح؟",
                    optionsEn = listOf(
                        "Apparent balance reading drops, though total matter in the universe is still conserved",
                        "Matter is permanently destroyed",
                        "Mass doubles automatically"
                    ),
                    optionsAr = listOf(
                        "تقل قراءة الميزان ظاهرياً بسبب هروب الغاز رغم حفظ الكتلة كلياً",
                        "تفنى الذرات نهائياً",
                        "تتضاعف الكتلة تلقائياً"
                    ),
                    correctIndex = 0,
                    explanationEn = "Atoms remain conserved; gas simply leaves the open pan.",
                    explanationAr = "الذرات لا تفنى بل تغادر الغازات الميزان المفتوح إلى الهواء."
                )
            )
            LabCategory.ATOMS_BONDING -> LabInquiryBundle(
                predictionOptionsEn = listOf(
                    "Valence electrons and ΔEN predict bond polarity, shape & flame spectra",
                    "Neutron count dictates chemical bonding exclusively",
                    "All solids melt at the same temperature"
                ),
                predictionOptionsAr = listOf(
                    "إلكترونات التكافؤ وفرق السالبية يحددان نوع الرابطة والشكل والخواص",
                    "النيوترونات وحدها تحدد الروابط الكيميائية",
                    "جميع المواد الصلبة تنصهر عند نفس الدرجة"
                ),
                question1 = LabEvaluationQuestion(
                    promptEn = "Which subatomic electrons control bond formation, flame spectra, and VSEPR shapes?",
                    promptAr = "أي إلكترونات تتحكم في تكوين الروابط والأشكال الجزيئية وألوان اللهب؟",
                    optionsEn = listOf(
                        "Outermost valence shell electrons",
                        "Protons inside the deep nucleus",
                        "Neutrons escaping from mass number"
                    ),
                    optionsAr = listOf(
                        "إلكترونات مستوى التكافؤ الخارجي",
                        "البروتونات داخل النواة",
                        "النيوترونات المتعادلة"
                    ),
                    correctIndex = 0,
                    explanationEn = "Valence electrons govern reactivity, ionization, bonding, and geometry.",
                    explanationAr = "إلكترونات التكافؤ هي المسؤولة عن الترابط والتأين والخصائص الكيميائية."
                ),
                question2 = LabEvaluationQuestion(
                    promptEn = "Why do ionic lattice crystals and H-bonded water show high melting/boiling points?",
                    promptAr = "لماذا تتميز الشبكات الأيونية أو الماء بروابط انصهار وغليان مرتفعة؟",
                    optionsEn = listOf(
                        "Strong electrostatic / dipole attractions require high thermal energy to overcome",
                        "Because they contain zero valence electrons",
                        "Because temperature does not affect kinetic motion"
                    ),
                    optionsAr = listOf(
                        "قوى التجاذب القوية تتطلب طاقة حرارية عالية للتغلب عليها وتفكيكها",
                        "لأنها تخلو من الإلكترونات",
                        "لأن الحرارة لا تؤثر في الجسيمات"
                    ),
                    correctIndex = 0,
                    explanationEn = "Stronger particle attractions require greater kJ energy to separate.",
                    explanationAr = "كلما زادت قوة التجاذب بين الجسيمات ارتفعت الطاقة الحرارية اللازمة لتفكيكها."
                )
            )
            LabCategory.THERMO_KINETICS -> LabInquiryBundle(
                predictionOptionsEn = listOf(
                    "Higher T, greater surface area, or catalyst speeds reaction without altering ΔH",
                    "Catalysts raise activation barrier Ea to slow collisions",
                    "Endothermic dissolving increases calorimeter thermometer reading"
                ),
                predictionOptionsAr = listOf(
                    "رفع الحرارة أو زيادة السطح أو إضافة الحفاز يسرّع التفاعل دون تغيير ΔH",
                    "الحفاز يرفع طاقة التنشيط ليبطئ التفاعل",
                    "التفاعل الماص يرفع قراءة مقياس الحرارة"
                ),
                question1 = LabEvaluationQuestion(
                    promptEn = "How does a catalyst accelerate reaction rate?",
                    promptAr = "كيف يسرّع العامل الحفاز معدل التفاعل الكيميائي؟",
                    optionsEn = listOf(
                        "By providing an alternative pathway with lower activation energy Ea",
                        "By permanently changing ΔH of reactants and products",
                        "By eliminating all particle collisions"
                    ),
                    optionsAr = listOf(
                        "بتوفير مسار بديل ذي طاقة تنشيط Ea أقل",
                        "بتغيير طاقة المتفاعلات والنواتج ΔH",
                        "بمنع تصادم الجسيمات"
                    ),
                    correctIndex = 0,
                    explanationEn = "Catalysts lower Ea while leaving overall ΔH completely unchanged.",
                    explanationAr = "يخفض الحفاز حاجز طاقة التنشيط Ea ويبقى التغير في المحتوى الحراري ΔH ثابتاً."
                ),
                question2 = LabEvaluationQuestion(
                    promptEn = "When an endothermic dissolution chills water in a calorimeter, where did the heat go?",
                    promptAr = "عندما يبرد الماء في المسعر أثناء ذوبان ماص للحرارة، أين ذهبت الطاقة الحرارية؟",
                    optionsEn = listOf(
                        "Absorbed from the water by breaking crystal attractions (ΔH > 0)",
                        "Destroyed completely",
                        "Converted into extra protons"
                    ),
                    optionsAr = listOf(
                        "امتصتها المادة المذابة من الماء لتفكيك شبكتها (ΔH > 0)",
                        "اختفت نهائياً من الوجود",
                        "تحولت إلى بروتونات إضافية"
                    ),
                    correctIndex = 0,
                    explanationEn = "q_reaction = −q_solution; cooling water means the chemical process absorbed energy.",
                    explanationAr = "برودة المحلول تعني انتقال الحرارة من الماء إلى النظام الممتص للطاقة."
                )
            )
            LabCategory.GASES_EQUILIBRIUM -> LabInquiryBundle(
                predictionOptionsEn = listOf(
                    "P varies inversely with V (Boyle), while V rises directly with Kelvin T (Charles)",
                    "Decreasing volume lowers gas pressure in a closed syringe",
                    "Endothermic equilibrium shifts left toward colorless N₂O₄ when heated"
                ),
                predictionOptionsAr = listOf(
                    "يتناسب الضغط عكسياً مع الحجم، بينما يتناسب الحجم طردياً مع كلفن",
                    "تقليص الحجم يخفض ضغط الغاز",
                    "التسخين يدفع التفاعل الماص لليسار"
                ),
                question1 = LabEvaluationQuestion(
                    promptEn = "Why must temperature ALWAYS be converted to Kelvin (K = °C + 273) in Charles's Law?",
                    promptAr = "لماذا يجب استخدام درجة كلفن المطلقة دائماً في قانون شارل للغازات؟",
                    optionsEn = listOf(
                        "Because Kelvin starts at absolute zero where kinetic volume extrapolates linearly to 0",
                        "Because Celsius cannot exceed 100",
                        "Because pressure equals volume in Celsius"
                    ),
                    optionsAr = listOf(
                        "لأن الصفر المطلق يبدأ عند انعدام الطاقة الحركية فتتحقق العلاقة الطردية الصحيحة",
                        "لأن المئوي لا يتجاوز 100",
                        "لأن الضغط يساوي الحجم بالمئوي"
                    ),
                    correctIndex = 0,
                    explanationEn = "Doubling °C does not double molecular kinetic energy; doubling Kelvin T does!",
                    explanationAr = "مضاعفة درجة كلفن فقط هي التي تعبر عن تضاعف الطاقة الحركية للجزيئات."
                ),
                question2 = LabEvaluationQuestion(
                    promptEn = "According to Le Chatelier, what happens when stress (heat or compression) acts on equilibrium?",
                    promptAr = "بحسب مبدأ لوشاتيليه، كيف يستجيب نظام متزن عند تطبيق مؤثر خارجي؟",
                    optionsEn = listOf(
                        "The reaction shifts in the direction that partially counteracts the applied stress",
                        "Equilibrium stops permanently",
                        "Only forward rates ever increase"
                    ),
                    optionsAr = listOf(
                        "ينزاح الاتزان بالاتجاه الذي يخفف من أثر المؤثر الخارجي",
                        "يتوقف التفاعل نهائياً",
                        "يزداد التفاعل الأمامي دائماً"
                    ),
                    correctIndex = 0,
                    explanationEn = "Adding heat shifts endothermic forward direction; higher pressure favors fewer gas moles.",
                    explanationAr = "التسخين يدفع الاتجاه الماص والضغط يفضل الطرف الأقل مولات غازية."
                )
            )
        }
    }

    fun extractNumericY(
        spec: VirtualExperimentSpec,
        readout: LabSimulationReadout
    ): Float {
        val numericFromPrimary = Regex("-?\\d+(?:\\.\\d+)?").find(readout.primaryMetricValue)?.value?.toFloatOrNull()
        return when (spec.id) {
            "titration_burette", "indicators_dissolving", "ph_dilution_series" -> readout.phValue.toFloat()
            "vinegar_baking_soda", "limiting_reactant_balloon" -> numericFromPrimary ?: readout.tempCelsius.toFloat()
            "boyles_law_piston", "charles_law_balloon", "double_replacement_precip",
            "decomposition_h2o2", "electrolyte_conductivity", "density_column_mix",
            "rate_temperature", "rate_surface_area", "reversible_equilibrium",
            "conservation_balance_lab", "atom_isotopes_lab", "electron_config_lab",
            "periodic_trends_lab", "ionic_covalent_lab", "vsepr_shapes_lab", "imf_boiling_lab" ->
                numericFromPrimary ?: readout.tempCelsius.toFloat()
            "crystal_lattice_melt", "calorimetry_exo_endo", "kmt_phase_chamber", "flame_test_spectra" ->
                readout.tempCelsius.toFloat()
            "catalyst_energy_hill" -> numericFromPrimary ?: 42f
            else -> numericFromPrimary ?: readout.tempCelsius.toFloat()
        }
    }

    fun computeChartSeries(
        spec: VirtualExperimentSpec,
        param1: Float,
        param2Index: Int,
        acidMolarity: Double = 0.50,
        trials: List<LabTrialEntry> = emptyList(),
        analyteVolumeMl: Double = 25.0
    ): LabChartSeries {
        return when (spec.id) {
            "titration_burette" -> {
                val eqVol = (analyteVolumeMl * acidMolarity / 0.50).toFloat()
                val pts = (0..80).map { step ->
                    val ml = step * 0.5f
                    val ph = VirtualLabCatalog20.titrationPhForNaohAdded(ml, acidMolarity, analyteVolumeMl).toFloat()
                    ml to ph
                }
                val curPh = VirtualLabCatalog20.titrationPhForNaohAdded(param1, acidMolarity, analyteVolumeMl).toFloat()
                LabChartSeries(
                    titleEn = "Titration pH Curve (Equivalence = ${String.format(Locale.US, "%.1f", eqVol)} mL)",
                    titleAr = "منحنى المعايرة pH (التكافؤ = ${String.format(Locale.US, "%.1f", eqVol)} مل)",
                    xLabelEn = "NaOH Added (mL)", xLabelAr = "حجم NaOH (مل)",
                    yLabelEn = "pH (0–14)", yLabelAr = "الرقم الهيدروجيني",
                    points = pts, markerX = param1, markerY = curPh,
                    referenceLineY = 7.0f, referenceLabel = "pH 7.0"
                )
            }
            "boyles_law_piston" -> {
                val p1 = if (param2Index == 0) 1.0f else 1.5f
                val pts = (1..16).map { i ->
                    val v = 0.5f + i * 0.5f
                    v to (p1 * 4.0f) / v
                }
                val curP = (p1 * 4.0f) / param1.coerceAtLeast(0.5f)
                LabChartSeries(
                    "Boyle's Hyperbola (P vs V)", "منحنى بويل العكسي (P مقابل V)",
                    "Volume (L)", "الحجم (L)", "Pressure (atm)", "الضغط (atm)",
                    pts, param1, curP, referenceLineY = 2.0f, referenceLabel = "2.0 atm"
                )
            }
            "charles_law_balloon" -> {
                val v1 = if (param2Index == 0) 2.0f else 3.0f
                val pts = (200..600 step 40).map { t ->
                    t.toFloat() to v1 * (t / 300f)
                }
                LabChartSeries(
                    "Charles's Linear Expansion (V vs K)", "التمدد الخطي لشارل (V مقابل K)",
                    "Kelvin (K)", "كلفن (K)", "Volume (L)", "الحجم (L)",
                    pts, param1, v1 * (param1 / 300f)
                )
            }
            "catalyst_energy_hill" -> {
                val ea = if (param2Index == 1) 42f else 75f
                val pts = listOf(0f to 40f, 0.25f to 52f, 0.50f to (40f + ea), 0.75f to 28f, 1.0f to 15f)
                LabChartSeries(
                    "Reaction Energy Coordinate", "منحنى طاقة التنشيط Ea",
                    "Reaction Progress", "تقدم التفاعل", "Energy (kJ)", "الطاقة (kJ)",
                    pts, 0.50f, 40f + param1, referenceLineY = 40f + ea, referenceLabel = "Peak"
                )
            }
            else -> {
                val sampleCur = VirtualLabCatalog20.evaluateReadout(spec, param1, param2Index, 1f, acidMolarity, analyteVolumeMl)
                val yLabelEn = when (spec.id) {
                    "indicators_dissolving", "ph_dilution_series" -> "pH Value"
                    "crystal_lattice_melt", "calorimetry_exo_endo", "kmt_phase_chamber", "flame_test_spectra" -> "Temp (°C)"
                    else -> sampleCur.primaryMetricLabelEn
                }
                val yLabelAr = when (spec.id) {
                    "indicators_dissolving", "ph_dilution_series" -> "قيمة pH"
                    "crystal_lattice_melt", "calorimetry_exo_endo", "kmt_phase_chamber", "flame_test_spectra" -> "الحرارة (°م)"
                    else -> sampleCur.primaryMetricLabelAr
                }
                val pts = if (trials.size >= 2) {
                    trials.map { it.numericX to it.numericY }
                } else {
                    (0..5).map { idx ->
                        val v = spec.param1Range.start + (spec.param1Range.endInclusive - spec.param1Range.start) * (idx / 5f)
                        val r = VirtualLabCatalog20.evaluateReadout(spec, v, param2Index, 1f, acidMolarity, analyteVolumeMl)
                        v to extractNumericY(spec, r)
                    }
                }
                LabChartSeries(
                    titleEn = "Experimental Trend Plot (${trials.size} logged trials)",
                    titleAr = "الرسم البياني للقياسات (${trials.size} محاولات مسجلة)",
                    xLabelEn = spec.param1LabelEn, xLabelAr = spec.param1LabelAr,
                    yLabelEn = yLabelEn, yLabelAr = yLabelAr,
                    points = pts,
                    markerX = param1,
                    markerY = extractNumericY(spec, sampleCur)
                )
            }
        }
    }
}

