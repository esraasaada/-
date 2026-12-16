package com.example.domain.model

import com.example.data.local.QuizQuestionEntity

object ChemQuizBankUnit34 {
    val questions: List<QuizQuestionEntity> = listOf(
        // ==================== UNIT 3 (45 new + 10 existing = 55) ====================
        // --- u3_l1: Balancing Equations & the Mole (8 new) ---
        QuizQuestionEntity(
            id = "q_u3_l1_01", unitId = "unit_3", lessonId = "u3_l1",
            questionType = "EQUATION_BALANCE", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "Balance: __Mg(s) + __O₂(g) → __MgO(s)",
            questionAr = "زن المعادلة: __Mg + __O₂ → __MgO",
            optionsEn = "2, 1, 2|1, 1, 1|1, 2, 2|2, 2, 2",
            optionsAr = "2, 1, 2|1, 1, 1|1, 2, 2|2, 2, 2",
            correctAnswer = "0",
            explanationEn = "2 Mg + 1 O₂ → 2 MgO balances 2 Mg and 2 O atoms on both sides.",
            explanationAr = "2 Mg + 1 O₂ → 2 MgO توازن ذرتي مغنيسيوم وذرتي أكسجين في الطرفين."
        ),
        QuizQuestionEntity(
            id = "q_u3_l1_02", unitId = "unit_3", lessonId = "u3_l1",
            questionType = "MCQ", difficultyLevel = "EASY", dokLevel = "DOK1", visualAssetId = "vis_mole",
            questionEn = "Diagram [Mole Bridge]: How many particles are present in 1.0 mole of any substance?",
            questionAr = "المخطط [جسر المول]: كم عدد الجسيمات الموجودة في 1.0 مول من أي مادة؟",
            optionsEn = "6.022 × 10²³|3.011 × 10²³|12.0|22.4",
            optionsAr = "6.022 × 10²³|3.011 × 10²³|12.0|22.4",
            correctAnswer = "0",
            explanationEn = "Avogadro's constant N_A = 6.022 × 10²³ particles/mol.",
            explanationAr = "عدد أفوجادرو يساوي 6.022 × 10²³ جسيماً في المول الواحد."
        ),
        QuizQuestionEntity(
            id = "q_u3_l1_03", unitId = "unit_3", lessonId = "u3_l1",
            questionType = "TRUE_FALSE", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "True or False: To balance a chemical equation, you may change formula subscripts like changing H₂O into H₂O₂.",
            questionAr = "صح أم خطأ: يجوز تغيير الأرقام السفلى داخل الصيغة (مثل تحويل H₂O إلى H₂O₂) لوزن المعادلة.",
            optionsEn = "True|False", optionsAr = "صح|خطأ", correctAnswer = "1",
            explanationEn = "False — changing subscripts alters the chemical substance itself; only change coefficients in front.",
            explanationAr = "خطأ — تغيير الأرقام السفلى يغير هوية المادة؛ نغير المعاملات أمام الصيغ فقط."
        ),
        QuizQuestionEntity(
            id = "q_u3_l1_04", unitId = "unit_3", lessonId = "u3_l1",
            questionType = "EQUATION_BALANCE", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Balance: __Al(s) + __O₂(g) → __Al₂O₃(s)",
            questionAr = "زن المعادلة: __Al + __O₂ → __Al₂O₃",
            optionsEn = "4, 3, 2|2, 3, 1|2, 1, 2|4, 2, 2",
            optionsAr = "4, 3, 2|2, 3, 1|2, 1, 2|4, 2, 2",
            correctAnswer = "0",
            explanationEn = "LCM of 2 and 3 oxygen atoms is 6 → 4 Al + 3 O₂ → 2 Al₂O₃.",
            explanationAr = "بتوحيد الأكسجين إلى 6 ذرات تصبح المعادلة: 4 Al + 3 O₂ → 2 Al₂O₃."
        ),
        QuizQuestionEntity(
            id = "q_u3_l1_05", unitId = "unit_3", lessonId = "u3_l1",
            questionType = "STOICHIOMETRY", difficultyLevel = "MEDIUM", dokLevel = "DOK2", visualAssetId = "vis_mole",
            questionEn = "How many Helium atoms are contained inside a balloon holding 0.50 mol of He?",
            questionAr = "كم عدد ذرات الهيليوم داخل بالون يحتوي على 0.50 مول من He؟",
            optionsEn = "3.011 × 10²³ atoms|6.022 × 10²³ atoms|1.204 × 10²⁴ atoms|1.5 × 10²³ atoms",
            optionsAr = "3.011 × 10²³ ذرة|6.022 × 10²³ ذرة|1.204 × 10²⁴ ذرة|1.5 × 10²³ ذرة",
            correctAnswer = "0",
            explanationEn = "0.50 × 6.022×10²³ = 3.011 × 10²³ atoms.",
            explanationAr = "0.50 × 6.022×10²³ = 3.011 × 10²³ ذرة."
        ),
        QuizQuestionEntity(
            id = "q_u3_l1_06", unitId = "unit_3", lessonId = "u3_l1",
            questionType = "FILL_BLANK", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "Fill the blank: Antoine Lavoisier stated the Law of Conservation of ______, meaning total mass stays constant in a closed reaction.",
            questionAr = "أكمل الفراغ: ينص قانون حفظ ______ للافوازييه على بقاء مجموع كتل المتفاعلات مساوياً لمجموع كتل النواتج.",
            optionsEn = "", optionsAr = "", correctAnswer = "mass|Mass|matter|الكتلة|كتلة|المادة",
            explanationEn = "Matter is neither created nor destroyed in ordinary chemical reactions.",
            explanationAr = "المادة لا تفنى ولا تستحدث في التفاعلات الكيميائية (قانون حفظ الكتلة)."
        ),
        QuizQuestionEntity(
            id = "q_u3_l1_07", unitId = "unit_3", lessonId = "u3_l1",
            questionType = "EQUATION_BALANCE", difficultyLevel = "HARD", dokLevel = "DOK3",
            questionEn = "Balance propane combustion: __C₃H₈ + __O₂ → __CO₂ + __H₂O (What coefficient sits in front of O₂?)",
            questionAr = "زن معادلة احتراق البروبان: __C₃H₈ + __O₂ → __CO₂ + __H₂O (ما معامل الأكسجين O₂؟)",
            optionsEn = "3|4|5|7",
            optionsAr = "3|4|5|7",
            correctAnswer = "2",
            explanationEn = "1 C₃H₈ + 5 O₂ → 3 CO₂ + 4 H₂O requires (3×2) + 4 = 10 O atoms → 5 O₂.",
            explanationAr = "3 CO₂ + 4 H₂O تحتاج 10 ذرات أكسجين، لذا نضع المعامل 5 أمام O₂."
        ),
        QuizQuestionEntity(
            id = "q_u3_l1_08", unitId = "unit_3", lessonId = "u3_l1",
            questionType = "MCQ", difficultyLevel = "HARD", dokLevel = "DOK3",
            questionEn = "A student burns 2.4 g of Mg strip in an open crucible and weighs 4.0 g of MgO ash afterward. Why did mass increase?",
            questionAr = "أحرق طالب 2.4 جم من المغنيسيوم في بوتقة مفتوحة فحصل على 4.0 جم من رماد MgO. لماذا زادت الكتلة؟",
            optionsEn = "1.6 g of Oxygen gas from the air chemically combined with Magnesium|Atoms were created out of nothing|The balance was upside down|Magnesium evaporated",
            optionsAr = "اتحدت 1.6 جم من غاز أكسجين الهواء كيميائياً مع المغنيسيوم|تولدت ذرات من العدم|الميزان معطل|تبخر المغنيسيوم",
            correctAnswer = "0",
            explanationEn = "Total mass is conserved (2.4 g Mg + 1.6 g O₂ = 4.0 g MgO); air oxygen wasn't weighed before reaction.",
            explanationAr = "الكتلة محفوظة لأن المغنيسيوم تفاعل مع 1.6 جم من أكسجين الهواء لإنتاج 4.0 جم MgO."
        ),

        // --- u3_l2: Types of Chemical Reactions (9 new) ---
        QuizQuestionEntity(
            id = "q_u3_l2_01", unitId = "unit_3", lessonId = "u3_l2",
            questionType = "MCQ", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "Classify the reaction: 2H₂O₂(aq) → 2H₂O(l) + O₂(g)",
            questionAr = "صنّف نوع التفاعل: 2H₂O₂ → 2H₂O + O₂",
            optionsEn = "Decomposition|Synthesis|Single Replacement|Combustion",
            optionsAr = "تفكك (انحلال)|اتحاد|إحلال بسيط|احتراق",
            correctAnswer = "0",
            explanationEn = "One compound breaks down into two simpler products (AB → A + B).",
            explanationAr = "يتفكك مركب واحد إلى مادتين أبسط (تفاعل تفكك)."
        ),
        QuizQuestionEntity(
            id = "q_u3_l2_02", unitId = "unit_3", lessonId = "u3_l2",
            questionType = "MCQ", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "Complete combustion of a hydrocarbon fuel (like CH₄) in excess O₂ produces:",
            questionAr = "ينتج عن الاحتراق الكامل لأي هيدروكربون (مثل الميثان CH₄) بوجود وفرة من O₂:",
            optionsEn = "CO₂ and H₂O|Pure Carbon and NaCl|H₂ and O₂|NH₃ and CH₄",
            optionsAr = "CO₂ و H₂O|كربون وملح|هيدروجين وأكسجين|أمونيا وميثان",
            correctAnswer = "0",
            explanationEn = "Hydrocarbon combustion yields Carbon Dioxide and Water Vapor while releasing heat.",
            explanationAr = "احتراق المركبات الهيدروكربونية ينتج ثاني أكسيد الكربون وبخار الماء وطاقة."
        ),
        QuizQuestionEntity(
            id = "q_u3_l2_03", unitId = "unit_3", lessonId = "u3_l2",
            questionType = "MATCHING", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Match templates: [1] A+B→AB  [2] AB→A+B  [3] A+BC→AC+B  [4] AB+CD→AD+CB",
            questionAr = "طابق الأنماط: [1] A+B→AB  [2] AB→A+B  [3] A+BC→AC+B  [4] AB+CD→AD+CB",
            optionsEn = "1-Synthesis, 2-Decomposition, 3-Single Rep, 4-Double Rep|1-Decomp, 2-Synth, 3-Double, 4-Single|1-Combustion, 2-Synth, 3-Single, 4-Decomp|1-Double, 2-Single, 3-Synth, 4-Decomp",
            optionsAr = "1-اتحاد، 2-تفكك، 3-إحلال بسيط، 4-إحلال مزدوج|1-تفكك، 2-اتحاد، 3-مزدوج، 4-بسيط|1-احتراق، 2-اتحاد، 3-بسيط، 4-تفكك|1-مزدوج، 2-بسيط، 3-اتحاد، 4-تفكك",
            correctAnswer = "0",
            explanationEn = "Standard classification templates for Synthesis, Decomposition, Single & Double Replacement.",
            explanationAr = "اتحاد ثم تفكك ثم إحلال بسيط ثم إحلال مزدوج."
        ),
        QuizQuestionEntity(
            id = "q_u3_l2_04", unitId = "unit_3", lessonId = "u3_l2",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Which metal CANNOT displace Hydrogen gas from dilute HCl(aq) because it sits below H on the activity series?",
            questionAr = "أي فلز لا يستطيع إزاحة الهيدروجين من حمض HCl المخفف لوقوعه أسفل الهيدروجين في سلسلة النشاط؟",
            optionsEn = "Copper (Cu)|Magnesium (Mg)|Zinc (Zn)|Iron (Fe)",
            optionsAr = "النحاس (Cu)|المغنيسيوم (Mg)|الخارصين (Zn)|الحديد (Fe)",
            correctAnswer = "0",
            explanationEn = "Coinage metals Cu, Ag, and Au are less active than H₂ and do not fizz in dilute HCl.",
            explanationAr = "النحاس والفضة والذهب أقل نشاطاً من الهيدروجين فلا تتفاعل مع حمض الهيدروكلوريك المخفف."
        ),
        QuizQuestionEntity(
            id = "q_u3_l2_05", unitId = "unit_3", lessonId = "u3_l2",
            questionType = "TRUE_FALSE", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "True or False: 2Na(s) + Cl₂(g) → 2NaCl(s) is an example of a Synthesis (Combination) reaction.",
            questionAr = "صح أم خطأ: التفاعل 2Na + Cl₂ → 2NaCl يُعد مثالاً على تفاعل الاتحاد (التكوين).",
            optionsEn = "True|False", optionsAr = "صح|خطأ", correctAnswer = "0",
            explanationEn = "Two elements combine to form a single ionic compound.",
            explanationAr = "يتحد عنصران لتكوين مركب واحد فقط."
        ),
        QuizQuestionEntity(
            id = "q_u3_l2_06", unitId = "unit_3", lessonId = "u3_l2",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Predict the products when Magnesium ribbon burns in Oxygen: Mg(s) + O₂(g) → ?",
            questionAr = "توقع ناتج احتراق شريط المغنيسيوم في الأكسجين: Mg + O₂ → ?",
            optionsEn = "Magnesium Oxide (MgO)|Magnesium Dioxide (MgO₂)|Mg₂O|MgH₂",
            optionsAr = "أكسيد المغنيسيوم (MgO)|MgO₂|Mg₂O|MgH₂",
            correctAnswer = "0",
            explanationEn = "Mg²⁺ and O²⁻ combine 1:1 to form white solid ash MgO.",
            explanationAr = "يتحد أيون Mg²⁺ مع O²⁻ بنسبة 1:1 مكوناً مسحوق MgO الأبيض."
        ),
        QuizQuestionEntity(
            id = "q_u3_l2_07", unitId = "unit_3", lessonId = "u3_l2",
            questionType = "MCQ", difficultyLevel = "HARD", dokLevel = "DOK3",
            questionEn = "Given Metal Activity Series: Mg > Zn > Fe > Cu > Ag. Which single replacement will proceed spontaneously?",
            questionAr = "حسب سلسلة النشاط Mg > Zn > Fe > Cu > Ag، أي تفاعل إحلال يحدث تلقائياً؟",
            optionsEn = "Fe(s) + CuSO₄(aq)|Cu(s) + ZnSO₄(aq)|Ag(s) + FeCl₂(aq)|Zn(s) + MgCl₂(aq)",
            optionsAr = "Fe + CuSO₄|Cu + ZnSO₄|Ag + FeCl₂|Zn + MgCl₂",
            correctAnswer = "0",
            explanationEn = "Iron is more reactive than Copper (Fe > Cu), so Fe displaces Cu²⁺ forming FeSO₄ + Cu.",
            explanationAr = "الحديد أنشط من النحاس لذا يحل محله، بينما في الخيارات الأخرى الفلز المضاف أضعف."
        ),
        QuizQuestionEntity(
            id = "q_u3_l2_08", unitId = "unit_3", lessonId = "u3_l2",
            questionType = "FILL_BLANK", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Fill the blank: Heating limestone CaCO₃(s) → CaO(s) + CO₂(g) is thermal ______.",
            questionAr = "أكمل الفراغ: تحلل الحجر الجيري بالتسخين CaCO₃ → CaO + CO₂ يسمى ______ حرارياً.",
            optionsEn = "", optionsAr = "", correctAnswer = "decomposition|Decomposition|تفكك|تفككاً|انحلال",
            explanationEn = "Breaking one compound down using heat is thermal decomposition.",
            explanationAr = "يُعرف بتفاعل التفكك أو الانحلال الحراري."
        ),
        QuizQuestionEntity(
            id = "q_u3_l2_09", unitId = "unit_3", lessonId = "u3_l2",
            questionType = "MCQ", difficultyLevel = "HARD", dokLevel = "DOK3",
            questionEn = "If Halogens decrease in reactivity down Group 17 (F₂ > Cl₂ > Br₂ > I₂), what happens when Cl₂ gas bubbles into NaBr(aq)?",
            questionAr = "بما أن نشاط الهالوجينات يتناقص للأسفل (F₂ > Cl₂ > Br₂ > I₂)، ماذا يحدث عند تمرير Cl₂ في محلول NaBr؟",
            optionsEn = "Orange-brown Bromine (Br₂) is displaced: Cl₂ + 2NaBr → 2NaCl + Br₂|Nothing happens|Metallic Sodium precipitates|Iodine gas forms",
            optionsAr = "يحل الكلور محل البروم ويتلون المحلول بالبني البرتقالي (Br₂)|لا يحدث شيء|يترسب الصوديوم|يتصاعد اليود",
            correctAnswer = "0",
            explanationEn = "More reactive Chlorine oxidizes Br⁻ anions into free Bromine.",
            explanationAr = "الكلور أنشط من البروم فيطرده من أملاحه مكوناً Br₂."
        ),

        // --- u3_l3: Molar Mass & Stoichiometry Calculations (9 new) ---
        QuizQuestionEntity(
            id = "q_u3_l3_01", unitId = "unit_3", lessonId = "u3_l3",
            questionType = "STOICHIOMETRY", difficultyLevel = "EASY", dokLevel = "DOK1", visualAssetId = "vis_mole",
            questionEn = "Calculate the Molar Mass of Sulfuric Acid H₂SO₄ (H = 1.0, S = 32.1, O = 16.0):",
            questionAr = "احسب الكتلة المولية لحمض الكبريتيك H₂SO₄ (H=1.0, S=32.1, O=16.0):",
            optionsEn = "49.1 g/mol|82.1 g/mol|98.1 g/mol|114.1 g/mol",
            optionsAr = "49.1 جم/مول|82.1 جم/مول|98.1 جم/مول|114.1 جم/مول",
            correctAnswer = "2",
            explanationEn = "2(1.0) + 32.1 + 4(16.0) = 2.0 + 32.1 + 64.0 = 98.1 g/mol.",
            explanationAr = "2 + 32.1 + 64 = 98.1 جم/مول."
        ),
        QuizQuestionEntity(
            id = "q_u3_l3_02", unitId = "unit_3", lessonId = "u3_l3",
            questionType = "STOICHIOMETRY", difficultyLevel = "MEDIUM", dokLevel = "DOK2", visualAssetId = "vis_mole",
            questionEn = "How many grams are in 2.50 moles of Sodium Hydroxide NaOH (M = 40.0 g/mol)?",
            questionAr = "كم جراماً في 2.50 مول من هيدروكسيد الصوديوم NaOH (الكتلة المولية 40.0 جم/مول)؟",
            optionsEn = "16.0 g|40.0 g|80.0 g|100.0 g",
            optionsAr = "16.0 جم|40.0 جم|80.0 جم|100.0 جم",
            correctAnswer = "3",
            explanationEn = "m = n × M = 2.50 × 40.0 = 100.0 g.",
            explanationAr = "m = n × M = 2.50 × 40.0 = 100.0 جم."
        ),
        QuizQuestionEntity(
            id = "q_u3_l3_03", unitId = "unit_3", lessonId = "u3_l3",
            questionType = "SHORT_ANSWER", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "Find the number of moles in 58.5 g of NaCl (M = 58.5 g/mol).",
            questionAr = "احسب عدد المولات في 58.5 جم من ملح NaCl (M = 58.5 جم/مول).",
            optionsEn = "", optionsAr = "", correctAnswer = "1|1.0|1.00",
            explanationEn = "n = 58.5 / 58.5 = 1.0 mol.",
            explanationAr = "n = 58.5 / 58.5 = 1.0 مول."
        ),
        QuizQuestionEntity(
            id = "q_u3_l3_04", unitId = "unit_3", lessonId = "u3_l3",
            questionType = "STOICHIOMETRY", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "In 2KClO₃ → 2KCl + 3O₂, if 4.0 mol of KClO₃ decomposes completely, how many moles of O₂ form?",
            questionAr = "في التفاعل 2KClO₃ → 2KCl + 3O₂، عند تفكك 4.0 مول من KClO₃، كم مولاً من O₂ ينتج؟",
            optionsEn = "2.0 mol|3.0 mol|4.0 mol|6.0 mol",
            optionsAr = "2.0 مول|3.0 مول|4.0 مول|6.0 مول",
            correctAnswer = "3",
            explanationEn = "Mole ratio O₂ : KClO₃ = 3 : 2 → 4.0 × (3 / 2) = 6.0 mol O₂.",
            explanationAr = "النسبة 3:2 ← 4.0 × (3/2) = 6.0 مول O₂."
        ),
        QuizQuestionEntity(
            id = "q_u3_l3_05", unitId = "unit_3", lessonId = "u3_l3",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Calculate the Molar Mass of hydrated Copper(II) Sulfate CuSO₄·5H₂O (Cu=63.5, S=32.1, O=16, H=1):",
            questionAr = "احسب الكتلة المولية لكبريتات النحاس المائية CuSO₄·5H₂O (CuSO₄=159.6, H₂O=18.0):",
            optionsEn = "159.6 g/mol|177.6 g/mol|249.6 g/mol|319.2 g/mol",
            optionsAr = "159.6 جم/مول|177.6 جم/مول|249.6 جم/مول|319.2 جم/مول",
            correctAnswer = "2",
            explanationEn = "159.6 (CuSO₄) + 5 × 18.0 (H₂O) = 159.6 + 90.0 = 249.6 g/mol.",
            explanationAr = "159.6 + (5 × 18.0) = 249.6 جم/مول."
        ),
        QuizQuestionEntity(
            id = "q_u3_l3_06", unitId = "unit_3", lessonId = "u3_l3",
            questionType = "STOICHIOMETRY", difficultyLevel = "HARD", dokLevel = "DOK3", visualAssetId = "vis_mole",
            questionEn = "In 2Mg + O₂ → 2MgO, what mass of MgO (M = 40.3 g/mol) is produced by burning 12.15 g Mg (M = 24.3 g/mol)?",
            questionAr = "في 2Mg + O₂ → 2MgO، ما كتلة MgO (M=40.3) الناتجة عن حرق 12.15 جم Mg (M=24.3)؟",
            optionsEn = "12.15 g|20.15 g|40.3 g|80.6 g",
            optionsAr = "12.15 جم|20.15 جم|40.3 جم|80.6 جم",
            correctAnswer = "1",
            explanationEn = "n(Mg) = 12.15/24.3 = 0.50 mol → 1:1 ratio gives 0.50 mol MgO → 0.50 × 40.3 = 20.15 g.",
            explanationAr = "مولات Mg = 0.50 مول، وتنتج 0.50 مول MgO وكتلتها = 0.50 × 40.3 = 20.15 جم."
        ),
        QuizQuestionEntity(
            id = "q_u3_l3_07", unitId = "unit_3", lessonId = "u3_l3",
            questionType = "TRUE_FALSE", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "True or False: Equal numbers of moles of CO₂ and H₂ have the exact same mass in grams.",
            questionAr = "صح أم خطأ: المول الواحد من CO₂ يمتلك الكتلة الجرامية نفسها للمول الواحد من H₂.",
            optionsEn = "True|False", optionsAr = "صح|خطأ", correctAnswer = "1",
            explanationEn = "False! Equal moles hold equal particle counts (6.022×10²³), NOT equal masses (44 g vs 2 g).",
            explanationAr = "خطأ! تتساوى المولات في عدد الجسيمات لا الكتلة (44 جم لـ CO₂ مقابل 2 جم لـ H₂)."
        ),
        QuizQuestionEntity(
            id = "q_u3_l3_08", unitId = "unit_3", lessonId = "u3_l3",
            questionType = "FILL_BLANK", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "Fill the blank: To convert mass in grams into moles, divide mass by ______ mass.",
            questionAr = "أكمل الفراغ: للتحويل من الكتلة بالجرام إلى عدد المولات نقسم الكتلة على الكتلة ______.",
            optionsEn = "", optionsAr = "", correctAnswer = "molar|Molar|المولية|مولية",
            explanationEn = "n = m / M uses Molar Mass (g/mol).",
            explanationAr = "n = m / M حيث M هي الكتلة المولية."
        ),
        QuizQuestionEntity(
            id = "q_u3_l3_09", unitId = "unit_3", lessonId = "u3_l3",
            questionType = "STOICHIOMETRY", difficultyLevel = "HARD", dokLevel = "DOK3",
            questionEn = "Find percent composition by mass of Oxygen in Water H₂O (H = 1.0, O = 16.0):",
            questionAr = "احسب النسبة المئوية الكتلية للأكسجين في جزيء الماء H₂O (H=1.0, O=16.0):",
            optionsEn = "11.1%|33.3%|50.0%|88.9%",
            optionsAr = "11.1%|33.3%|50.0%|88.9%",
            correctAnswer = "3",
            explanationEn = "%O = (16.0 / 18.0) × 100% = 88.9%.",
            explanationAr = "%O = (16.0 / 18.0) × 100% = 88.9%."
        ),

        // --- u3_l4: Physical vs. Chemical Changes & Precipitation (10 new) ---
        QuizQuestionEntity(
            id = "q_u3_l4_01", unitId = "unit_3", lessonId = "u3_l4",
            questionType = "MCQ", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "Which process is strictly a PHYSICAL change?",
            questionAr = "أي عملية تعد تغيراً فيزيائياً بحتاً لا ينتج مادة جديدة؟",
            optionsEn = "Boiling saltwater to recover steam and salt crystals|Rusting of an iron nail|Burning magnesium ribbon|Baking bread dough",
            optionsAr = "تبخير الماء المالح وفصل بلورات الملح|صدأ مسمار حديدي|احتراق شريط مغنيسيوم|خبز العجين",
            correctAnswer = "0",
            explanationEn = "Evaporation only separates solvent H₂O vapor from solid NaCl without breaking covalent/ionic identity.",
            explanationAr = "التبخير يغير الحالة الفيزيائية للماء فقط دون تغيير التركيب الكيميائي."
        ),
        QuizQuestionEntity(
            id = "q_u3_l4_02", unitId = "unit_3", lessonId = "u3_l4",
            questionType = "MCQ", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "In double replacement CuSO₄(aq) + 2NaOH(aq) → Cu(OH)₂(s)↓ + Na₂SO₄(aq), what color is the Cu(OH)₂ precipitate?",
            questionAr = "في تفاعل CuSO₄ + 2NaOH → Cu(OH)₂↓ + Na₂SO₄، ما لون راسب هيدروكسيد النحاس؟",
            optionsEn = "Sky / Royal Blue|Bright Yellow|Charcoal Black|Colorless gas",
            optionsAr = "أزرق سماوي|أصفر فاقع|أسود فحمي|غاز عديم اللون",
            correctAnswer = "0",
            explanationEn = "Copper(II) hydroxide forms a distinct gelatinous blue precipitate.",
            explanationAr = "يتكون راسب أزرق مميز من هيدروكسيد النحاس الثنائي Cu(OH)₂."
        ),
        QuizQuestionEntity(
            id = "q_u3_l4_03", unitId = "unit_3", lessonId = "u3_l4",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Identify the SPECTATOR ions in: Pb(NO₃)₂(aq) + 2KI(aq) → PbI₂(s)↓ + 2KNO₃(aq)",
            questionAr = "حدد الأيونات المتفرجة في التفاعل: Pb(NO₃)₂(aq) + 2KI(aq) → PbI₂(s)↓ + 2KNO₃(aq)",
            optionsEn = "K⁺(aq) and NO₃⁻(aq)|Pb²⁺ and I⁻|PbI₂(s) only|H⁺ and OH⁻",
            optionsAr = "K⁺ و NO₃⁻|Pb²⁺ و I⁻|PbI₂ فقط|H⁺ و OH⁻",
            correctAnswer = "0",
            explanationEn = "Spectator ions stay dissolved unchanged on both sides while Pb²⁺ + 2I⁻ form solid PbI₂.",
            explanationAr = "تبقى أيونات البوتاسيوم والنترات ذائبة دون تغير في الطرفين، فهي الأيونات المتفرجة."
        ),
        QuizQuestionEntity(
            id = "q_u3_l4_04", unitId = "unit_3", lessonId = "u3_l4",
            questionType = "TRUE_FALSE", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "True or False: Dissolving table salt in pure water is a reversible physical change.",
            questionAr = "صح أم خطأ: ذوبان ملح الطعام في الماء تغير فيزيائي يمكن عكسه بالتبخير.",
            optionsEn = "True|False", optionsAr = "صح|خطأ", correctAnswer = "0",
            explanationEn = "Evaporating water leaves solid NaCl unchanged.",
            explanationAr = "بتبخير الماء نستعيد بلورات NaCl كما كانت دون تكون مادة جديدة."
        ),
        QuizQuestionEntity(
            id = "q_u3_l4_05", unitId = "unit_3", lessonId = "u3_l4",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Write the Net Ionic Equation for BaCl₂(aq) + Na₂SO₄(aq) → BaSO₄(s)↓ + 2NaCl(aq):",
            questionAr = "ما المعادلة الأيونية الصافية لتفاعل ترسيب كبريتات الباريوم BaSO₄؟",
            optionsEn = "Ba²⁺(aq) + SO₄²⁻(aq) → BaSO₄(s)↓|Na⁺(aq) + Cl⁻(aq) → NaCl(aq)|BaCl₂ → Ba + Cl₂|2Na⁺ + SO₄²⁻ → Na₂SO₄",
            optionsAr = "Ba²⁺(aq) + SO₄²⁻(aq) → BaSO₄(s)↓|Na⁺ + Cl⁻ → NaCl|BaCl₂ → Ba + Cl₂|2Na⁺ + SO₄²⁻ → Na₂SO₄",
            correctAnswer = "0",
            explanationEn = "Cancelling spectator Na⁺ and Cl⁻ leaves Ba²⁺ + SO₄²⁻ forming white insoluble BaSO₄.",
            explanationAr = "بحذف الأيونات المتفرجة Na⁺ و Cl⁻ تتبقى أيونات الراسب فقط."
        ),
        QuizQuestionEntity(
            id = "q_u3_l4_06", unitId = "unit_3", lessonId = "u3_l4",
            questionType = "FILL_BLANK", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "Fill the blank: An insoluble solid that settles out when two aqueous solutions mix is called a ______.",
            questionAr = "أكمل الفراغ: المادة الصلبة غير الذائبة التي تتكون عند خلط محلولين مائيين تسمى ______.",
            optionsEn = "", optionsAr = "", correctAnswer = "precipitate|Precipitate|راسب|الراسب|راسباً",
            explanationEn = "Insoluble ionic solids formed during double replacement are precipitates.",
            explanationAr = "يُعرف الصلب المتكون في المحلول بالراسب."
        ),
        QuizQuestionEntity(
            id = "q_u3_l4_07", unitId = "unit_3", lessonId = "u3_l4",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Which color characterizes Lead(II) Iodide (PbI₂) precipitate formed in Virtual Lab #6?",
            questionAr = "ما اللون المميز لراسب يوديد الرصاص PbI₂ في تجربة الرواسب؟",
            optionsEn = "Golden Yellow|Royal Blue|Bright White|Deep Violet",
            optionsAr = "أصفر ذهبي ساطع|أزرق غامق|أبيض ثلجي|بنفسجي",
            correctAnswer = "0",
            explanationEn = "PbI₂ forms shimmering golden-yellow crystals.",
            explanationAr = "يتكون يوديد الرصاص على شكل راسب أصفر ذهبي لامع."
        ),
        QuizQuestionEntity(
            id = "q_u3_l4_08", unitId = "unit_3", lessonId = "u3_l4",
            questionType = "MCQ", difficultyLevel = "HARD", dokLevel = "DOK3",
            questionEn = "Mixing KCl(aq) and NaNO₃(aq) gives all soluble ions (K⁺, Cl⁻, Na⁺, NO₃⁻). What happens?",
            questionAr = "عند خلط محلول KCl مع محلول NaNO₃ تبقى جميع الأيونات ذائبة في الماء. ما النتيجة؟",
            optionsEn = "No Reaction (no precipitate, gas, or liquid water forms)|Black solid explodes|pH drops to -5|Water freezes",
            optionsAr = "لا يحدث تفاعل حقيقي (جميعها أيونات متفرجة ذائبة)|ينفجر راسب أسود|تهبط pH إلى -5|يتجمد الماء",
            correctAnswer = "0",
            explanationEn = "Without forming an insoluble solid, gas, or weak electrolyte like water, all ions remain spectators.",
            explanationAr = "إذا لم يتكون راسب أو غاز أو ماء فتبقى جميع الأيونات متفرجة ولا يوجد تفاعل صافٍ."
        ),
        QuizQuestionEntity(
            id = "q_u3_l4_09", unitId = "unit_3", lessonId = "u3_l4",
            questionType = "MATCHING", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Match precipitates to colors: [1] AgCl  [2] PbI₂  [3] Cu(OH)₂",
            questionAr = "طابق كل راسب بلونه: [1] AgCl  [2] PbI₂  [3] Cu(OH)₂",
            optionsEn = "1-White, 2-Yellow, 3-Blue|1-Yellow, 2-Blue, 3-White|1-Blue, 2-White, 3-Yellow|1-Red, 2-Black, 3-Green",
            optionsAr = "1-أبيض، 2-أصفر، 3-أزرق|1-أصفر، 2-أزرق، 3-أبيض|1-أزرق، 2-أبيض، 3-أصفر|1-أحمر، 2-أسود، 3-أخضر",
            correctAnswer = "0",
            explanationEn = "AgCl is white, PbI₂ is golden yellow, and Cu(OH)₂ is sky blue.",
            explanationAr = "AgCl أبيض، PbI₂ أصفر، وCu(OH)₂ أزرق."
        ),
        QuizQuestionEntity(
            id = "q_u3_l4_10", unitId = "unit_3", lessonId = "u3_l4",
            questionType = "MCQ", difficultyLevel = "HARD", dokLevel = "DOK3",
            questionEn = "Why are ALL nitrate salts (e.g., KNO₃, NaNO₃, Pb(NO₃)₂) reliable reagents in precipitation labs?",
            questionAr = "لماذا تُعد أملاح النترات NO₃⁻ كواشف شائعة في تجارب الترسيب؟",
            optionsEn = "All common NO₃⁻ salts are 100% water-soluble, delivering clean free cations|Nitrate turns every solution solid|Nitrates make acids pH 14|Nitrates have zero molar mass",
            optionsAr = "لأن جميع أملاح النترات تذوب تماماً في الماء وتوفر أيونات حرة نقية|لأن النترات ترسب كل شيء|لأنها تجعل pH = 14|لأن كتلتها صفر",
            correctAnswer = "0",
            explanationEn = "Soluble nitrates guarantee clear aqueous solutions without unwanted side precipitates.",
            explanationAr = "تضمن ذوبانية النترات العالية الحصول على محاليل صافية قبل الخلط."
        ),

        // --- u3_l5: Limiting Reactant, Excess & Percent Yield (9 new) ---
        QuizQuestionEntity(
            id = "q_u3_l5_01", unitId = "unit_3", lessonId = "u3_l5",
            questionType = "MCQ", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "Which reagent stops a reaction once it is completely used up?",
            questionAr = "أي مادة توقف التفاعل الكيميائي بمجرد استهلاكها بالكامل؟",
            optionsEn = "Limiting Reactant|Excess Reactant|Catalyst|Spectator Ion",
            optionsAr = "المتفاعل المحدد|المادة الفائضة|العامل الحفاز|الأيون المتفرج",
            correctAnswer = "0",
            explanationEn = "The limiting reactant runs out first and fixes the maximum theoretical product yield.",
            explanationAr = "المتفاعل المحدد هو الذي ينفد أولاً ويحدد كمية الناتج الممكنة."
        ),
        QuizQuestionEntity(
            id = "q_u3_l5_02", unitId = "unit_3", lessonId = "u3_l5",
            questionType = "STOICHIOMETRY", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "In N₂ + 3H₂ → 2NH₃, you mix 2.0 mol N₂ with 3.0 mol H₂. Identify the limiting reactant and moles of NH₃ formed:",
            questionAr = "في N₂ + 3H₂ → 2NH₃، عند خلط 2.0 مول N₂ مع 3.0 مول H₂، ما المتفاعل المحدد وعدد مولات الأمونيا الناتجة؟",
            optionsEn = "H₂ is limiting; 2.0 mol NH₃ forms|N₂ is limiting; 4.0 mol NH₃ forms|H₂ is limiting; 6.0 mol NH₃ forms|Both run out together",
            optionsAr = "H₂ هو المحدد؛ وينتج 2.0 مول NH₃|N₂ هو المحدد؛ وينتج 4.0 مول|H₂ المحدد؛ وينتج 6.0 مول|ينفدان معاً",
            correctAnswer = "0",
            explanationEn = "2.0 mol N₂ requires 6.0 mol H₂, but only 3.0 mol H₂ is present → H₂ limits, yielding 3.0×(2/3) = 2.0 mol NH₃ (1.0 mol N₂ remains in excess).",
            explanationAr = "يحتاج 2 مول نيتروجين إلى 6 مول هيدروجين والمتوفر 3 فقط؛ إذن H₂ هو المحدد وينتج 2.0 مول NH₃."
        ),
        QuizQuestionEntity(
            id = "q_u3_l5_03", unitId = "unit_3", lessonId = "u3_l5",
            questionType = "SHORT_ANSWER", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "A synthesis should theoretically produce 50.0 g of product, and a student isolates 42.5 g. Calculate % Yield.",
            questionAr = "المردود النظري لتجربة هو 50.0 جم والمردود الفعلي الذي جمعه الطالب هو 42.5 جم. احسب النسبة المئوية للمردود (رقم فقط).",
            optionsEn = "", optionsAr = "", correctAnswer = "85|85%|85.0|85.0%",
            explanationEn = "% Yield = (42.5 / 50.0) × 100% = 85%.",
            explanationAr = "(42.5 / 50.0) × 100% = 85%."
        ),
        QuizQuestionEntity(
            id = "q_u3_l5_04", unitId = "unit_3", lessonId = "u3_l5",
            questionType = "TRUE_FALSE", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "True or False: In real laboratory experiments, Percent Yield is usually under 100% due to incomplete reactions or product loss during filtering.",
            questionAr = "صح أم خطأ: غالباً ما تكون النسبة المئوية للمردود الفعلي أقل من 100% بسبب فقدان جزء من المادة أو عدم اكتمال التفاعل.",
            optionsEn = "True|False", optionsAr = "صح|خطأ", correctAnswer = "0",
            explanationEn = "Transfer losses, side reactions, and equilibrium prevent 100% recovery in real labs.",
            explanationAr = "تؤدي خسائر الترشيح والتفاعلات الجانبية لانخفاض المردود الفعلي عن النظري."
        ),
        QuizQuestionEntity(
            id = "q_u3_l5_05", unitId = "unit_3", lessonId = "u3_l5",
            questionType = "MCQ", difficultyLevel = "HARD", dokLevel = "DOK3",
            questionEn = "In Mg + 2HCl → MgCl₂ + H₂, 1.2 mol Mg reacts with 1.6 mol HCl. How many moles of EXCESS Mg stay unreacted?",
            questionAr = "في Mg + 2HCl → MgCl₂ + H₂، تفاعل 1.2 مول Mg مع 1.6 مول HCl. كم مولاً من Mg يبقى فائضاً دون تفاعل؟",
            optionsEn = "0.4 mol Mg left over|0.8 mol Mg left over|0.0 mol left|1.2 mol left",
            optionsAr = "يتبقى 0.4 مول Mg فائضاً|يتبقى 0.8 مول|لا يتبقى شيء|يتبقى 1.2 مول",
            correctAnswer = "0",
            explanationEn = "1.6 mol HCl reacts with exactly 1.6 / 2 = 0.8 mol Mg. Excess Mg = 1.2 - 0.8 = 0.4 mol!",
            explanationAr = "يتفاعل 1.6 مول HCl مع 0.8 مول Mg فقط، ويتبقى 1.2 − 0.8 = 0.4 مول Mg فائضاً."
        ),
        QuizQuestionEntity(
            id = "q_u3_l5_06", unitId = "unit_3", lessonId = "u3_l5",
            questionType = "FILL_BLANK", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "Fill the blank: The maximum calculated mass of product predicted from stoichiometry is called the ______ yield.",
            questionAr = "أكمل الفراغ: أقصى كمية ناتج متوقعة حسابياً من المعادلة الموزونة تسمى المردود ______.",
            optionsEn = "", optionsAr = "", correctAnswer = "theoretical|Theoretical|النظري|نظري",
            explanationEn = "Theoretical yield is the math calculation; actual yield is measured on the balance.",
            explanationAr = "المردود النظري يُحسب من المعادلة قبل تنفيذ التجربة."
        ),
        QuizQuestionEntity(
            id = "q_u3_l5_07", unitId = "unit_3", lessonId = "u3_l5",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Why could a wet filter paper cause an apparent Percent Yield GREATER than 100%?",
            questionAr = "لماذا قد يبدو المردود المئوي أكبر من 100% إذا وزن الطالب الراسب قبل تجفيفه؟",
            optionsEn = "Unvaporized trapped water adds extra false mass to the weighed precipitate|The product multiplied by nuclear decay|Water turns into pure gold|The stoichiometry ratio doubled",
            optionsAr = "بقاء رطوبة الماء داخل الراسب يزيد الوزن الظاهري على الميزان|تكاثر الذرات|تحول الماء لذهب|تضاعف النسب المولية",
            correctAnswer = "0",
            explanationEn = "Extra trapped water inflates apparent mass until properly oven-dried.",
            explanationAr = "كتلة الماء العالق في الراسب غير المجفف تضخم قيمة الكتلة المقيسة خطأً."
        ),
        QuizQuestionEntity(
            id = "q_u3_l5_08", unitId = "unit_3", lessonId = "u3_l5",
            questionType = "STOICHIOMETRY", difficultyLevel = "HARD", dokLevel = "DOK3",
            questionEn = "If theoretical yield is 40.0 g and Percent Yield is 75%, how many grams of Actual Yield were collected?",
            questionAr = "إذا كان المردود النظري 40.0 جم وكانت نسبة المردود 75%، فكم جراماً تم جمعه فعلياً؟",
            optionsEn = "30.0 g|10.0 g|53.3 g|35.0 g",
            optionsAr = "30.0 جم|10.0 جم|53.3 جم|35.0 جم",
            correctAnswer = "0",
            explanationEn = "Actual = 0.75 × 40.0 = 30.0 g.",
            explanationAr = "المردود الفعلي = 0.75 × 40.0 = 30.0 جم."
        ),
        QuizQuestionEntity(
            id = "q_u3_l5_09", unitId = "unit_3", lessonId = "u3_l5",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "To make 1 cheese sandwich you need 2 bread slices + 1 cheese slice. With 10 bread slices and 8 cheese slices, how many sandwiches can you make and which runs out?",
            questionAr = "لصنع شطيرة نحتاج شريحتي خبز + شريحة جبن. إذا توفر 10 شرائح خبز و8 شرائح جبن، كم شطيرة تصنع وما المحدد؟",
            optionsEn = "5 sandwiches; Bread is limiting (3 cheese excess)|8 sandwiches; Cheese is limiting|10 sandwiches|2 sandwiches",
            optionsAr = "5 شطائر؛ الخبز هو المحدد (يتبقى 3 جبن)|8 شطائر؛ الجبن محدد|10 شطائر|شطيرتان",
            correctAnswer = "0",
            explanationEn = "10 slices of bread make only 10/2 = 5 sandwiches, leaving 3 extra cheese slices!",
            explanationAr = "10 شرائح خبز تكفي 5 شطائر فقط فينفد الخبز أولاً ويتبقى فائض من الجبن."
        ),

        // ==================== UNIT 4 (43 new + 12 existing = 55) ====================
        // --- u4_l1: Acids, Bases, Indicators & pH (7 new) ---
        QuizQuestionEntity(
            id = "q_u4_l1_01", unitId = "unit_4", lessonId = "u4_l1",
            questionType = "MCQ", difficultyLevel = "EASY", dokLevel = "DOK1", visualAssetId = "vis_ph",
            questionEn = "Diagram [pH Scale]: Classify household ammonia (pH 11.5) and lemon juice (pH 2.2):",
            questionAr = "المخطط [مقياس pH]: صنّف محلول الأمونيا (pH=11.5) وعصير الليمون (pH=2.2):",
            optionsEn = "Ammonia = Base, Lemon Juice = Acid|Ammonia = Acid, Lemon Juice = Base|Both Neutral|Both Strong Acids",
            optionsAr = "الأمونيا قاعدة والليمون حمض|الأمونيا حمض والليمون قاعدة|كلاهما متعادل|كلاهما حمض قوي",
            correctAnswer = "0",
            explanationEn = "pH < 7 is acidic; pH > 7 is basic (alkaline).",
            explanationAr = "أقل من 7 حمضي وأكبر من 7 قاعدي."
        ),
        QuizQuestionEntity(
            id = "q_u4_l1_02", unitId = "unit_4", lessonId = "u4_l1",
            questionType = "SHORT_ANSWER", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "A Nitric Acid solution has [H⁺] = 1.0 × 10⁻³ M. What is its pH value?",
            questionAr = "محلول حمض النيتريك تركيز الهيدروجين فيه [H⁺] = 1.0 × 10⁻³ M. احسب قيمة pH.",
            optionsEn = "", optionsAr = "", correctAnswer = "3|3.0",
            explanationEn = "pH = -log₁₀(10⁻³) = 3.0.",
            explanationAr = "pH = -log₁₀(10⁻³) = 3.0."
        ),
        QuizQuestionEntity(
            id = "q_u4_l1_03", unitId = "unit_4", lessonId = "u4_l1",
            questionType = "ORDERING", difficultyLevel = "MEDIUM", dokLevel = "DOK2", visualAssetId = "vis_ph",
            questionEn = "Order from MOST ACIDIC to MOST BASIC: (1) Milk pH 6.5  (2) Vinegar pH 2.5  (3) Soap pH 10.0  (4) Water pH 7.0",
            questionAr = "رتّب من الأكثر حمضية إلى الأكثر قاعدية: (1) حليب 6.5  (2) خل 2.5  (3) صابون 10.0  (4) ماء 7.0",
            optionsEn = "Vinegar < Milk < Water < Soap|Soap < Water < Milk < Vinegar|Vinegar < Water < Milk < Soap|Milk < Vinegar < Water < Soap",
            optionsAr = "خل < حليب < ماء < صابون|صابون < ماء < حليب < خل|خل < ماء < حليب < صابون|حليب < خل < ماء < صابون",
            correctAnswer = "0",
            explanationEn = "Lower pH means stronger acidity: 2.5 < 6.5 < 7.0 < 10.0.",
            explanationAr = "كلما قلت pH زادت الحموضة: 2.5 < 6.5 < 7.0 < 10.0."
        ),
        QuizQuestionEntity(
            id = "q_u4_l1_04", unitId = "unit_4", lessonId = "u4_l1",
            questionType = "MCQ", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "In Brønsted–Lowry theory, an ACID is defined as a substance that:",
            questionAr = "وفق نظرية برونستد–لوري، يُعرَّف الحمض بأنه المادة التي:",
            optionsEn = "Donates a proton (H⁺)|Accepts a proton (H⁺)|Releases only Na⁺|Prevents water from freezing",
            optionsAr = "تمنح بروتوناً (H⁺)|تستقبل بروتوناً|تطلق Na⁺ فقط|تمنع التجمد",
            correctAnswer = "0",
            explanationEn = "Acids are proton donors; bases are proton acceptors.",
            explanationAr = "الحمض مانح للبروتون H⁺ والقاعدة مستقبلة له."
        ),
        QuizQuestionEntity(
            id = "q_u4_l1_05", unitId = "unit_4", lessonId = "u4_l1",
            questionType = "TRUE_FALSE", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "True or False: Weak acids like Acetic Acid (vinegar) ionize only partially in water compared to strong HCl.",
            questionAr = "صح أم خطأ: الأحماض الضعيفة كحمض الأسيتيك (الخل) تتأين جزئياً فقط في الماء مقارنة بحمض HCl القوي.",
            optionsEn = "True|False", optionsAr = "صح|خطأ", correctAnswer = "0",
            explanationEn = "Strong acids ionize ~100%; weak acids reach an equilibrium with most molecules still intact.",
            explanationAr = "الحمض القوي يتأين كلياً أما الضعيف فيتأين جزئياً."
        ),
        QuizQuestionEntity(
            id = "q_u4_l1_06", unitId = "unit_4", lessonId = "u4_l1",
            questionType = "MATCHING", difficultyLevel = "MEDIUM", dokLevel = "DOK2", visualAssetId = "vis_ph",
            questionEn = "Match litmus paper color shifts: [1] Blue litmus in Acid  [2] Red litmus in Base",
            questionAr = "طابق تغير ورق عباد الشمس: [1] الأزرق في الحمض  [2] الأحمر في القاعدة",
            optionsEn = "1-Turns Red, 2-Turns Blue|1-Turns Blue, 2-Turns Red|1-Colorless, 2-Yellow|Both turn black",
            optionsAr = "1-يتحول للأحمر، 2-يتحول للأزرق|1-أزرق، 2-أحمر|1-عديم اللون، 2-أصفر|يتحولان للأسود",
            correctAnswer = "0",
            explanationEn = "Acids turn blue litmus red; Bases turn red litmus blue.",
            explanationAr = "الأحماض تحمّر ورقة عباد الشمس الزرقاء، والقواعد تزرّق الحمراء."
        ),
        QuizQuestionEntity(
            id = "q_u4_l1_07", unitId = "unit_4", lessonId = "u4_l1",
            questionType = "MCQ", difficultyLevel = "HARD", dokLevel = "DOK3",
            questionEn = "If [H⁺] = 1.0 × 10⁻¹¹ M in a Basic solution at 25°C, what are pOH and pH? (pH + pOH = 14)",
            questionAr = "إذا كان تركيز [H⁺] = 1.0 × 10⁻¹¹ M في محلول عند 25°م، فما قيمتا pH و pOH؟",
            optionsEn = "pH = 11.0, pOH = 3.0|pH = 3.0, pOH = 11.0|pH = 14.0, pOH = 0|pH = 7.0, pOH = 7.0",
            optionsAr = "pH = 11.0 و pOH = 3.0|pH = 3.0 و pOH = 11.0|pH = 14.0 و pOH = 0|pH = 7.0 و pOH = 7.0",
            correctAnswer = "0",
            explanationEn = "pH = -log(10⁻¹¹) = 11.0; pOH = 14 - 11 = 3.0.",
            explanationAr = "pH = 11.0 ومن العلاقة pH + pOH = 14 تكون pOH = 3.0."
        ),

        // --- u4_l2: Vinegar & Baking Soda Endothermic Reaction (10 new) ---
        QuizQuestionEntity(
            id = "q_u4_l2_01", unitId = "unit_4", lessonId = "u4_l2",
            questionType = "EQUATION_BALANCE", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "Identify the gas product: CH₃COOH(aq) + NaHCO₃(s) → CH₃COONa(aq) + H₂O(l) + ?",
            questionAr = "حدد الغاز المتصاعد في تفاعل الخل وبيكربونات الصوديوم: CH₃COOH + NaHCO₃ → CH₃COONa + H₂O + ?",
            optionsEn = "CO₂(g)|H₂(g)|O₂(g)|Cl₂(g)",
            optionsAr = "CO₂(g)|H₂(g)|O₂(g)|Cl₂(g)",
            correctAnswer = "0",
            explanationEn = "Carbonic acid H₂CO₃ immediately decomposes into H₂O and CO₂ gas bubbles.",
            explanationAr = "يتفكك حمض الكربونيك الوسيط فورياً إلى ماء وغاز ثاني أكسيد الكربون CO₂."
        ),
        QuizQuestionEntity(
            id = "q_u4_l2_02", unitId = "unit_4", lessonId = "u4_l2",
            questionType = "MCQ", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "How can you chemically confirm the gas collected inside the vinegar-baking-soda balloon is CO₂?",
            questionAr = "كيف تكشف مخبرياً أن الغاز المتصاعد في بالون الخل والبيكربونات هو غاز CO₂؟",
            optionsEn = "Bubble it through clear limewater Ca(OH)₂ — it turns milky/cloudy white|It explodes with a squeaky pop next to a flame|It rekindles a glowing wooden splint|It turns litmus bright green",
            optionsAr = "إمراره في ماء الجير الرائق Ca(OH)₂ فيتعكر باللون الأبيض|يفرقع مع لهب|يشعل شظية متوهجة|يحول عباد الشمس للأخضر",
            correctAnswer = "0",
            explanationEn = "CO₂ reacts with Ca(OH)₂ to precipitate white insoluble CaCO₃ cloudiness.",
            explanationAr = "يعكر CO₂ ماء الجير لتكوّن راسب أبيض من كربونات الكالسيوم CaCO₃."
        ),
        QuizQuestionEntity(
            id = "q_u4_l2_03", unitId = "unit_4", lessonId = "u4_l2",
            questionType = "TRUE_FALSE", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "True or False: In Virtual Lab #1, sealing a flask rigidly with a cork stopper while adding excess baking soda is unsafe because CO₂ pressure builds up.",
            questionAr = "صح أم خطأ: إغلاق الدورق بسدادة محكمة تماماً أثناء تفاعل الخل والبيكربونات خطر لتراكم ضغط غاز CO₂.",
            optionsEn = "True|False", optionsAr = "صح|خطأ", correctAnswer = "0",
            explanationEn = "Always use a flexible balloon or vented gas syringe so evolving CO₂ never shatters glassware.",
            explanationAr = "يجب استخدام بالون مرن أو محقن غازي لمنع ارتفاع الضغط داخل الزجاج."
        ),
        QuizQuestionEntity(
            id = "q_u4_l2_04", unitId = "unit_4", lessonId = "u4_l2",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Why does flask pH shift upward from ~2.5 toward ~6.4 when NaHCO₃ reacts with Vinegar?",
            questionAr = "لماذا ترتفع قيمة pH من ~2.5 نحو ~6.4 أثناء إضافة البيكربونات إلى الخل؟",
            optionsEn = "Basic bicarbonate neutralizes excess H⁺ ions into H₂O and CO₂ gas|Extra hydrochloric acid forms|Water disappears completely|Temperature freezes the probe",
            optionsAr = "تتعادل أيونات الحمض H⁺ مع البيكربونات فتقل الحموضة|يتكون حمض قوي|يتبخر الماء كله|يتجمد الحساس",
            correctAnswer = "0",
            explanationEn = "Neutralization consumes acetic acid H⁺ ions, moving pH closer to neutral 7.",
            explanationAr = "استهلاك الحمض بالتعادل يقلل تركيز H⁺ فترتفع قراءة pH."
        ),
        QuizQuestionEntity(
            id = "q_u4_l2_05", unitId = "unit_4", lessonId = "u4_l2",
            questionType = "FILL_BLANK", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "Fill the blank: Because the vinegar + baking soda solution cools by ~2–4 °C, the reaction is ______.",
            questionAr = "أكمل الفراغ: نظراً لانخفاض درجة حرارة المحلول أثناء تفاعل الخل والبيكربونات، يُعد التفاعل ______ للحرارة.",
            optionsEn = "", optionsAr = "", correctAnswer = "endothermic|Endothermic|ماص|ماصاً|ماص للحرارة",
            explanationEn = "Endothermic processes absorb thermal energy from the liquid surroundings.",
            explanationAr = "التفاعل الماص للحرارة يمتص الطاقة الحرارية من الوسط المحيط فتبرد القراءة."
        ),
        QuizQuestionEntity(
            id = "q_u4_l2_06", unitId = "unit_4", lessonId = "u4_l2",
            questionType = "STOICHIOMETRY", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "How many moles of Sodium Acetate CH₃COONa form when 0.25 mol NaHCO₃ reacts completely with excess vinegar?",
            questionAr = "كم مولاً من أسيتات الصوديوم ينتج عن تفاعل 0.25 مول NaHCO₃ تماماً مع وفرة من الخل؟",
            optionsEn = "0.25 mol|0.50 mol|1.00 mol|0.125 mol",
            optionsAr = "0.25 مول|0.50 مول|1.00 مول|0.125 مول",
            correctAnswer = "0",
            explanationEn = "1:1 stoichiometric ratio converts 0.25 mol NaHCO₃ into 0.25 mol CH₃COONa.",
            explanationAr = "النسبة المولية 1:1 تعطي 0.25 مول أسيتات صوديوم."
        ),
        QuizQuestionEntity(
            id = "q_u4_l2_07", unitId = "unit_4", lessonId = "u4_l2",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "What does 'effervescence' mean when observing vinegar and baking soda?",
            questionAr = "ماذا يعني مصطلح 'الفوران' (Effervescence) عند خلط الخل والبيكربونات؟",
            optionsEn = "Rapid bubbling escape of gas from a liquid solution|Crystallization of white salt|Color change to blue|Freezing into ice",
            optionsAr = "تصاعد فقاعات غازية سريعة من داخل المحلول السائل|تبلور ملح أبيض|تحول اللون للأزرق|التجمد",
            correctAnswer = "0",
            explanationEn = "Effervescence describes vigorous gas bubble release during a solution reaction.",
            explanationAr = "الفوران هو خروج سريع لفقاعات الغاز (CO₂) من المحلول."
        ),
        QuizQuestionEntity(
            id = "q_u4_l2_08", unitId = "unit_4", lessonId = "u4_l2",
            questionType = "MCQ", difficultyLevel = "HARD", dokLevel = "DOK3",
            questionEn = "A student runs 100 mL of 0.80 M Vinegar (0.080 mol acid) and tests 4 g vs 12 g of Baking Soda (M=84 g/mol). Why does CO₂ stop increasing once baking soda exceeds ~6.7 g?",
            questionAr = "في تجربة 100 مل خل (0.080 مول حمض)، لماذا يتوقف ازدياد غاز CO₂ بعد إضافة أكثر من 6.7 جم بيكربونات؟",
            optionsEn = "Acetic acid runs out and becomes the limiting reactant (~0.080 mol)|NaHCO₃ disappears before mixing|CO₂ turns back into stone|Balance battery failed",
            optionsAr = "ينفد حمض الخل ويصبح هو المتفاعل المحدد للتفاعل|تتبخر البيكربونات|يتحول الغاز لحجر|انتهت بطارية الميزان",
            correctAnswer = "0",
            explanationEn = "0.080 mol NaHCO₃ = 6.72 g matches all available acetic acid; extra soda stays unreacted.",
            explanationAr = "0.080 مول تساوي 6.72 جم بيكربونات فتستهلك كامل الحمض وما زاد يبقى فائضاً."
        ),
        QuizQuestionEntity(
            id = "q_u4_l2_09", unitId = "unit_4", lessonId = "u4_l2",
            questionType = "SHORT_ANSWER", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "If initial flask temperature is 24.0 °C and minimum temperature reached is 20.6 °C, state ΔT magnitude (°C).",
            questionAr = "إذا كانت حرارة الدورق الابتدائية 24.0°م وأدنى قراءة 20.6°م، كم مقدار الانخفاض في الحرارة ΔT؟",
            optionsEn = "", optionsAr = "", correctAnswer = "3.4|-3.4|3.4C",
            explanationEn = "Temperature dropped by 24.0 - 20.6 = 3.4 °C.",
            explanationAr = "مقدار التغير 24.0 − 20.6 = 3.4 درجة مئوية."
        ),
        QuizQuestionEntity(
            id = "q_u4_l2_10", unitId = "unit_4", lessonId = "u4_l2",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Why must a digital mass balance be zeroed ('Tared') with the empty weighing boat before adding NaHCO₃?",
            questionAr = "لماذا نضغط زر التصفير (Tare) للميزان وعليه طبق الوزن الفارغ قبل إضافة البيكربونات؟",
            optionsEn = "To subtract the dish mass automatically so only the reactant mass displays|To make the balance read in Kelvin|To warm the vinegar|To measure pH",
            optionsAr = "لطرح كتلة الطبق تلقائياً فتظهر كتلة البيكربونات النقية فقط|لتحويل القراءة لكلفن|لتسخين الخل|لقياس pH",
            correctAnswer = "0",
            explanationEn = "Taring eliminates container mass error for accurate stoichiometry.",
            explanationAr = "التصفير يمنع خطأ إضافة وزن الطبق إلى كتلة المتفاعل."
        ),

        // --- u4_l3: Solutions, Dilution & Burette Titration Intro (8 new) ---
        QuizQuestionEntity(
            id = "q_u4_l3_01", unitId = "unit_4", lessonId = "u4_l3",
            questionType = "EQUATION_BALANCE", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "Balance the neutralization reaction: __H₂SO₄(aq) + __NaOH(aq) → __Na₂SO₄(aq) + __H₂O(l)",
            questionAr = "زن معادلة التعادل: __H₂SO₄ + __NaOH → __Na₂SO₄ + __H₂O",
            optionsEn = "1, 2, 1, 2|1, 1, 1, 1|2, 1, 1, 2|1, 2, 2, 1",
            optionsAr = "1, 2, 1, 2|1, 1, 1, 1|2, 1, 1, 2|1, 2, 2, 1",
            correctAnswer = "0",
            explanationEn = "Diprotic H₂SO₄ donates 2 H⁺ ions, needing 2 NaOH to produce 2 H₂O.",
            explanationAr = "يعطي H₂SO₄ أيوني هيدروجين فيلزم 2 NaOH لإنتاج جزيئي ماء."
        ),
        QuizQuestionEntity(
            id = "q_u4_l3_02", unitId = "unit_4", lessonId = "u4_l3",
            questionType = "MCQ", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "What is the Net Ionic Equation for ANY strong acid + strong base neutralization in water?",
            questionAr = "ما المعادلة الأيونية الصافية لأي تفاعل تعادل بين حمض قوي وقاعدة قوية؟",
            optionsEn = "H⁺(aq) + OH⁻(aq) → H₂O(l)|Na⁺(aq) + Cl⁻(aq) → NaCl(s)|H₂ + O₂ → H₂O|NaOH + H₂O → H⁺",
            optionsAr = "H⁺(aq) + OH⁻(aq) → H₂O(l)|Na⁺ + Cl⁻ → NaCl|H₂ + O₂ → H₂O|NaOH + H₂O → H⁺",
            correctAnswer = "0",
            explanationEn = "Spectator salt ions cancel, leaving only H⁺ combining with OH⁻ to form neutral water.",
            explanationAr = "الأيونات المتفرجة تُحذف ويتبقى اتحاد H⁺ و OH⁻ لتكوين الماء."
        ),
        QuizQuestionEntity(
            id = "q_u4_l3_03", unitId = "unit_4", lessonId = "u4_l3",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Before reading volume inside a glass burette, your eye must look horizontally at the bottom of the curved liquid surface called the:",
            questionAr = "عند قراءة حجم السائل داخل السحاحة ننظر أفقياً إلى أسفل السطح المقعر للسائل ويسمى:",
            optionsEn = "Meniscus|Stopcock|Beaker lip|Catalyst",
            optionsAr = "السطح الهلالي (Meniscus)|الصنبور|حافة الكأس|المحفز",
            correctAnswer = "0",
            explanationEn = "Reading the bottom of the meniscus at eye level avoids parallax error.",
            explanationAr = "القراءة عند أدنى نقطة في السطح الهلالي بمستوى العين تمنع خطأ زاوية النظر."
        ),
        QuizQuestionEntity(
            id = "q_u4_l3_04", unitId = "unit_4", lessonId = "u4_l3",
            questionType = "TRUE_FALSE", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "True or False: In a titration, the solution of KNOWN molarity inside the burette is called the titrant.",
            questionAr = "صح أم خطأ: يُسمى المحلول القياسي معلوم التركيز الموجود داخل السحاحة بالمحلول المعايِر (Titrant).",
            optionsEn = "True|False", optionsAr = "صح|خطأ", correctAnswer = "0",
            explanationEn = "The known-concentration titrant is dispensed from the burette into the unknown analyte below.",
            explanationAr = "يُنقط المحلول القياسي معلوم التركيز من السحاحة إلى المحلول المجهول في الدورق."
        ),
        QuizQuestionEntity(
            id = "q_u4_l3_05", unitId = "unit_4", lessonId = "u4_l3",
            questionType = "STOICHIOMETRY", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "20.0 mL of unknown HCl neutralizes with 40.0 mL of 0.25 M NaOH. Calculate [HCl]:",
            questionAr = "تعادل 20.0 مل من HCl مع 40.0 مل من 0.25 M NaOH. احسب تركيز HCl:",
            optionsEn = "0.125 M|0.25 M|0.50 M|1.00 M",
            optionsAr = "0.125 M|0.25 M|0.50 M|1.00 M",
            correctAnswer = "2",
            explanationEn = "Mₐ = (M_b × V_b) / Vₐ = (0.25 × 40.0) / 20.0 = 0.50 M.",
            explanationAr = "Mₐ = (0.25 × 40.0) / 20.0 = 0.50 M."
        ),
        QuizQuestionEntity(
            id = "q_u4_l3_06", unitId = "unit_4", lessonId = "u4_l3",
            questionType = "SHORT_ANSWER", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "What volume (in mL) of 0.50 M NaOH is required to exactly neutralize 25.0 mL of 0.60 M HCl?",
            questionAr = "ما حجم NaOH بتركيز 0.50 M (بوحدة مل) اللازم لمعادلة 25.0 مل من 0.60 M HCl تماماً؟",
            optionsEn = "", optionsAr = "", correctAnswer = "30|30.0|30 mL|30mL",
            explanationEn = "V_b = (MₐVₐ)/M_b = (0.60 × 25.0) / 0.50 = 15.0 / 0.50 = 30.0 mL.",
            explanationAr = "V_b = (0.60 × 25.0) / 0.50 = 30.0 مل."
        ),
        QuizQuestionEntity(
            id = "q_u4_l3_07", unitId = "unit_4", lessonId = "u4_l3",
            questionType = "MCQ", difficultyLevel = "HARD", dokLevel = "DOK3",
            questionEn = "Why does swirling the Erlenmeyer flask make localized pink flashes vanish BEFORE reaching the endpoint?",
            questionAr = "لماذا يختفي اللون الوردي الموضعي عند رج الدورق المخروطي قبل الوصول لنقطة النهاية؟",
            optionsEn = "Swirling mixes local excess OH⁻ into remaining excess H⁺ which neutralizes it back to colorless acid|Phenolphthalein evaporates into air|Acid turns blue|Glass absorbs the dye",
            optionsAr = "الرج يوزع قطرة القاعدة الموضعية فتتفاعل مع الحمض المتبقي ويعود اللون شفافاً|يتبخر الكاشف|يزرق الحمض|يمتص الزجاج الصبغة",
            correctAnswer = "0",
            explanationEn = "Excess unreacted acid remains in the bulk flask until equivalence is reached.",
            explanationAr = "لا يزال في الدورق فائض من الحمض يستهلك القاعدة بمجرد الخلط المستمر."
        ),
        QuizQuestionEntity(
            id = "q_u4_l3_08", unitId = "unit_4", lessonId = "u4_l3",
            questionType = "FILL_BLANK", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "Fill the blank: Acid + Base → ______ + Water.",
            questionAr = "أكمل الفراغ: حمض + قاعدة → ______ + ماء.",
            optionsEn = "", optionsAr = "", correctAnswer = "salt|Salt|ملح|ملحاً|الملح",
            explanationEn = "Neutralization reacts acid and base to yield an ionic salt plus water.",
            explanationAr = "نواتج تفاعل التعادل هي ملح وماء."
        ),

        // --- u4_l4: Solution Concentration, Molarity & Dilutions (9 new) ---
        QuizQuestionEntity(
            id = "q_u4_l4_01", unitId = "unit_4", lessonId = "u4_l4",
            questionType = "STOICHIOMETRY", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "Calculate the Molarity of a solution holding 2.0 moles of KCl in 4.0 L of total solution:",
            questionAr = "احسب المولارية لمحلول يحتوي على 2.0 مول KCl في حجم إجمالي قدره 4.0 لتر:",
            optionsEn = "0.50 M|2.0 M|4.0 M|8.0 M",
            optionsAr = "0.50 M|2.0 M|4.0 M|8.0 M",
            correctAnswer = "0",
            explanationEn = "M = n / V(L) = 2.0 mol / 4.0 L = 0.50 M.",
            explanationAr = "M = 2.0 / 4.0 = 0.50 M."
        ),
        QuizQuestionEntity(
            id = "q_u4_l4_02", unitId = "unit_4", lessonId = "u4_l4",
            questionType = "STOICHIOMETRY", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "How many moles of solute are contained inside 250 mL of a 0.80 M NaOH solution?",
            questionAr = "كم عدد مولات المذاب في 250 مل من محلول NaOH بتركيز 0.80 M؟",
            optionsEn = "0.20 mol|0.80 mol|2.0 mol|200 mol",
            optionsAr = "0.20 مول|0.80 مول|2.0 مول|200 مول",
            correctAnswer = "0",
            explanationEn = "Convert 250 mL → 0.250 L; n = M × V = 0.80 × 0.250 = 0.20 mol.",
            explanationAr = "نحول إلى لتر (0.250 L)، ثم n = 0.80 × 0.250 = 0.20 مول."
        ),
        QuizQuestionEntity(
            id = "q_u4_l4_03", unitId = "unit_4", lessonId = "u4_l4",
            questionType = "TRUE_FALSE", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "True or False: Adding pure distilled water to a solution reduces its concentration without changing the total moles of solute.",
            questionAr = "صح أم خطأ: إضافة ماء مقطر إلى محلول يقلل تركيزه المولاري مع بقاء عدد مولات المذاب ثابتاً.",
            optionsEn = "True|False", optionsAr = "صح|خطأ", correctAnswer = "0",
            explanationEn = "This conservation of solute moles is the basis of M₁V₁ = M₂V₂.",
            explanationAr = "ثبات عدد مولات المذاب عند التخفيف هو أساس قانون M₁V₁ = M₂V₂."
        ),
        QuizQuestionEntity(
            id = "q_u4_l4_04", unitId = "unit_4", lessonId = "u4_l4",
            questionType = "SHORT_ANSWER", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "How many mL of 6.0 M HCl stock solution are needed to prepare 300 mL of 1.0 M HCl?",
            questionAr = "كم ملليلتراً من محلول HCl المركّز (6.0 M) يلزم لتحضير 300 مل بتركيز 1.0 M؟",
            optionsEn = "", optionsAr = "", correctAnswer = "50|50.0|50 mL",
            explanationEn = "V₁ = (M₂V₂)/M₁ = (1.0 × 300) / 6.0 = 50 mL.",
            explanationAr = "V₁ = (1.0 × 300) / 6.0 = 50 مل."
        ),
        QuizQuestionEntity(
            id = "q_u4_l4_05", unitId = "unit_4", lessonId = "u4_l4",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "What is the safest procedure when diluting concentrated Sulfuric Acid with water?",
            questionAr = "ما الطريقة الآمنة عند تخفيف حمض الكبريتيك المركز بالماء؟",
            optionsEn = "Slowly pour Acid into cold Water while stirring|Pour Water rapidly onto concentrated Acid|Heat acid to 200 °C first|Seal inside a closed bottle",
            optionsAr = "سكب الحمض ببطء إلى الماء مع التحريك المستمر|سكب الماء دفعة واحدة فوق الحمض|تسخين الحمض أولاً|إغلاق الزجاجة بإحكام",
            correctAnswer = "0",
            explanationEn = "Adding acid to excess water lets water absorb exothermic heat safely without splattering acid.",
            explanationAr = "إضافة الحمض للماء تشتت حرارة التخفيف العالية داخل كمية الماء الكبيرة دون تناثر الحمض."
        ),
        QuizQuestionEntity(
            id = "q_u4_l4_06", unitId = "unit_4", lessonId = "u4_l4",
            questionType = "MCQ", difficultyLevel = "HARD", dokLevel = "DOK3",
            questionEn = "If 10.0 mL of 0.10 M HCl (pH 1.0) is diluted with distilled water to 1000 mL (100× larger volume), what is the new pH?",
            questionAr = "عند تخفيف 10.0 مل من HCl (تركيز 0.10 M و pH = 1.0) إلى 1000 مل (100 ضعف الحجم)، ما قيمة pH الجديدة؟",
            optionsEn = "pH 3.0|pH 2.0|pH 7.0|pH 0.1",
            optionsAr = "pH = 3.0|pH = 2.0|pH = 7.0|pH = 0.1",
            correctAnswer = "0",
            explanationEn = "100× dilution lowers [H⁺] from 10⁻¹ M to 10⁻³ M → pH = 3.0.",
            explanationAr = "التخفيف 100 مرة يقلل التركيز إلى 10⁻³ M أي تصبح pH = 3.0."
        ),
        QuizQuestionEntity(
            id = "q_u4_l4_07", unitId = "unit_4", lessonId = "u4_l4",
            questionType = "STOICHIOMETRY", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "How many grams of NaCl (M = 58.5 g/mol) must be dissolved to prepare 500 mL (0.50 L) of 2.0 M NaCl?",
            questionAr = "كم جراماً من NaCl (M=58.5) يلزم لإعداد 500 مل (0.50 لتر) بتركيز 2.0 M؟",
            optionsEn = "29.25 g|58.5 g|117.0 g|14.6 g",
            optionsAr = "29.25 جم|58.5 جم|117.0 جم|14.6 جم",
            correctAnswer = "1",
            explanationEn = "n = 2.0 × 0.50 = 1.0 mol → m = 1.0 × 58.5 = 58.5 g.",
            explanationAr = "n = 2.0 × 0.50 = 1.0 مول، أي m = 58.5 جم."
        ),
        QuizQuestionEntity(
            id = "q_u4_l4_08", unitId = "unit_4", lessonId = "u4_l4",
            questionType = "FILL_BLANK", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "Fill the blank: A volumetric flask prepares a ______ solution of precisely known molarity.",
            questionAr = "أكمل الفراغ: يُستخدم الدورق العياري لتحضير محلول ______ معلوم التركيز بدقة عالية.",
            optionsEn = "", optionsAr = "", correctAnswer = "standard|Standard|قياسي|قياسياً|القياسي",
            explanationEn = "Standard solutions hold accurately measured solute moles diluted to a calibration mark.",
            explanationAr = "المحلول القياسي يُحضَّر بدقة في الدورق العياري حتى العلامة."
        ),
        QuizQuestionEntity(
            id = "q_u4_l4_09", unitId = "unit_4", lessonId = "u4_l4",
            questionType = "MCQ", difficultyLevel = "HARD", dokLevel = "DOK3",
            questionEn = "If 50 mL of water is added TO 50 mL of 2.0 M KNO₃ (so final volume = 100 mL), how much water was added and what is M₂?",
            questionAr = "أُضيف 50 مل ماء إلى 50 مل من محلول 2.0 M KNO₃ (الحجم النهائي 100 مل). ما التركيز الجديد؟",
            optionsEn = "1.0 M|0.5 M|4.0 M|2.0 M",
            optionsAr = "1.0 M|0.5 M|4.0 M|2.0 M",
            correctAnswer = "0",
            explanationEn = "Doubling total volume from 50 mL to 100 mL halves molarity from 2.0 M to 1.0 M.",
            explanationAr = "مضاعفة الحجم الكلي إلى الضعف تنقص التركيز إلى النصف (1.0 M)."
        ),

        // --- u4_l5: Neutralization, Equivalence & Endpoint (9 new) ---
        QuizQuestionEntity(
            id = "q_u4_l5_01", unitId = "unit_4", lessonId = "u4_l5",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2", visualAssetId = "vis_titration",
            questionEn = "Diagram [Titration S-Curve]: Contrast the Equivalence Point with the Indicator Endpoint:",
            questionAr = "المخطط [منحنى المعايرة]: ما الفرق بين نقطة التكافؤ ونقطة نهاية الكاشف؟",
            optionsEn = "Equivalence is exact mole equality (n_H⁺ = n_OH⁻); Endpoint is when the indicator visibly changes color|They are unrelated random temperatures|Endpoint happens before adding any base|Equivalence is always pH 14",
            optionsAr = "نقطة التكافؤ هي التساوي المولي الدقيق، ونقطة النهاية هي لحظة تغير لون الكاشف|درجتا حرارة عشوائيتان|نقطة النهاية قبل إضافة القاعدة|التكافؤ دائماً pH 14",
            correctAnswer = "0",
            explanationEn = "Chemists pick indicators whose endpoint sits cleanly on the steep pH jump around equivalence.",
            explanationAr = "نختار كاشفاً تقع نقطة نهايته (تغير لونه) على القفزة العمودية لنقطة التكافؤ."
        ),
        QuizQuestionEntity(
            id = "q_u4_l5_02", unitId = "unit_4", lessonId = "u4_l5",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2", visualAssetId = "vis_titration",
            questionEn = "In our Virtual Lab #3 Titration (25.0 mL of 0.50 M HCl + 0.50 M NaOH), what happens if you overshoot to 28.0 mL NaOH?",
            questionAr = "في تجربة المعايرة (25.0 مل من 0.50 M HCl مع 0.50 M NaOH)، ماذا يحدث إذا تجاوزت وصببت 28.0 مل من القاعدة؟",
            optionsEn = "Solution overshoots past pale pink into deep magenta (strongly basic pH > 11)|Color turns bright lemon yellow|pH stays 7.00 forever|Water turns back into solid acid",
            optionsAr = "يتجاوز المحلول الوردي الفاتح إلى فوشيا داكن بسبب فائض القاعدة (pH > 11)|يصبح أصفر ليمونياً|تبقى pH 7.00|يعود حمضياً",
            correctAnswer = "0",
            explanationEn = "Excess NaOH raises pH sharply past 10, locking phenolphthalein into deep magenta.",
            explanationAr = "الزيادة المفرطة من NaOH ترفع pH فوق 10 ويتحول الكاشف إلى وردي غامق (فوشيا)."
        ),
        QuizQuestionEntity(
            id = "q_u4_l5_03", unitId = "unit_4", lessonId = "u4_l5",
            questionType = "MATCHING", difficultyLevel = "MEDIUM", dokLevel = "DOK2", visualAssetId = "vis_ph",
            questionEn = "Match indicator color changes: [1] Phenolphthalein  [2] Bromothymol Blue  [3] Methyl Orange",
            questionAr = "طابق تحول ألوان الكواشف: [1] فينولفثالين  [2] أزرق بروموثيمول  [3] برتقالي الميثيل",
            optionsEn = "1-Colorless→Pink (8.2-10), 2-Yellow→Blue (6.0-7.6), 3-Red→Yellow (3.1-4.4)|1-Red→Green, 2-Pink→Blue, 3-Blue→Clear|1-Blue→Red, 2-Red→Pink, 3-Green→Violet|All stay colorless",
            optionsAr = "1-عديم اللون→وردي (8.2-10)، 2-أصفر→أزرق (6.0-7.6)، 3-أحمر→أصفر (3.1-4.4)|1-أحمر→أخضر، 2-وردي→أزرق، 3-أزرق→شفاف|1-أزرق→أحمر، 2-أحمر→وردي، 3-أخضر→بنفسجي|كلها شفافة",
            correctAnswer = "0",
            explanationEn = "Each indicator shifts across its characteristic pH transition interval.",
            explanationAr = "يتحول كل كاشف ضمن مداه الرقمي الخاص به."
        ),
        QuizQuestionEntity(
            id = "q_u4_l5_04", unitId = "unit_4", lessonId = "u4_l5",
            questionType = "TRUE_FALSE", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "True or False: Near the equivalence point of HCl + NaOH, adding a single 0.05 mL drop of NaOH jumps pH by several units.",
            questionAr = "صح أم خطأ: قرب نقطة التكافؤ تسبب قطرة واحدة من NaOH (0.05 مل) قفزة بمقدار عدة وحدات في قيمة pH.",
            optionsEn = "True|False", optionsAr = "صح|خطأ", correctAnswer = "0",
            explanationEn = "That is why students switch from fast pouring to drop-by-drop (+0.1 mL) control near equivalence!",
            explanationAr = "لذلك ننتقل في المختبر للتنقيط البطيء جداً قرب نقطة التكافؤ."
        ),
        QuizQuestionEntity(
            id = "q_u4_l5_05", unitId = "unit_4", lessonId = "u4_l5",
            questionType = "STOICHIOMETRY", difficultyLevel = "HARD", dokLevel = "DOK3",
            questionEn = "Unknown HCl Challenge: A student puts 20.0 mL of unknown HCl in a flask and hits pale-pink endpoint at 32.0 mL of 0.50 M NaOH. Compute unknown [HCl]:",
            questionAr = "تحدي المجهول: وضع طالب 20.0 مل HCl مجهول التركيز ووصل للتعادل عند 32.0 مل من 0.50 M NaOH. احسب تركيز HCl:",
            optionsEn = "0.80 M|0.31 M|0.50 M|1.60 M",
            optionsAr = "0.80 M|0.31 M|0.50 M|1.60 M",
            correctAnswer = "0",
            explanationEn = "Mₐ = (0.50 M × 32.0 mL) / 20.0 mL = 16.0 / 20.0 = 0.80 M.",
            explanationAr = "Mₐ = (0.50 × 32.0) / 20.0 = 0.80 M."
        ),
        QuizQuestionEntity(
            id = "q_u4_l5_06", unitId = "unit_4", lessonId = "u4_l5",
            questionType = "FILL_BLANK", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "Fill the blank: Bromothymol Blue appears ______ right at pH 7.0 (midway between yellow acid and blue base).",
            questionAr = "أكمل الفراغ: يظهر كاشف أزرق بروموثيمول باللون ______ تماماً عند نقطة التعادل pH = 7.0 (بين الأصفر والأزرق).",
            optionsEn = "", optionsAr = "", correctAnswer = "green|Green|أخضر|الأخضر",
            explanationEn = "Yellow + Blue blends to neutral emerald green right at pH 7.0!",
            explanationAr = "مزيج الأصفر والأزرق يعطي اللون الأخضر تماماً عند التعادل pH = 7."
        ),
        QuizQuestionEntity(
            id = "q_u4_l5_07", unitId = "unit_4", lessonId = "u4_l5",
            questionType = "MCQ", difficultyLevel = "HARD", dokLevel = "DOK3",
            questionEn = "Why is Bromothymol Blue (transition pH 6.0–7.6) an even tighter match than Methyl Orange (3.1–4.4) for weak-vs-strong indicators near pH 7?",
            questionAr = "لماذا يوافق أزرق بروموثيمول (6.0–7.6) نقطة التكافؤ المتعادلة pH 7 بدقة أفضل من برتقالي الميثيل (3.1–4.4)؟",
            optionsEn = "pH 7.0 sits right inside Bromothymol Blue's 6.0–7.6 transition window|Methyl Orange does not dissolve in water|Bromothymol Blue never changes color|Methyl Orange only works at 100 °C",
            optionsAr = "لأن pH 7.0 تقع في قلب نطاق تحوله اللوني (6.0–7.6)|برتقالي الميثيل لا يذوب|بروموثيمول لا يتغير|يعمل عند 100°م فقط",
            correctAnswer = "0",
            explanationEn = "Bromothymol Blue spans pH 7 directly; however, both work cleanly on steep strong acid–strong base curves.",
            explanationAr = "نطاق أزرق بروموثيمول يغطي pH=7 مباشرة، مع ذلك يقع كلاهما على القفزة العمودية للحمض والقاعدة القويين."
        ),
        QuizQuestionEntity(
            id = "q_u4_l5_08", unitId = "unit_4", lessonId = "u4_l5",
            questionType = "SHORT_ANSWER", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "You used 15.0 mL of 0.40 M KOH to neutralize 30.0 mL of HCl. What is [HCl] in M?",
            questionAr = "تم تعادل 30.0 مل من HCl مع 15.0 مل من 0.40 M KOH. احسب تركيز HCl (رقم فقط).",
            optionsEn = "", optionsAr = "", correctAnswer = "0.2|0.20|0.20M|.2",
            explanationEn = "Mₐ = (0.40 × 15.0) / 30.0 = 0.20 M.",
            explanationAr = "Mₐ = (0.40 × 15.0) / 30.0 = 0.20 M."
        ),
        QuizQuestionEntity(
            id = "q_u4_l5_09", unitId = "unit_4", lessonId = "u4_l5",
            questionType = "ORDERING", difficultyLevel = "MEDIUM", dokLevel = "DOK2", visualAssetId = "vis_titration",
            questionEn = "Order a burette titration workflow correctly: (1) Swirl & record burette reading  (2) Pipette HCl + 3 drops indicator  (3) Fill burette with 0.50 M NaOH  (4) Add dropwise near equivalence",
            questionAr = "رتّب خطوات تجربة المعايرة: (1) الرج وتسجيل القراءة  (2) سحب HCl بالماصة + 3 قطرات كاشف  (3) تعبئة السحاحة بـ NaOH  (4) التقطير البطيء قرب التكافؤ",
            optionsEn = "Fill burette → Pipette HCl+indicator → Dropwise near eq → Swirl & record|Dropwise → Pipette → Record → Fill|Pipette → Record → Fill → Dropwise|Record → Dropwise → Fill → Pipette",
            optionsAr = "تعبئة السحاحة ← سحب HCl+كاشف ← التقطير البطيء ← الرج والتسجيل|التقطير ← سحب ← تسجيل ← تعبئة|سحب ← تسجيل ← تعبئة ← تقطير|تسجيل ← تقطير ← تعبئة ← سحب",
            correctAnswer = "0",
            explanationEn = "Prepare burette and analyte flask first, dispense carefully dropwise near endpoint, swirl, and record exact final volume.",
            explanationAr = "تجهيز السحاحة والدورق أولاً ثم التقطير الدقيق مع الرج ثم تسجيل القراءة النهائية."
        )
    )
}
