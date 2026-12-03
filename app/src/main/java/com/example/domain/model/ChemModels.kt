package com.example.domain.model

import com.example.data.local.LabReportEntity
import com.example.data.local.LessonEntity
import com.example.data.local.LessonPlanEntity
import com.example.data.local.LocalChatMessageEntity
import com.example.data.local.QuizQuestionEntity
import com.example.data.local.StudentProfileEntity
import com.example.data.local.UnitEntity
import com.example.data.local.VirtualLabProgressEntity

data class AchievementBadge(
    val id: String,
    val titleEn: String,
    val titleAr: String,
    val descriptionEn: String,
    val descriptionAr: String,
    val isUnlocked: Boolean,
    val progressLabel: String
)

/**
 * Architectural contract for optional online features (cross-device sync & live chat).
 * Intentionally unimplemented offline until a real backend service is configured.
 */
interface CloudSyncGateway {
    val isBackendConfigured: Boolean
    suspend fun pushLocalProgress(): Result<Unit>
    suspend fun pullCourseUpdates(): Result<Unit>
}

class UnconfiguredCloudSyncGateway : CloudSyncGateway {
    override val isBackendConfigured: Boolean = false
    override suspend fun pushLocalProgress(): Result<Unit> =
        Result.failure(IllegalStateException("Cloud backend not configured"))

    override suspend fun pullCourseUpdates(): Result<Unit> =
        Result.failure(IllegalStateException("Cloud backend not configured"))
}

object ChemSeedData {
    val initialUnits = listOf(
        UnitEntity(
            id = "unit_1",
            orderIndex = 1,
            titleEn = "Atomic Structure & Periodic Trends (Sample Unit 1)",
            titleAr = "البنية الذرية والتدرج الدوري (وحدة نموذجية 1)",
            subtitleEn = "Protons, orbitals, valence electrons & periodic properties",
            subtitleAr = "البروتونات، المدارات، إلكترونات التكافؤ وخواص الجدول الدوري",
            summaryEn = "Unit Summary: Atoms are identified by atomic number Z (protons). Valence electrons in the outer shell govern chemical reactivity, while nuclear charge and shielding determine periodic radius and electronegativity trends.",
            summaryAr = "ملخص الوحدة: تتحدد هوية الذرة بالعدد الذري Z (البروتونات). تتحكم إلكترونات التكافؤ في النشاط الكيميائي، بينما يحدد جذب النواة والحجب تدرج نصف القطر والسالبية الكهربائية.",
            formulaBadge = "Z = p⁺"
        ),
        UnitEntity(
            id = "unit_2",
            orderIndex = 2,
            titleEn = "Chemical Bonding & Geometry (Sample Unit 2)",
            titleAr = "الروابط الكيميائية والأشكال الجزيئية (وحدة نموذجية 2)",
            subtitleEn = "Ionic transfer, covalent sharing & VSEPR shapes",
            subtitleAr = "الرابطة الأيونية، التساهمية، ونظرية تنافر أزواج الإلكترونات",
            summaryEn = "Unit Summary: Metals transfer electrons to nonmetals forming ionic lattices, whereas nonmetals share electron pairs in covalent molecules whose 3D angles follow VSEPR repulsion rules.",
            summaryAr = "ملخص الوحدة: تمنح الفلزات إلكترونات للافلزات لتكوين روابط أيونية، بينما تتشارك اللافلزات أزواج الإلكترونات في روابط تساهمية تتبع نظرية VSEPR.",
            formulaBadge = "Na⁺Cl⁻"
        ),
        UnitEntity(
            id = "unit_3",
            orderIndex = 3,
            titleEn = "Reactions & Stoichiometry (Sample Unit 3)",
            titleAr = "التفاعلات والحسابات الكيميائية (وحدة نموذجية 3)",
            subtitleEn = "Conservation of mass, balanced equations & the mole",
            subtitleAr = "قانون حفظ الكتلة، وزن المعادلات، والمول والكتلة المولية",
            summaryEn = "Unit Summary: Mass is conserved in chemical reactions, requiring balanced stoichiometric coefficients. The mole (6.022 × 10²³ particles) converts between lab mass and reacting particle ratios.",
            summaryAr = "ملخص الوحدة: الكتلة محفوظة في التفاعلات الكيميائية مما يتطلب وزن المعادلات. يربط المول (6.022 × 10²³ جسيماً) بين الكتلة المخبرية والنسب الجزيئية.",
            formulaBadge = "n = m/M"
        ),
        UnitEntity(
            id = "unit_4",
            orderIndex = 4,
            titleEn = "Acids, Bases, Indicators & Salts (Sample Unit 4)",
            titleAr = "الأحماض والقواعد والكواشف والأملاح (وحدة نموذجية 4)",
            subtitleEn = "pH scale, natural indicators, dissolving & gas evolution",
            subtitleAr = "مقياس pH، الكواشف الطبيعية، الذوبان وتصاعد الغازات",
            summaryEn = "Unit Summary: Acids (pH < 7) donate H⁺ and bases (pH > 7) accept H⁺. Natural indicators shift color across pH ranges, and acid-carbonate reactions evolve CO₂ gas while absorbing heat.",
            summaryAr = "ملخص الوحدة: الأحماض (pH < 7) تمنح H⁺ والقواعد (pH > 7) تستقبل H⁺. تتغير ألوان الكواشف حسب الرقم الهيدروجيني، وتنتج الكربونات غاز CO₂.",
            formulaBadge = "pH 0–14"
        )
    )

    val initialLessons = listOf(
        LessonEntity(
            id = "u1_l1",
            unitId = "unit_1",
            unitOrder = 1,
            lessonOrder = 1,
            titleEn = "Subatomic Particles & Isotopes",
            titleAr = "الجسيمات دون الذرية والنظائر",
            objectivesEn = "• Identify protons, neutrons, and electrons by charge and location.\n• Calculate mass number A and neutron count for isotopes.",
            objectivesAr = "• تحديد البروتونات والنيوترونات والإلكترونات من حيث الشحنة والموقع.\n• حساب العدد الكتلي A وعدد النيوترونات للنظائر.",
            vocabularyEn = "Atomic Number (Z) • Mass Number (A) • Isotope • Nucleus",
            vocabularyAr = "العدد الذري (Z) • العدد الكتلي (A) • النظير • النواة",
            summaryEn = "Every atom consists of a dense nucleus (protons & neutrons) surrounded by electrons. Isotopes share atomic number Z but differ in mass number A.",
            summaryAr = "تتكون الذرة من نواة موجبة تحتوي البروتونات والنيوترونات، وتدور حولها الإلكترونات السالبة. النظائر تتفق في العدد الذري وتختلف في العدد الكتلي.",
            contentEn = "An element's identity is determined strictly by its atomic number (Z), the number of protons in its nucleus. In a neutral atom, electrons equal protons.\n\nMass number (A) equals protons plus neutrons (A = Z + N). Isotopes of the same element (such as ¹²C and ¹⁴C) have identical electron counts and chemical properties, differing only in neutron count and mass.",
            contentAr = "تُحدَّد هوية العنصر الكيميائي بعدده الذري (Z) الذي يمثل عدد البروتونات داخل النواة. وفي الذرة المتعادلة كهربائياً يتساوى عدد الإلكترونات مع البروتونات.\n\nأما العدد الكتلي (A) فيساوي مجموع البروتونات والنيوترونات (A = Z + N). نظائر العنصر الواحد (مثل الكربون-12 والكربون-14) تتطابق كيميائياً وتختلف في عدد النيوترونات فقط.",
            keyEquation = "A = Z + n⁰  |  ¹²₆C , ¹⁴₆C",
            reviewEn = "Quick Review: Protons define the element; neutrons determine the isotope; electrons drive bonding.",
            reviewAr = "مراجعة سريعة: البروتونات تحدد نوع العنصر، والنيوترونات تحدد النظير، والإلكترونات تحدد الروابط.",
            activityPromptEn = "Isotope Neutron Calculation",
            activityPromptAr = "نشاط حساب النيوترونات",
            activityQuestionEn = "Chlorine-37 has atomic number Z = 17. How many neutrons are in its nucleus?",
            activityQuestionAr = "ذرة الكلور-37 عددها الذري Z = 17، كم عدد النيوترونات في نواتها؟",
            activityOptionsEn = "17 neutrons|20 neutrons|37 neutrons|54 neutrons",
            activityOptionsAr = "17 نيوتروناً|20 نيوتروناً|37 نيوتروناً|54 نيوتروناً",
            activityCorrectIndex = 1
        ),
        LessonEntity(
            id = "u1_l2",
            unitId = "unit_1",
            unitOrder = 1,
            lessonOrder = 2,
            titleEn = "Electron Configuration & Valence Shells",
            titleAr = "التوزيع الإلكتروني وإلكترونات التكافؤ",
            objectivesEn = "• Write ground-state electron configurations (1s, 2s, 2p, 3s, 3p).\n• Determine valence electrons from group number.",
            objectivesAr = "• كتابة التوزيع الإلكتروني الأساسي.\n• تحديد عدد إلكترونات التكافؤ من موقع العنصر.",
            vocabularyEn = "Orbital • Sublevel (s, p) • Valence Electron • Aufbau Principle",
            vocabularyAr = "المدار • المستوى الفرعي • إلكترون التكافؤ • مبدأ أوفباو",
            summaryEn = "Electrons occupy energy shells and sublevels from lowest to highest energy. Outer-shell valence electrons govern bonding.",
            summaryAr = "تتوزع الإلكترونات في مستويات طاقة من الأقل إلى الأعلى، وتحدد إلكترونات المستوى الأخير سلوك العنصر الكيميائي.",
            contentEn = "Electrons fill orbitals in increasing energy order (1s, 2s, 2p, 3s, 3p, 4s...). Each s orbital holds 2 electrons and each p sublevel holds 6.\n\nValence electrons occupy the outermost principal shell. Elements in the same group share valence counts, giving them similar reactivity.",
            contentAr = "تمتلئ المدارات تصاعدياً وفق مبدأ أوفباو. يتسع s لإلكترونين وp لستة إلكترونات.\n\nتقع إلكترونات التكافؤ في الغلاف الخارجي وتتحكم في تكوين الروابط، ولذا تتشابه عناصر المجموعة الواحدة في خواصها.",
            keyEquation = "₁₁Na: 1s² 2s² 2p⁶ 3s¹ (1 valence e⁻)",
            reviewEn = "Quick Review: Count electrons in the highest principal quantum level (n) to find valence electrons.",
            reviewAr = "مراجعة سريعة: عدّ الإلكترونات في أعلى مستوى طاقة رئيسي لمعرفة إلكترونات التكافؤ.",
            activityPromptEn = "Valence Electron Check",
            activityPromptAr = "تحدي إلكترونات التكافؤ",
            activityQuestionEn = "How many valence electrons does Oxygen (1s² 2s² 2p⁴) have?",
            activityQuestionAr = "كم عدد إلكترونات التكافؤ لذرة الأكسجين (1s² 2s² 2p⁴)؟",
            activityOptionsEn = "2|4|6|8",
            activityOptionsAr = "2|4|6|8",
            activityCorrectIndex = 2
        ),
        LessonEntity(
            id = "u1_l3",
            unitId = "unit_1",
            unitOrder = 1,
            lessonOrder = 3,
            titleEn = "Periodic Trends & Electronegativity",
            titleAr = "تدرج الخواص في الجدول الدوري",
            objectivesEn = "• Predict atomic radius changes across periods and down groups.\n• Explain electronegativity trends using effective nuclear charge.",
            objectivesAr = "• توقع تغير نصف القطر الذري عبر الدورات والمجموعات.\n• تفسير تدرج السالبية الكهربائية.",
            vocabularyEn = "Atomic Radius • Electronegativity • Ionization Energy • Shielding",
            vocabularyAr = "نصف القطر الذري • السالبية الكهربائية • طاقة التأين • الحجب",
            summaryEn = "Across a period left to right, atomic radius decreases while ionization energy and electronegativity increase.",
            summaryAr = "بالاتجاه يميناً في الدورة يقل نصف القطر الذري وتزداد طاقة التأين والسالبية الكهربائية.",
            contentEn = "Moving left to right across a period increases nuclear charge (+Z) within the same outer shell, pulling electrons closer and shrinking atomic radius.\n\nMoving down a group adds new shells and inner shielding, enlarging atomic radius and lowering electronegativity.",
            contentAr = "الانتقال يميناً عبر الدورة يزيد شحنة النواة في الغلاف نفسه فتقترب الإلكترونات ويقل نصف القطر. أما النزول في المجموعة فيضيف مستويات جديدة فيزداد نصف القطر.",
            keyEquation = "Period → Radius ↓ , Electronegativity ↑",
            reviewEn = "Quick Review: Fluorine (F) is the most electronegative element on the Periodic Table.",
            reviewAr = "مراجعة سريعة: الفلور (F) هو أعلى العناصر سالبية كهربائية في الجدول الدوري.",
            activityPromptEn = "Periodic Trend Reasoning",
            activityPromptAr = "تطبيق تدرج الخواص",
            activityQuestionEn = "Which Period 2 element has the highest electronegativity?",
            activityQuestionAr = "أي عنصر في الدورة الثانية يمتلك أعلى سالبية كهربائية؟",
            activityOptionsEn = "Lithium (Li)|Carbon (C)|Oxygen (O)|Fluorine (F)",
            activityOptionsAr = "الليثيوم (Li)|الكربون (C)|الأكسجين (O)|الفلور (F)",
            activityCorrectIndex = 3
        ),
        LessonEntity(
            id = "u2_l1",
            unitId = "unit_2",
            unitOrder = 2,
            lessonOrder = 1,
            titleEn = "Ionic vs. Covalent Bonding",
            titleAr = "الرابطة الأيونية والرابطة التساهمية",
            objectivesEn = "• Distinguish electron transfer (ionic) from electron sharing (covalent).\n• Predict bond type from metal/nonmetal combinations.",
            objectivesAr = "• التمييز بين انتقال الإلكترونات (الأيونية) والمشاركة (التساهمية).\n• توقع نوع الرابطة من نوع العناصر.",
            vocabularyEn = "Ionic Bond • Covalent Bond • Octet Rule • Electrostatic Force",
            vocabularyAr = "الرابطة الأيونية • الرابطة التساهمية • قاعدة الثمانية • التجاذب الكهربائي",
            summaryEn = "Ionic bonds transfer electrons between metals and nonmetals; covalent bonds share pairs between nonmetals.",
            summaryAr = "تنشأ الرابطة الأيونية من انتقال الإلكترونات بين فلز ولافلز، بينما تتشارك اللافلزات في الرابطة التساهمية.",
            contentEn = "Atoms seek a full outer octet. Sodium loses 1 electron to Chlorine, forming Na⁺ and Cl⁻ ions attracted electrostatically.\n\nNonmetals like C, H, and O share electron pairs covalently to achieve octets without forming free ions.",
            contentAr = "تسعى الذرات للاستقرار الثماني. يفقد الصوديوم إلكتروناً للكلور فتنشأ أيونات متجاذبة، بينما تتشارك اللافلزات أزواجاً من الإلكترونات.",
            keyEquation = "Na + Cl → Na⁺Cl⁻  |  H· + ·H → H:H",
            reviewEn = "Quick Review: Metal + Nonmetal → Ionic; Nonmetal + Nonmetal → Covalent.",
            reviewAr = "مراجعة سريعة: فلز + لافلز ← أيونية؛ لافلز + لافلز ← تساهمية.",
            activityPromptEn = "Bond Classifier",
            activityPromptAr = "تصنيف الروابط",
            activityQuestionEn = "Which compound forms through ionic electron transfer?",
            activityQuestionAr = "أي مركب ينشأ عن انتقال إلكترونات (رابطة أيونية)؟",
            activityOptionsEn = "CO₂|MgO|CH₄|H₂O",
            activityOptionsAr = "CO₂|MgO|CH₄|H₂O",
            activityCorrectIndex = 1
        ),
        LessonEntity(
            id = "u3_l1",
            unitId = "unit_3",
            unitOrder = 3,
            lessonOrder = 1,
            titleEn = "Balancing Equations & the Mole",
            titleAr = "وزن المعادلات والمول الكيميائي",
            objectivesEn = "• Balance equations using stoichiometric coefficients.\n• Convert mass to moles using n = m / M.",
            objectivesAr = "• وزن المعادلات باستخدام المعاملات.\n• حساب عدد المولات من العلاقة n = m / M.",
            vocabularyEn = "Conservation of Mass • Coefficient • Mole • Molar Mass",
            vocabularyAr = "حفظ الكتلة • المعامل • المول • الكتلة المولية",
            summaryEn = "Equations balance atom counts via coefficients; 1 mole equals 6.022 × 10²³ particles.",
            summaryAr = "تتوازن الذرات بتعديل المعاملات، ويحتوي المول الواحد على 6.022 × 10²³ جسيماً.",
            contentEn = "Lavoisier's law states total mass stays constant. Adjust coefficients in front of formulas—never subscripts.\n\nUse n = m / M to relate laboratory grams to chemical moles. For NaHCO₃, M ≈ 84 g/mol.",
            contentAr = "تُوزن المعادلات بتغيير المعاملات فقط حفاظاً على الكتلة. ويُحسب عدد المولات بقسمة الكتلة على الكتلة المولية (n = m / M).",
            keyEquation = "2H₂ + O₂ → 2H₂O  |  n = m / M",
            reviewEn = "Quick Review: Always check atom totals on both sides after balancing.",
            reviewAr = "مراجعة سريعة: تحقق دائماً من تساوي ذرات كل عنصر في طرفي المعادلة.",
            activityPromptEn = "Stoichiometry Balance Check",
            activityPromptAr = "تحقق من وزن المعادلة",
            activityQuestionEn = "What coefficient balances O₂ in: 4Fe + __O₂ → 2Fe₂O₃?",
            activityQuestionAr = "ما المعامل الصحيح أمام O₂ لوزن: 4Fe + __O₂ → 2Fe₂O₃؟",
            activityOptionsEn = "1|2|3|4",
            activityOptionsAr = "1|2|3|4",
            activityCorrectIndex = 2
        ),
        LessonEntity(
            id = "u4_l1",
            unitId = "unit_4",
            unitOrder = 4,
            lessonOrder = 1,
            titleEn = "Acids, Bases, Indicators & pH",
            titleAr = "الأحماض والقواعد والكواشف ومقياس pH",
            objectivesEn = "• Classify solutions using the 0–14 pH scale.\n• Explain how acid-base indicators shift color with pH.",
            objectivesAr = "• تصنيف المحاليل باستخدام مقياس pH.\n• تفسير تغير ألوان الكواشف بين الوسط الحمضي والقاعدي.",
            vocabularyEn = "Acid • Base • pH Scale • Indicator • Neutralization",
            vocabularyAr = "حمض • قاعدة • الرقم الهيدروجيني • كاشف • تعادل",
            summaryEn = "Acids have pH < 7, neutral water is pH 7, bases have pH > 7. Indicators change color reversibly with pH.",
            summaryAr = "الأحماض أقل من 7، المتعادل 7، والقواعد أكبر من 7، وتغير الكواشف ألوانها تبعاً لـ pH.",
            contentEn = "Vinegar contains acetic acid (pH ~2.5), while dissolved baking soda is mildly basic (pH ~8.3).\n\nNatural anthocyanin (red cabbage) and universal indicators change color smoothly from red/magenta in acids to violet at pH 7 and blue/teal/green in bases.",
            contentAr = "يحتوي الخل على حمض الأسيتيك (pH ~2.5) ومحلول البيكربونات قاعدي (pH ~8.3). يتغير لون كاشف الملفوف الأحمر من الأحمر في الحمض إلى البنفسجي عند التعادل ثم الأزرق/الأخضر في القاعدة.",
            keyEquation = "pH < 7 Acid  |  pH = 7 Neutral  |  pH > 7 Base",
            reviewEn = "Quick Review: Try the Acid-Base Indicators & Dissolving virtual lab to observe these color shifts!",
            reviewAr = "مراجعة سريعة: جرب مختبر الكواشف والذوبان الافتراضي لمشاهدة تغير الألوان!",
            activityPromptEn = "pH Indicator Diagnostic",
            activityPromptAr = "اختبار الكواشف",
            activityQuestionEn = "What color does red cabbage indicator turn in vinegar (acid, pH ~2.5)?",
            activityQuestionAr = "ما اللون الذي يظهره كاشف الملفوف الأحمر في الخل الحمضي (pH ~2.5)؟",
            activityOptionsEn = "Red / Pink|Emerald Green|Bright Yellow|Colorless",
            activityOptionsAr = "أحمر / وردي|أخضر زمردي|أصفر ساطع|عديم اللون",
            activityCorrectIndex = 0
        ),
        LessonEntity(
            id = "u4_l2",
            unitId = "unit_4",
            unitOrder = 4,
            lessonOrder = 2,
            titleEn = "Vinegar & Baking Soda Endothermic Reaction",
            titleAr = "تفاعل الخل وبيكربونات الصوديوم الماص للحرارة",
            objectivesEn = "• Write the balanced equation for acetic acid + sodium bicarbonate.\n• Explain why temperature drops and CO₂ gas evolves.",
            objectivesAr = "• كتابة المعادلة الموزونة لتفاعل الخل وبيكربونات الصوديوم.\n• تفسير تصاعد CO₂ وانخفاض درجة الحرارة.",
            vocabularyEn = "Effervescence • Endothermic • Carbon Dioxide • Carbonate",
            vocabularyAr = "فوران • ماص للحرارة • ثاني أكسيد الكربون • كربونات",
            summaryEn = "CH₃COOH reacts with NaHCO₃ to yield sodium acetate, water, and CO₂ gas bubbles while absorbing heat.",
            summaryAr = "يتفاعل الخل مع البيكربونات منتجاً أسيتات الصوديوم وماءً وغاز CO₂ مع امتصاص حرارة.",
            contentEn = "Proton transfer produces unstable carbonic acid (H₂CO₃), which immediately decomposes into water and carbon dioxide gas (CO₂↑). Net bond breaking absorbs heat from the flask, lowering temperature by 2–4 °C.",
            contentAr = "ينتج حمض الكربونيك غير المستقر الذي يتفكك فوراً لماء وغاز CO₂، ويمتص التفاعل حرارة من الدورق فتنخفض درجة حرارته.",
            keyEquation = "CH₃COOH + NaHCO₃ → CH₃COONa + H₂O + CO₂↑",
            reviewEn = "Quick Review: Open Virtual Lab #1 to control vinegar and baking soda amounts directly.",
            reviewAr = "مراجعة سريعة: افتح المختبر الافتراضي الأول للتحكم بكميات الخل والبيكربونات.",
            activityPromptEn = "Gas Product Identification",
            activityPromptAr = "تحديد الغاز الناتج",
            activityQuestionEn = "Which gas inflates the balloon during the vinegar and baking soda reaction?",
            activityQuestionAr = "ما الغاز الذي ينفخ البالون في تفاعل الخل وبيكربونات الصوديوم؟",
            activityOptionsEn = "Hydrogen (H₂)|Oxygen (O₂)|Carbon Dioxide (CO₂)|Nitrogen (N₂)",
            activityOptionsAr = "الهيدروجين (H₂)|الأكسجين (O₂)|ثاني أكسيد الكربون (CO₂)|النيتروجين (N₂)",
            activityCorrectIndex = 2
        )
    )

    val initialLessonPlans = listOf(
        LessonPlanEntity(
            unitId = "unit_4",
            topicTitle = "Acid–Base Neutralization & Gas Evolution (Grade 10)",
            learningObjectives = "• Explain proton transfer between weak organic acids and bicarbonates.\n• Measure pH shift and endothermic cooling in a guided virtual lab.",
            keyVocabulary = "Acetic Acid, Sodium Bicarbonate, Endothermic, Effervescence, pH, Indicator",
            lessonSteps = "1. Warm-up (5 min): Observe pH strip color on household liquids.\n2. Concept Mini-Lesson (10 min): Balanced equation CH₃COOH + NaHCO₃.\n3. Guided Virtual Lab (15 min): Students test reagent ratios and log observations.\n4. Exit Quiz (10 min): Timed formative check with explanations.",
            teachingResources = "Chemistry Universe Virtual Lab, bilingual audio narration, digital pH & temperature readouts, printable PDF lab report.",
            studentActivities = "Predict gas & cooling behavior, run two virtual simulations, record pH changes, and author a structured lab report.",
            differentiation = "• Support: Audio narration + visual molecule rotation.\n• Extension: Calculate limiting reactant CO₂ volume using n = m/M.",
            formativeAssessment = "4-type interactive quiz (MCQ, True/False, Matching, Short Answer) + Lab observation log.",
            safetyNotes = "Emphasize that virtual simulation teaches procedure but real labs require goggles, ventilation, and teacher supervision.",
            uaeConnection = "Connects directly to UAE water desalination quality monitoring (pH balancing of potable water) and carbon capture research in clean energy."
        )
    )

    val initialQuizQuestions = listOf(
        QuizQuestionEntity(
            id = "q_mcq_1",
            unitId = "unit_1",
            questionType = "MCQ",
            questionEn = "What determines the chemical identity of an element?",
            questionAr = "ما الذي يحدد الهوية الكيميائية للعنصر؟",
            optionsEn = "Number of neutrons|Number of protons (Z)|Mass number (A)|Number of isotopes",
            optionsAr = "عدد النيوترونات|عدد البروتونات (Z)|العدد الكتلي (A)|عدد النظائر",
            correctAnswer = "1",
            explanationEn = "The atomic number Z (proton count) uniquely defines every element.",
            explanationAr = "العدد الذري Z (عدد البروتونات) هو الهوية الفريدة لكل عنصر."
        ),
        QuizQuestionEntity(
            id = "q_tf_1",
            unitId = "unit_1",
            questionType = "TRUE_FALSE",
            questionEn = "True or False: Moving left to right across a period increases atomic radius.",
            questionAr = "صح أم خطأ: بالاتجاه من اليسار إلى اليمين في الدورة يزداد نصف القطر الذري.",
            optionsEn = "True|False",
            optionsAr = "صح|خطأ",
            correctAnswer = "1",
            explanationEn = "False — stronger nuclear charge across a period pulls electrons closer, decreasing radius.",
            explanationAr = "خطأ — زيادة شحنة النواة عبر الدورة تجذب الإلكترونات فيقل نصف القطر."
        ),
        QuizQuestionEntity(
            id = "q_match_1",
            unitId = "unit_2",
            questionType = "MATCHING",
            questionEn = "Match each bond/formula to its correct type: [1] NaCl  [2] H₂O  [3] CO₂ shape",
            questionAr = "طابق كل صيغة بوصفها الصحيح: [1] NaCl  [2] H₂O  [3] شكل CO₂",
            optionsEn = "1-Ionic, 2-Covalent Bent, 3-Linear|1-Covalent, 2-Linear, 3-Ionic|1-Metallic, 2-Ionic, 3-Bent|1-Linear, 2-Ionic, 3-Covalent",
            optionsAr = "1-أيونية، 2-تساهمية منحنية، 3-خطي|1-تساهمية، 2-خطي، 3-أيونية|1-فلزية، 2-أيونية، 3-منحنٍ|1-خطي، 2-أيونية، 3-تساهمية",
            correctAnswer = "0",
            explanationEn = "NaCl is ionic (metal + nonmetal), H₂O is covalent bent (104.5°), and CO₂ is linear (180°).",
            explanationAr = "NaCl رابطة أيونية، والماء تساهمي منحنٍ، وثاني أكسيد الكربون خطي."
        ),
        QuizQuestionEntity(
            id = "q_short_1",
            unitId = "unit_3",
            questionType = "SHORT_ANSWER",
            questionEn = "Short Answer: What is the chemical symbol/formula for Carbon Dioxide gas?",
            questionAr = "إجابة قصيرة: اكتب الصيغة الكيميائية لغاز ثاني أكسيد الكربون؟",
            optionsEn = "",
            optionsAr = "",
            correctAnswer = "CO2|co2|CO₂",
            explanationEn = "Carbon Dioxide consists of one Carbon atom and two Oxygen atoms: CO₂ (CO2).",
            explanationAr = "يتكون ثاني أكسيد الكربون من ذرة كربون وذرتي أكسجين: CO2."
        ),
        QuizQuestionEntity(
            id = "q_mcq_2",
            unitId = "unit_4",
            questionType = "MCQ",
            questionEn = "During the vinegar and baking soda reaction, the temperature of the flask:",
            questionAr = "أثناء تفاعل الخل وبيكربونات الصوديوم، فإن درجة حرارة الدورق:",
            optionsEn = "Decreases (endothermic)|Boils violently|Freezes solid|Stays unchanged",
            optionsAr = "تنخفض (ماص للحرارة)|تغلي بشدة|تتجمد|تبقى ثابتة",
            correctAnswer = "0",
            explanationEn = "The reaction absorbs thermal energy from the solution, making it endothermic.",
            explanationAr = "يمتص التفاعل حرارة من المحلول مما يخفض درجة الحرارة (ماص للحرارة)."
        ),
        QuizQuestionEntity(
            id = "q_tf_2",
            unitId = "unit_4",
            questionType = "TRUE_FALSE",
            questionEn = "True or False: Adding an acid to universal indicator lowers the pH below 7.",
            questionAr = "صح أم خطأ: إضافة حمض إلى الكاشف العام يخفض قيمة pH تحت 7.",
            optionsEn = "True|False",
            optionsAr = "صح|خطأ",
            correctAnswer = "0",
            explanationEn = "True — acids release H⁺ ions, producing pH values below 7.",
            explanationAr = "صح — الأحماض تزيد أيونات الهيدروجين فتصبح قيمة pH أقل من 7."
        ),
        QuizQuestionEntity(
            id = "q_short_2",
            unitId = "unit_3",
            questionType = "SHORT_ANSWER",
            questionEn = "Short Answer: What is the numerical pH value of pure neutral water at 25°C?",
            questionAr = "إجابة قصيرة: ما قيمة الرقم الهيدروجيني (pH) للماء النقي المتعادل؟",
            optionsEn = "",
            optionsAr = "",
            correctAnswer = "7|7.0",
            explanationEn = "Pure neutral water has equal H⁺ and OH⁻ concentrations, giving pH = 7.",
            explanationAr = "الماء النقي متعادل وقيمة الرقم الهيدروجيني له تساوي 7."
        )
    )

    val initialLabReport = LabReportEntity(
        title = "Endothermic Gas Evolution: Vinegar & Baking Soda",
        studentName = "Layla Al-Mansoor",
        gradeSection = "Grade 10 - Section A",
        dateText = "2026-12-03",
        unitName = "Unit 4: Acids, Bases & Salts",
        experimentName = "Acetic Acid + Sodium Bicarbonate Reaction",
        purpose = "To observe the reaction between vinegar (CH₃COOH) and baking soda (NaHCO₃), track pH shift, temperature drop, and CO₂ evolution.",
        materials = "• 100 mL white vinegar (5% CH₃COOH)\n• 10 g baking soda (NaHCO₃)\n• 250 mL Erlenmeyer flask, balloon, balance, thermometer, pH probe",
        safety = "Wear safety goggles; do not seal the flask rigidly; simulation does not replace real teacher supervision.",
        procedure = "1. Weigh 10 g baking soda on digital balance.\n2. Pour 100 mL vinegar into flask.\n3. Add baking soda and measure CO₂, temperature, and pH.",
        hypothesis = "CO₂ gas will inflate the balloon, pH will rise toward neutral, and temperature will drop.",
        observations = "Vigorous white foam formed immediately; balloon inflated; flask cooled down; pH rose from 2.5 to 6.4.",
        results = "CH₃COOH + NaHCO₃ → CH₃COONa + H₂O + CO₂↑. Temperature decreased by ~2.8 °C.",
        conclusion = "Hypothesis supported: acid-carbonate reaction released CO₂ gas and absorbed heat (endothermic).",
        analysisQuestions = "Q1: Why did the balloon inflate? CO₂ gas pressure expanded it.\nQ2: Why did temperature drop? Energy was absorbed during decomposition."
    )

    val initialVirtualLabs = listOf(
        VirtualLabProgressEntity(id = "vinegar_baking_soda", paramA = 100, paramB = 10),
        VirtualLabProgressEntity(id = "indicators_dissolving", paramA = 100, paramB = 0)
    )

    val initialStudents = listOf(
        StudentProfileEntity(name = "Layla Al-Mansoor", gradeSection = "Grade 10 - A", localNotes = "Strong lab precision", xpBonus = 40, isSelected = true),
        StudentProfileEntity(name = "Omar Al-Nuaimi", gradeSection = "Grade 10 - A", localNotes = "Active in stoichiometry", xpBonus = 20, isSelected = false),
        StudentProfileEntity(name = "Sara Al-Hashimi", gradeSection = "Grade 10 - B", localNotes = "Preparing indicator report", xpBonus = 30, isSelected = false)
    )

    val initialChatMessages = listOf(
        LocalChatMessageEntity(
            senderName = "Dr. Tariq Al-Hassan",
            senderRole = "TEACHER",
            messageText = "Welcome to Chemistry Universe! Try the Vinegar + Baking Soda simulation and submit your local lab report. | أهلاً بكم في عالم الكيمياء! جرّبوا محاكاة الخل والبيكربونات.",
            timestamp = System.currentTimeMillis() - 3600_000L
        ),
        LocalChatMessageEntity(
            senderName = "Layla Al-Mansoor",
            senderRole = "STUDENT",
            messageText = "I noticed the flask temperature dropped by 2.8°C during the reaction! Is that endothermic? | لاحظت انخفاض حرارة الدورق بمقدار 2.8 درجة، هل هذا تفاعل ماص للحرارة؟",
            timestamp = System.currentTimeMillis() - 1800_000L
        ),
        LocalChatMessageEntity(
            senderName = "Dr. Tariq Al-Hassan",
            senderRole = "TEACHER",
            messageText = "Yes, excellent observation! Thermal energy is absorbed as carbonic acid decomposes into water and CO₂. | نعم، ملاحظة ممتازة! التفاعل يمتص حرارة لتفكك حمض الكربونيك.",
            timestamp = System.currentTimeMillis() - 900_000L
        )
    )
}
