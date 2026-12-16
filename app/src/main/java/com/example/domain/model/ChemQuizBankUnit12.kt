package com.example.domain.model

import com.example.data.local.QuizQuestionEntity

object ChemQuizBankUnit12 {
    val questions: List<QuizQuestionEntity> = listOf(
        // ==================== UNIT 1 (44 new + 11 existing = 55) ====================
        // --- u1_l1: Subatomic Particles & Isotopes (8 new) ---
        QuizQuestionEntity(
            id = "q_u1_l1_01", unitId = "unit_1", lessonId = "u1_l1",
            questionType = "MCQ", difficultyLevel = "EASY", dokLevel = "DOK1", visualAssetId = "vis_isotope",
            questionEn = "Diagram [Isotopes]: Carbon-12 and Carbon-14 both belong to Carbon because both have:",
            questionAr = "المخطط [النظائر]: ينتمي كربون-12 وكربون-14 للعنصر نفسه لأن كليهما يمتلك:",
            optionsEn = "6 protons in the nucleus|8 neutrons|14 electrons|Identical atomic mass",
            optionsAr = "6 بروتونات في النواة|8 نيوترونات|14 إلكتروناً|الكتلة الذرية نفسها",
            correctAnswer = "0",
            explanationEn = "Both ¹²C and ¹⁴C have atomic number Z = 6 protons, while neutrons differ (6 vs 8).",
            explanationAr = "يمتلك النظيران العدد الذري نفسه Z = 6 بروتونات مع اختلاف عدد النيوترونات (6 مقابل 8)."
        ),
        QuizQuestionEntity(
            id = "q_u1_l1_02", unitId = "unit_1", lessonId = "u1_l1",
            questionType = "TRUE_FALSE", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "True or False: Neutrons carry a neutral electrical charge (0) and sit inside the nucleus.",
            questionAr = "صح أم خطأ: النيوترونات متعادلة كهربائياً (0) وتوجد داخل النواة.",
            optionsEn = "True|False", optionsAr = "صح|خطأ", correctAnswer = "0",
            explanationEn = "Protons (+1) and neutrons (0) form the dense central nucleus; electrons (-1) orbit outside.",
            explanationAr = "توجد البروتونات (+1) والنيوترونات (0) داخل النواة وتدور الإلكترونات (-1) خارجها."
        ),
        QuizQuestionEntity(
            id = "q_u1_l1_03", unitId = "unit_1", lessonId = "u1_l1",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "An isotope of Potassium is written as ⁴¹₁₉K. How many protons, neutrons, and electrons does the neutral atom have?",
            questionAr = "نظير البوتاسيوم ⁴¹₁₉K المتعادل يحتوي على عدد من البروتونات والنيوترونات والإلكترونات يساوي:",
            optionsEn = "19 p⁺, 22 n⁰, 19 e⁻|19 p⁺, 41 n⁰, 19 e⁻|22 p⁺, 19 n⁰, 22 e⁻|19 p⁺, 22 n⁰, 22 e⁻",
            optionsAr = "19 بروتوناً، 22 نيوتروناً، 19 إلكتروناً|19 بروتوناً، 41 نيوتروناً، 19 إلكتروناً|22 بروتوناً، 19 نيوتروناً، 22 إلكتروناً|19 بروتوناً، 22 نيوتروناً، 22 إلكتروناً",
            correctAnswer = "0",
            explanationEn = "Z = 19 gives 19 p⁺ and 19 e⁻. Neutrons N = A - Z = 41 - 19 = 22.",
            explanationAr = "Z=19 يعني 19 بروتوناً و19 إلكتروناً، والنيوترونات = 41 − 19 = 22."
        ),
        QuizQuestionEntity(
            id = "q_u1_l1_04", unitId = "unit_1", lessonId = "u1_l1",
            questionType = "FILL_BLANK", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "Fill the blank: The sum of protons and neutrons in an atom is called the ______ number (A).",
            questionAr = "أكمل الفراغ: مجموع البروتونات والنيوترونات في نواة الذرة يسمى العدد ______ (A).",
            optionsEn = "", optionsAr = "", correctAnswer = "mass|Mass|الكتلي|كتلي",
            explanationEn = "Mass Number A = protons (Z) + neutrons (N).",
            explanationAr = "العدد الكتلي A يساوي مجموع البروتونات والنيوترونات."
        ),
        QuizQuestionEntity(
            id = "q_u1_l1_05", unitId = "unit_1", lessonId = "u1_l1",
            questionType = "MCQ", difficultyLevel = "HARD", dokLevel = "DOK3",
            questionEn = "Naturally occurring Chlorine consists of 75% ³⁵Cl and 25% ³⁷Cl. Estimate Chlorine's average atomic mass:",
            questionAr = "يتكون الكلور الطبيعي من 75% ³⁵Cl و25% ³⁷Cl. قدّر الكتلة الذرية النسبية للكلور:",
            optionsEn = "35.0 amu|35.5 amu|36.0 amu|36.5 amu",
            optionsAr = "35.0 u|35.5 u|36.0 u|36.5 u",
            correctAnswer = "1",
            explanationEn = "Weighted average = (0.75 × 35) + (0.25 × 37) = 26.25 + 9.25 = 35.5 amu.",
            explanationAr = "المتوسط الموزون = (0.75×35) + (0.25×37) = 35.5."
        ),
        QuizQuestionEntity(
            id = "q_u1_l1_06", unitId = "unit_1", lessonId = "u1_l1",
            questionType = "SHORT_ANSWER", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Calculate the number of neutrons in Uranium-238 (atomic number Z = 92).",
            questionAr = "احسب عدد النيوترونات في نواة اليورانيوم-238 علماً بأن عدده الذري Z = 92.",
            optionsEn = "", optionsAr = "", correctAnswer = "146",
            explanationEn = "Neutrons N = A - Z = 238 - 92 = 146.",
            explanationAr = "عدد النيوترونات = 238 − 92 = 146."
        ),
        QuizQuestionEntity(
            id = "q_u1_l1_07", unitId = "unit_1", lessonId = "u1_l1",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2", visualAssetId = "vis_isotope",
            questionEn = "Why do isotopes ³⁵Cl and ³⁷Cl undergo identical chemical reactions with Sodium?",
            questionAr = "لماذا يتفاعل النظيران ³⁵Cl و³⁷Cl بالطريقة الكيميائية نفسها مع الصوديوم؟",
            optionsEn = "Both have identical valence electron configurations|Both have the same neutron count|Both have identical density|Neutrons form covalent bonds",
            optionsAr = "لتطابق عدد الإلكترونات وتوزيعها في كليهما|لتساوي عدد النيوترونات|لتطابق الكثافة|لأن النيوترونات تكوّن الروابط",
            correctAnswer = "0",
            explanationEn = "Chemical reactivity depends on electrons, which are identical across isotopes of one element.",
            explanationAr = "السلوك الكيميائي تحدده الإلكترونات المتطابقة في نظائر العنصر الواحد."
        ),
        QuizQuestionEntity(
            id = "q_u1_l1_08", unitId = "unit_1", lessonId = "u1_l1",
            questionType = "MATCHING", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Match particle charges: [1] Proton  [2] Neutron  [3] Electron",
            questionAr = "طابق الشحنات: [1] بروتون  [2] نيوترون  [3] إلكترون",
            optionsEn = "1-(+1), 2-(0), 3-(-1)|1-(0), 2-(+1), 3-(-1)|1-(-1), 2-(0), 3-(+1)|1-(+1), 2-(-1), 3-(0)",
            optionsAr = "1-(+1)، 2-(0)، 3-(-1)|1-(0)، 2-(+1)، 3-(-1)|1-(-1)، 2-(0)، 3-(+1)|1-(+1)، 2-(-1)، 3-(0)",
            correctAnswer = "0",
            explanationEn = "Protons are +1, neutrons are 0, and electrons are -1.",
            explanationAr = "البروتون +1، النيوترون 0، والإلكترون -1."
        ),

        // --- u1_l2: Electron Configuration & Valence Shells (8 new) ---
        QuizQuestionEntity(
            id = "q_u1_l2_01", unitId = "unit_1", lessonId = "u1_l2",
            questionType = "MCQ", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "What is the maximum number of electrons any single s sublevel can hold?",
            questionAr = "ما السعة القصوى من الإلكترونات في المستوى الفرعي الواحد من النوع s؟",
            optionsEn = "2 electrons|6 electrons|10 electrons|14 electrons",
            optionsAr = "إلكترونان (2)|6 إلكترونات|10 إلكترونات|14 إلكتروناً",
            correctAnswer = "0",
            explanationEn = "Every s sublevel has 1 orbital holding up to 2 paired electrons.",
            explanationAr = "يحتوي المستوى الفرعي s على فلك واحد يتسع لإلكترونين فقط."
        ),
        QuizQuestionEntity(
            id = "q_u1_l2_02", unitId = "unit_1", lessonId = "u1_l2",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2", visualAssetId = "vis_bohr",
            questionEn = "Diagram [Bohr Model]: In [2, 8, 1] for Sodium, which shell holds the valence electron?",
            questionAr = "المخطط [نموذج بور]: في التوزيع [2, 8, 1] للصوديوم، في أي مستوى يقع إلكترون التكافؤ؟",
            optionsEn = "n = 1|n = 2|n = 3|n = 4",
            optionsAr = "n = 1|n = 2|n = 3|n = 4",
            correctAnswer = "2",
            explanationEn = "The 3rd ring (n = 3) is the outermost occupied shell containing 1 valence electron (3s¹).",
            explanationAr = "الغلاف الثالث n = 3 هو الأبعد ويحمل إلكترون التكافؤ الوحيد (3s¹)."
        ),
        QuizQuestionEntity(
            id = "q_u1_l2_03", unitId = "unit_1", lessonId = "u1_l2",
            questionType = "ORDERING", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Order sublevels in increasing Aufbau filling order: (1) 2p  (2) 3s  (3) 3p  (4) 4s",
            questionAr = "رتّب المستويات الفرعية تصاعدياً حسب الامتلاء وفق أوفباو: (1) 2p  (2) 3s  (3) 3p  (4) 4s",
            optionsEn = "2p → 3s → 3p → 4s|4s → 3p → 3s → 2p|2p → 3p → 3s → 4s|3s → 2p → 3p → 4s",
            optionsAr = "2p → 3s → 3p → 4s|4s → 3p → 3s → 2p|2p → 3p → 3s → 4s|3s → 2p → 3p → 4s",
            correctAnswer = "0",
            explanationEn = "Aufbau order fills 1s, 2s, 2p, 3s, 3p, then 4s before 3d.",
            explanationAr = "الترتيب التصاعدي الصحيح لطاقة المستويات هو 2p ثم 3s ثم 3p ثم 4s."
        ),
        QuizQuestionEntity(
            id = "q_u1_l2_04", unitId = "unit_1", lessonId = "u1_l2",
            questionType = "TRUE_FALSE", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "True or False: Sulfur (Z = 16, 1s² 2s² 2p⁶ 3s² 3p⁴) has 6 valence electrons.",
            questionAr = "صح أم خطأ: يمتلك الكبريت (Z = 16، توزيعه ...3s² 3p⁴) عدد 6 إلكترونات تكافؤ.",
            optionsEn = "True|False", optionsAr = "صح|خطأ", correctAnswer = "0",
            explanationEn = "The highest shell n = 3 holds 3s² + 3p⁴ = 2 + 4 = 6 valence electrons.",
            explanationAr = "يحتوي المستوى الأخير n=3 على 2+4 = 6 إلكترونات تكافؤ."
        ),
        QuizQuestionEntity(
            id = "q_u1_l2_05", unitId = "unit_1", lessonId = "u1_l2",
            questionType = "SHORT_ANSWER", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "How many valence electrons does Phosphorus (Z = 15) have?",
            questionAr = "كم عدد إلكترونات التكافؤ في ذرة الفوسفور (Z = 15)؟",
            optionsEn = "", optionsAr = "", correctAnswer = "5",
            explanationEn = "1s² 2s² 2p⁶ 3s² 3p³ has 2 + 3 = 5 electrons in the outer shell n=3.",
            explanationAr = "في الغلاف الثالث 3s² 3p³ يوجد 5 إلكترونات تكافؤ."
        ),
        QuizQuestionEntity(
            id = "q_u1_l2_06", unitId = "unit_1", lessonId = "u1_l2",
            questionType = "MCQ", difficultyLevel = "HARD", dokLevel = "DOK3",
            questionEn = "An element ends with ...3s² 3p⁵. Predict its Period, Group, and most stable ion charge:",
            questionAr = "عنصر ينتهي توزيعه بـ 3s² 3p⁵. حدد دورته ومجموعته وشحنة أيونه المستقر:",
            optionsEn = "Period 3, Group 17, charge -1|Period 3, Group 15, charge -3|Period 2, Group 17, charge +1|Period 5, Group 3, charge +3",
            optionsAr = "الدورة 3، المجموعة 17، شحنته -1|الدورة 3، المجموعة 15، شحنته -3|الدورة 2، المجموعة 17، شحنته +1|الدورة 5، المجموعة 3، شحنته +3",
            correctAnswer = "0",
            explanationEn = "Highest n = 3 (Period 3); 7 valence electrons (Group 17 halogen); gains 1 e⁻ to become Cl⁻ (-1).",
            explanationAr = "أعلى مستوى n=3 (الدورة 3)، و7 إلكترونات تكافؤ (المجموعة 17)، ويكتسب إلكتروناً ليصبح -1."
        ),
        QuizQuestionEntity(
            id = "q_u1_l2_07", unitId = "unit_1", lessonId = "u1_l2",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Which pair of neutral atoms shares the SAME number of valence electrons?",
            questionAr = "أي زوج من الذرات المتعادلة يمتلك العدد نفسه من إلكترونات التكافؤ؟",
            optionsEn = "Be (Z=4) and Ca (Z=20)|N (Z=7) and O (Z=8)|Na (Z=11) and Cl (Z=17)|Li (Z=3) and F (Z=9)",
            optionsAr = "Be (Z=4) و Ca (Z=20)|N (Z=7) و O (Z=8)|Na (Z=11) و Cl (Z=17)|Li (Z=3) و F (Z=9)",
            correctAnswer = "0",
            explanationEn = "Both Beryllium and Calcium are Group 2 Alkaline Earth metals with 2 valence electrons.",
            explanationAr = "كلاهما في المجموعة 2 ويمتلكان إلكتروني تكافؤ."
        ),
        QuizQuestionEntity(
            id = "q_u1_l2_08", unitId = "unit_1", lessonId = "u1_l2",
            questionType = "MCQ", difficultyLevel = "HARD", dokLevel = "DOK3",
            questionEn = "Why does Potassium (Z = 19) place its 19th electron in 4s instead of 3d?",
            questionAr = "لماذا يدخل الإلكترون رقم 19 في البوتاسيوم إلى المدار 4s بدلاً من 3d؟",
            optionsEn = "4s has slightly lower energy than 3d|3d orbitals do not exist|4s holds 10 electrons|Potassium only has 3 shells",
            optionsAr = "طاقة المستوى 4s أقل قليلاً من 3d|المدار 3d غير موجود|يتسع 4s لعشرة إلكترونات|البوتاسيوم له 3 أغلفة فقط",
            correctAnswer = "0",
            explanationEn = "According to the Aufbau principle, 4s sits lower in energy than 3d and fills first.",
            explanationAr = "حسب مبدأ أوفباو يمتلئ 4s أولاً لأن طاقته أقل من 3d."
        ),

        // --- u1_l3: Periodic Trends & Electronegativity (9 new) ---
        QuizQuestionEntity(
            id = "q_u1_l3_01", unitId = "unit_1", lessonId = "u1_l3",
            questionType = "MCQ", difficultyLevel = "EASY", dokLevel = "DOK1", visualAssetId = "vis_trends",
            questionEn = "Diagram [Periodic Trends]: Which arrow direction increases Electronegativity?",
            questionAr = "المخطط [التدرج الدوري]: في أي اتجاه تزداد السالبية الكهربائية عبر الجدول الدوري؟",
            optionsEn = "Left to right across a period and upward in a group|Down a group and right to left|Bottom-left toward Cesium|Only inside Group 18",
            optionsAr = "من اليسار إلى اليمين في الدورة ومن الأسفل للأعلى في المجموعة|لأسفل المجموعة ومن اليمين لليسار|باتجاه السيزيوم أسفل اليسار|في المجموعة 18 فقط",
            correctAnswer = "0",
            explanationEn = "Electronegativity peaks near the top-right (Fluorine = 3.98).",
            explanationAr = "تزداد السالبية باتجاه أعلى اليمين حيث يتصدر الفلور."
        ),
        QuizQuestionEntity(
            id = "q_u1_l3_02", unitId = "unit_1", lessonId = "u1_l3",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2", visualAssetId = "vis_trends",
            questionEn = "Which atom has the LARGEST atomic radius among Li, C, O, F?",
            questionAr = "أي ذرة تمتلك أكبر نصف قطر ذري بين: Li و C و O و F؟",
            optionsEn = "Lithium (Li)|Carbon (C)|Oxygen (O)|Fluorine (F)",
            optionsAr = "الليثيوم (Li)|الكربون (C)|الأكسجين (O)|الفلور (F)",
            correctAnswer = "0",
            explanationEn = "In Period 2, Li has the fewest protons pulling the n=2 shell, leaving its radius largest.",
            explanationAr = "في الدورة الثانية يمتلك الليثيوم أقل عدد بروتونات فتكون جاذبية نواته أضعف وحجمه أكبر."
        ),
        QuizQuestionEntity(
            id = "q_u1_l3_03", unitId = "unit_1", lessonId = "u1_l3",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "What happens to first Ionization Energy when moving DOWN Group 1 (Li → Na → K)?",
            questionAr = "ماذا يحدث لطاقة التأين الأولى عند النزول من أعلى لأسفل في المجموعة 1 (Li → Na → K)؟",
            optionsEn = "It decreases because valence electrons sit farther away with more shielding|It increases sharply|It remains identical|It drops to negative infinity",
            optionsAr = "تقل لأن إلكترون التكافؤ أبعد وأكثر حجباً عن النواة|تزداد بشدة|تبقى متساوية|تصبح سالبة",
            correctAnswer = "0",
            explanationEn = "Added energy shells distance and shield the outer electron, making it easier to remove.",
            explanationAr = "زيادة الأغلفة والحجب تضعف جذب النواة للإلكترون الخارجي فتقل طاقة التأين."
        ),
        QuizQuestionEntity(
            id = "q_u1_l3_04", unitId = "unit_1", lessonId = "u1_l3",
            questionType = "FILL_BLANK", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "Fill the blank: The most electronegative element on the entire periodic table is ______ (symbol F).",
            questionAr = "أكمل الفراغ: أعلى العناصر سالبية كهربائية في الجدول الدوري هو عنصر ______ (رمزه F).",
            optionsEn = "", optionsAr = "", correctAnswer = "Fluorine|fluorine|F|الفلور|فلور",
            explanationEn = "Fluorine has an electronegativity of 3.98 (~4.0) on the Pauling scale.",
            explanationAr = "الفلور هو أعلى العناصر سالبية كهربائية (قيمة 4.0 تقريباً)."
        ),
        QuizQuestionEntity(
            id = "q_u1_l3_05", unitId = "unit_1", lessonId = "u1_l3",
            questionType = "ORDERING", difficultyLevel = "HARD", dokLevel = "DOK3",
            questionEn = "Order from LOWEST to HIGHEST Ionization Energy: (1) K  (2) Li  (3) F",
            questionAr = "رتّب تصاعدياً حسب طاقة التأين الأولى (من الأقل للأعلى): (1) K  (2) Li  (3) F",
            optionsEn = "K < Li < F|F < Li < K|Li < K < F|K < F < Li",
            optionsAr = "K < Li < F|F < Li < K|Li < K < F|K < F < Li",
            correctAnswer = "0",
            explanationEn = "K loses its 4s¹ electron easily; Li holds 2s¹ tighter; small nonmetal F holds 2p⁵ most tightly.",
            explanationAr = "البوتاسيوم أكبر حجماً وأقل طاقة تأين، ثم الليثيوم، وأعلاها الفلور."
        ),
        QuizQuestionEntity(
            id = "q_u1_l3_06", unitId = "unit_1", lessonId = "u1_l3",
            questionType = "TRUE_FALSE", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "True or False: Noble gases typically lack electronegativity values because they rarely form bonds.",
            questionAr = "صح أم خطأ: الغازات النبيلة لا تملك غالباً قيم سالبية كهربائية لأنها لا تكوّن روابط بسهولة.",
            optionsEn = "True|False", optionsAr = "صح|خطأ", correctAnswer = "0",
            explanationEn = "Full valence octets make He, Ne, and Ar chemically inert under normal conditions.",
            explanationAr = "اكتمال مدار التكافؤ يجعلها خاملة ولا تجذب إلكترونات روابط."
        ),
        QuizQuestionEntity(
            id = "q_u1_l3_07", unitId = "unit_1", lessonId = "u1_l3",
            questionType = "MCQ", difficultyLevel = "HARD", dokLevel = "DOK3",
            questionEn = "Why is a Sodium cation (Na⁺) significantly smaller than a neutral Sodium atom (Na)?",
            questionAr = "لماذا يكون نصف قطر أيون الصوديوم الموجب Na⁺ أصغر بكثير من ذرة Na المتعادلة؟",
            optionsEn = "Na loses its entire n=3 shell, leaving 11 protons pulling only 10 electrons|Na⁺ gains 2 extra shells|Protons leave the nucleus|Electrons repel more strongly",
            optionsAr = "يفقد غلاف التكافؤ الثالث n=3 وتجذب 11 بروتوناً 10 إلكترونات فقط|يكتسب أغلفة إضافية|تخرج البروتونات|يزداد التنافر",
            correctAnswer = "0",
            explanationEn = "Losing the 3s¹ electron empties the third shell and increases proton-to-electron pull.",
            explanationAr = "فقدان إلكترون 3s¹ يزيل الغلاف الثالث ويزيد جذب النواة للإلكترونات المتبقية."
        ),
        QuizQuestionEntity(
            id = "q_u1_l3_08", unitId = "unit_1", lessonId = "u1_l3",
            questionType = "MCQ", difficultyLevel = "HARD", dokLevel = "DOK3",
            questionEn = "Contrast Chloride ion Cl⁻ (Z=17, 18 e⁻) with Argon Ar (Z=18, 18 e⁻): which is larger and why?",
            questionAr = "قارن بين أيون الكلوريد Cl⁻ (17 بروتوناً، 18 إلكتروناً) والأرغون Ar (18 بروتوناً، 18 إلكتروناً): أيهما أكبر حجماً؟",
            optionsEn = "Cl⁻ is larger because 17 protons pull 18 electrons more weakly than Ar's 18 protons|Ar is larger because it is a noble gas|Both are identical|Cl⁻ has fewer electrons",
            optionsAr = "Cl⁻ أكبر لأن 17 بروتوناً تجذب 18 إلكتروناً بأضعف من جذب 18 بروتوناً في Ar|Ar أكبر|كلاهما متساوٍ|Cl⁻ أقل إلكترونات",
            correctAnswer = "0",
            explanationEn = "For isoelectronic species, fewer protons mean weaker nuclear pull and larger radius.",
            explanationAr = "مع تساوي عدد الإلكترونات، كلما قل عدد البروتونات قل الجذب وكبر نصف القطر."
        ),
        QuizQuestionEntity(
            id = "q_u1_l3_09", unitId = "unit_1", lessonId = "u1_l3",
            questionType = "SHORT_ANSWER", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "Write the chemical symbol of the element in Period 2 with the SMALLEST atomic radius (excluding Noble gases).",
            questionAr = "اكتب الرمز الكيميائي لعنصر الدورة الثانية الأصغر نصف قطر ذري (باستثناء الغازات النبيلة).",
            optionsEn = "", optionsAr = "", correctAnswer = "F",
            explanationEn = "Across Period 2 (Li → F), Fluorine (F) has the smallest non-noble atomic radius.",
            explanationAr = "الفلور F هو الأصغر حجماً في الدورة الثانية قبل الغاز النبيل."
        ),

        // --- u1_l4: Atomic Emission Spectra & Quantum Jumps (9 new) ---
        QuizQuestionEntity(
            id = "q_u1_l4_01", unitId = "unit_1", lessonId = "u1_l4",
            questionType = "MCQ", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "In a flame test, Sodium ions (Na⁺) emit an intense:",
            questionAr = "في اختبار اللهب، تعطي أملاح الصوديوم (Na⁺) لوناً:",
            optionsEn = "Golden Yellow|Emerald Green|Crimson Red|Sky Blue",
            optionsAr = "أصفر ذهبي|أخضر زمردي|أحمر قرمزي|أزرق سماوي",
            correctAnswer = "0",
            explanationEn = "Sodium's excited 3p → 3s transition emits 589 nm golden-yellow light.",
            explanationAr = "ينبعث طيف الصوديوم الذري بطول موجي 589 nm باللون الأصفر الذهبي."
        ),
        QuizQuestionEntity(
            id = "q_u1_l4_02", unitId = "unit_1", lessonId = "u1_l4",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "When does an atom emit a bright spectral line photon?",
            questionAr = "متى تطلق الذرة فوتوناً يظهر كخط طيفي مضيء؟",
            optionsEn = "When an excited electron drops from a higher energy shell to a lower shell|When an electron absorbs heat and climbs upward|When neutrons split inside the nucleus|When temperature reaches absolute zero",
            optionsAr = "عند هبوط إلكترون من مستوى طاقة أعلى إلى مستوى أدنى|عند امتصاص إلكترون للطاقة وصعوده|عند انشطار النواة|عند الصفر المطلق",
            correctAnswer = "0",
            explanationEn = "Photon emission occurs on relaxation from excited state E_high to lower state E_low (ΔE = hf).",
            explanationAr = "ينبعث الفوتون عند عودة الإلكترون من الحالة المثارة الأعلى إلى مستوى أقل طاقة."
        ),
        QuizQuestionEntity(
            id = "q_u1_l4_03", unitId = "unit_1", lessonId = "u1_l4",
            questionType = "TRUE_FALSE", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "True or False: Each chemical element produces a unique line emission spectrum like an atomic fingerprint.",
            questionAr = "صح أم خطأ: يمتلك كل عنصر كيميائي طيف انبعاث خطياً فريداً يشبه بصمة الإصبع.",
            optionsEn = "True|False", optionsAr = "صح|خطأ", correctAnswer = "0",
            explanationEn = "Different nuclear charges create unique quantized shell gaps ΔE for every element.",
            explanationAr = "اختلاف مستويات الطاقة بين العناصر يمنح كل عنصر خطوطاً طيفية مميزة لا تتكرر."
        ),
        QuizQuestionEntity(
            id = "q_u1_l4_04", unitId = "unit_1", lessonId = "u1_l4",
            questionType = "MCQ", difficultyLevel = "HARD", dokLevel = "DOK3",
            questionEn = "Compare two Hydrogen electron jumps: Jump A (n=3 → n=2, red 656 nm) vs Jump B (n=4 → n=2, cyan 486 nm). Which releases higher-energy photons?",
            questionAr = "قارن قفزتي هيدروجين: A (من n=3 إلى n=2، أحمر 656 nm) و B (من n=4 إلى n=2، أزرق مخضر 486 nm). أيهما تطلق فوتوناً أعلى طاقة؟",
            optionsEn = "Jump B (shorter wavelength 486 nm = larger ΔE)|Jump A (longer wavelength 656 nm)|Both carry identical energy|Neither emits visible light",
            optionsAr = "القفزة B (طول موجي أقصر 486 nm يعني طاقة ΔE أكبر)|القفزة A|متساويتان في الطاقة|لا تطلقان ضوءاً",
            correctAnswer = "0",
            explanationEn = "By ΔE = hc/λ, shorter wavelength λ means higher frequency and larger energy drop (n=4 → n=2).",
            explanationAr = "حسب العلاقة ΔE = hc/λ، كلما قصر الطول الموجي زادت طاقة الفوتون المنبعث."
        ),
        QuizQuestionEntity(
            id = "q_u1_l4_05", unitId = "unit_1", lessonId = "u1_l4",
            questionType = "FILL_BLANK", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Fill the blank: When electrons occupy their lowest possible energy shells before heating, the atom is in the ______ state.",
            questionAr = "أكمل الفراغ: عندما تشغل الإلكترونات أدنى مستويات الطاقة الممكنة قبل التسخين تكون الذرة في الحالة ______.",
            optionsEn = "", optionsAr = "", correctAnswer = "ground|Ground|المستقرة|مستقرة|الأرضية",
            explanationEn = "The unexcited lowest-energy configuration is called the ground state.",
            explanationAr = "تُعرف الحالة ذات الطاقة الدنيا بالحالة المستقرة (Ground State)."
        ),
        QuizQuestionEntity(
            id = "q_u1_l4_06", unitId = "unit_1", lessonId = "u1_l4",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Why does atomic emission show separate bright colored lines instead of a continuous rainbow?",
            questionAr = "لماذا يظهر طيف الانبعاث الذري على هيئة خطوط منفصلة وليس طيفاً مستمراً كقوس قزح؟",
            optionsEn = "Electron energies are quantized into discrete levels, so only exact ΔE photons emit|The prism is cracked|Atoms absorb all colors forever|Protons jump outside the atom",
            optionsAr = "لأن طاقة الإلكترونات مكماة في مدارات محددة فلا تصدر إلا فوتونات بفروق ΔE ثابتة|لأن المنشور مكسور|لأن الذرة تمتص كل الألوان|لأن البروتونات تقفز",
            correctAnswer = "0",
            explanationEn = "Bohr's quantum shells restrict transitions to fixed energy steps.",
            explanationAr = "تكميم مستويات الطاقة يحصر الانتقالات في قيم ΔE محددة، فتظهر خطوط مفردة."
        ),
        QuizQuestionEntity(
            id = "q_u1_l4_07", unitId = "unit_1", lessonId = "u1_l4",
            questionType = "SHORT_ANSWER", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "Which color does Lithium (Li⁺) impart to a clean Bunsen burner flame?",
            questionAr = "ما لون اللهب المميز لأملاح الليثيوم (Li⁺)؟",
            optionsEn = "", optionsAr = "", correctAnswer = "red|crimson|crimson red|أحمر|أحمر قرمزي|قرمزي",
            explanationEn = "Lithium salts emit an unmistakable crimson red flame (~671 nm).",
            explanationAr = "تعطي أملاح الليثيوم لوناً أحمر قرمزياً واضحاً."
        ),
        QuizQuestionEntity(
            id = "q_u1_l4_08", unitId = "unit_1", lessonId = "u1_l4",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Fireworks manufacturers mix Strontium/Lithium salts with Potassium Nitrate for:",
            questionAr = "يضيف مصنعو الألعاب النارية أملاح الليثيوم أو السترونشيوم للحصول على:",
            optionsEn = "Bright red aerial bursts via atomic emission|Blue ice crystals|Silent white smoke|Liquid mercury",
            optionsAr = "أضواء حمراء ساطعة عبر الانبعاث الذري|بلورات ثلج زرقاء|دخان أبيض صامت|زئبق سائل",
            correctAnswer = "0",
            explanationEn = "Metal ions excited by combustion heat release signature red wavelengths (Li/Sr).",
            explanationAr = "تثار أيونات الليثيوم والسترونشيوم بالحرارة فتطلق طيفاً أحمر زاهياً."
        ),
        QuizQuestionEntity(
            id = "q_u1_l4_09", unitId = "unit_1", lessonId = "u1_l4",
            questionType = "ORDERING", difficultyLevel = "HARD", dokLevel = "DOK3",
            questionEn = "Order visible spectral light from LOWEST photon energy to HIGHEST photon energy: (1) Violet 410 nm  (2) Green 520 nm  (3) Red 660 nm",
            questionAr = "رتّب ألوان الطيف من الأقل طاقة للفوتون إلى الأعلى طاقة: (1) بنفسجي 410 nm  (2) أخضر 520 nm  (3) أحمر 660 nm",
            optionsEn = "Red < Green < Violet|Violet < Green < Red|Green < Red < Violet|Red < Violet < Green",
            optionsAr = "أحمر < أخضر < بنفسجي|بنفسجي < أخضر < أحمر|أخضر < أحمر < بنفسجي|أحمر < بنفسجي < أخضر",
            correctAnswer = "0",
            explanationEn = "Longer wavelength Red has lowest energy; shorter wavelength Violet has highest energy.",
            explanationAr = "الأحمر أطول موجة وأقل طاقة، والبنفسجي أقصر موجة وأعلى طاقة."
        ),

        // --- u1_l5: Periodic Families, Ions & Octet Reactivity (10 new) ---
        QuizQuestionEntity(
            id = "q_u1_l5_01", unitId = "unit_1", lessonId = "u1_l5",
            questionType = "MCQ", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "What characteristic ion charge do Group 1 Alkali Metals (Li, Na, K) form?",
            questionAr = "ما شحنة الأيون المستقر التي تكوّنها فلزات المجموعة 1 القلوية (Li, Na, K)؟",
            optionsEn = "+1 cation|+2 cation|-1 anion|0 always",
            optionsAr = "أيون موجب +1|أيون موجب +2|أيون سالب -1|صفر دائماً",
            correctAnswer = "0",
            explanationEn = "Alkali metals have 1 outer electron that they lose readily to form +1 cations.",
            explanationAr = "تفقد الفلزات القلوية إلكترون التكافؤ الوحيد لتكون أيونات +1."
        ),
        QuizQuestionEntity(
            id = "q_u1_l5_02", unitId = "unit_1", lessonId = "u1_l5",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Halogens (F, Cl, Br, I) belong to Group 17. How many electrons do they gain to reach an octet?",
            questionAr = "تقع الهالوجينات (F, Cl, Br, I) في المجموعة 17. كم إلكتروناً تكتسب لتصل لقاعدة الثمانية؟",
            optionsEn = "1 electron (forming X⁻)|2 electrons (forming X²⁻)|7 electrons (forming X⁷⁺)|0 electrons",
            optionsAr = "إلكترون واحد (X⁻)|إلكترونان (X²⁻)|7 إلكترونات|صفر",
            correctAnswer = "0",
            explanationEn = "With 7 valence electrons, gaining 1 electron fills the outer 8-electron shell.",
            explanationAr = "بامتلاكها 7 إلكترونات تكافؤ يكفيها اكتساب إلكترون واحد لتصبح X⁻."
        ),
        QuizQuestionEntity(
            id = "q_u1_l5_03", unitId = "unit_1", lessonId = "u1_l5",
            questionType = "TRUE_FALSE", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "True or False: Oxygen (Group 16) forms an O²⁻ anion by gaining 2 valence electrons.",
            questionAr = "صح أم خطأ: يكوّن الأكسجين (المجموعة 16) أيون الأكسيد O²⁻ باكتساب إلكترونين.",
            optionsEn = "True|False", optionsAr = "صح|خطأ", correctAnswer = "0",
            explanationEn = "Oxygen has 6 valence electrons and gains 2 to achieve Neon's 8-electron octet.",
            explanationAr = "يمتلك الأكسجين 6 إلكترونات في المدار الأخير فيكتسب 2 ليصبح أيون O²⁻."
        ),
        QuizQuestionEntity(
            id = "q_u1_l5_04", unitId = "unit_1", lessonId = "u1_l5",
            questionType = "SHORT_ANSWER", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Predict the chemical formula of the ionic compound formed by Ca²⁺ and F⁻.",
            questionAr = "اكتب الصيغة الكيميائية للمركب الأيوني الناتج من اتحاد أيون الكالسيوم Ca²⁺ مع الفلوريد F⁻.",
            optionsEn = "", optionsAr = "", correctAnswer = "CaF2|caf2|CaF₂",
            explanationEn = "One Ca²⁺ balances two F⁻ ions to give neutral CaF₂.",
            explanationAr = "يتحد أيون Ca²⁺ مع أيونين من F⁻ فتكون الصيغة CaF2."
        ),
        QuizQuestionEntity(
            id = "q_u1_l5_05", unitId = "unit_1", lessonId = "u1_l5",
            questionType = "MCQ", difficultyLevel = "HARD", dokLevel = "DOK3",
            questionEn = "Predict the formula between Magnesium (Group 2) and Phosphorus (Group 15):",
            questionAr = "توقع الصيغة الكيميائية للمركب المتكون من المغنيسيوم (مجموعة 2) والفوسفور (مجموعة 15):",
            optionsEn = "MgP|Mg₂P₃|Mg₃P₂|MgP₂",
            optionsAr = "MgP|Mg₂P₃|Mg₃P₂|MgP₂",
            correctAnswer = "2",
            explanationEn = "Mg forms Mg²⁺ and P forms P³⁻. Crossing charges gives 3 Mg²⁺ (+6) with 2 P³⁻ (-6) → Mg₃P₂.",
            explanationAr = "Mg²⁺ و P³⁻ يتعادلان بنسبة 3:2 فتكون الصيغة Mg₃P₂."
        ),
        QuizQuestionEntity(
            id = "q_u1_l5_06", unitId = "unit_1", lessonId = "u1_l5",
            questionType = "MATCHING", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Match chemical families: [1] Group 1  [2] Group 2  [3] Group 17  [4] Group 18",
            questionAr = "طابق العائلات الكيميائية: [1] مجموعة 1  [2] مجموعة 2  [3] مجموعة 17  [4] مجموعة 18",
            optionsEn = "1-Alkali, 2-Alkaline Earth, 3-Halogens, 4-Noble Gases|1-Halogens, 2-Alkali, 3-Noble, 4-Alkaline Earth|1-Noble, 2-Halogens, 3-Alkali, 4-Metals|1-Metals, 2-Noble, 3-Alkali, 4-Halogens",
            optionsAr = "1-الفلزات القلوية، 2-القلوية الترابية، 3-الهالوجينات، 4-الغازات النبيلة|1-الهالوجينات، 2-القلوية، 3-النبيلة، 4-الترابية|1-النبيلة، 2-الهالوجينات، 3-القلوية، 4-فلزات|1-فلزات، 2-نبيلة، 3-قلوية، 4-هالوجينات",
            correctAnswer = "0",
            explanationEn = "Group 1 = Alkali Metals, Group 2 = Alkaline Earth, Group 17 = Halogens, Group 18 = Noble Gases.",
            explanationAr = "المجموعات 1 و2 و17 و18 هي القلوية والقلوية الترابية والهالوجينات والغازات النبيلة بالترتيب."
        ),
        QuizQuestionEntity(
            id = "q_u1_l5_07", unitId = "unit_1", lessonId = "u1_l5",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Why must metallic Sodium be stored submerged under mineral oil in the school prep room?",
            questionAr = "لماذا يُحفظ الصوديوم الفلزي مغموراً تحت الزيت في خزانة المختبر؟",
            optionsEn = "To prevent violent reaction with moisture and oxygen in air|To dissolve Sodium into gas|To make Sodium melt|To increase its molar mass",
            optionsAr = "لمنع تفاعله السريع والخطير مع رطوبة وأكسجين الهواء|لإذابته وتحويله لغاز|لصهره|لزيادة كتلته المولية",
            correctAnswer = "0",
            explanationEn = "Group 1 metals react vigorously with water and air moisture to produce H₂ gas and heat.",
            explanationAr = "يتفاعل الصوديوم بشدة مع الماء والرطوبة منتجاً غاز الهيدروجين وحرارة عالية."
        ),
        QuizQuestionEntity(
            id = "q_u1_l5_08", unitId = "unit_1", lessonId = "u1_l5",
            questionType = "ORDERING", difficultyLevel = "HARD", dokLevel = "DOK3",
            questionEn = "Order Group 1 alkali metals from LEAST reactive with water to MOST reactive: (1) K  (2) Li  (3) Na",
            questionAr = "رتّب شدة تفاعل الفلزات القلوية مع الماء من الأقل نشاطاً إلى الأكثر نشاطاً: (1) K  (2) Li  (3) Na",
            optionsEn = "Li < Na < K|K < Na < Li|Na < Li < K|Li < K < Na",
            optionsAr = "Li < Na < K|K < Na < Li|Na < Li < K|Li < K < Na",
            correctAnswer = "0",
            explanationEn = "Larger atoms down Group 1 lose their outer valence electron faster, making K much more reactive than Li.",
            explanationAr = "يزداد النشاط بالاتجاه لأسفل المجموعة لسهولة فقدان الإلكترون البعيد، لذا Li < Na < K."
        ),
        QuizQuestionEntity(
            id = "q_u1_l5_09", unitId = "unit_1", lessonId = "u1_l5",
            questionType = "MCQ", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "Which particle count differentiates a Neutral Nitrogen atom (N) from a Nitride anion (N³⁻)?",
            questionAr = "ما الفرق في عدد الجسيمات بين ذرة النيتروجين المتعادلة N وأيون النيتريد N³⁻؟",
            optionsEn = "N³⁻ has 3 extra electrons (10 e⁻ vs 7 e⁻)|N³⁻ lost 3 protons|N³⁻ gained 3 neutrons|No difference",
            optionsAr = "يمتلك N³⁻ ثلاثة إلكترونات إضافية (10 مقابل 7)|فقد 3 بروتونات|اكتسب 3 نيوترونات|لا فرق",
            correctAnswer = "0",
            explanationEn = "Anions form solely by gaining electrons while proton count stays Z = 7.",
            explanationAr = "يتكون الأيون السالب باكتساب إلكترونات فقط بينما يبقى عدد البروتونات ثابتاً."
        ),
        QuizQuestionEntity(
            id = "q_u1_l5_10", unitId = "unit_1", lessonId = "u1_l5",
            questionType = "MCQ", difficultyLevel = "HARD", dokLevel = "DOK3",
            questionEn = "An unknown element E reacts gently with water to form E(OH)₂ and turns red litmus blue. To which group does E belong?",
            questionAr = "عنصر مجهول E يتفاعل مع الماء مكوناً E(OH)₂ ويزرّق ورقة عباد الشمس. إلى أي مجموعة ينتمي؟",
            optionsEn = "Group 2 (Alkaline Earth, forms E²⁺)|Group 17 (Halogen)|Group 18 (Noble Gas)|Group 1 (forms E⁺)",
            optionsAr = "المجموعة 2 (القلوية الترابية E²⁺)|المجموعة 17|المجموعة 18|المجموعة 1",
            correctAnswer = "0",
            explanationEn = "Formula E(OH)₂ shows E carries a +2 oxidation state, characteristic of Group 2.",
            explanationAr = "الصيغة E(OH)₂ تدل على تكافؤ ثنائي (+2) يميز عناصر المجموعة الثانية."
        ),

        // ==================== UNIT 2 (44 new + 11 existing = 55) ====================
        // --- u2_l1: Ionic vs Covalent Bonding (9 new) ---
        QuizQuestionEntity(
            id = "q_u2_l1_01", unitId = "unit_2", lessonId = "u2_l1",
            questionType = "MCQ", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "How do two nonmetal atoms (like H and Cl) form a covalent bond?",
            questionAr = "كيف تتكون الرابطة التساهمية بين ذرتي لافلز مثل H و Cl؟",
            optionsEn = "By sharing a pair of valence electrons|By transferring protons|By melting into a metal sea|By losing their nuclei",
            optionsAr = "بالمشاركة بزوج من إلكترونات التكافؤ|بانتقال البروتونات|بالانصهار في بحر إلكترونات|بفقدان النواة",
            correctAnswer = "0",
            explanationEn = "Covalent bonds arise when nonmetal atoms share electron pairs to complete their octets/duplets.",
            explanationAr = "تعتمد الرابطة التساهمية على تشارك أزواج الإلكترونات بين ذرات اللافلزات."
        ),
        QuizQuestionEntity(
            id = "q_u2_l1_02", unitId = "unit_2", lessonId = "u2_l1",
            questionType = "TRUE_FALSE", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "True or False: Potassium Fluoride (KF) is held together by electrostatic attraction between K⁺ and F⁻ ions.",
            questionAr = "صح أم خطأ: يرتبط فلوريد البوتاسيوم KF بتجاذب كهربائي ساكن بين أيونات K⁺ و F⁻.",
            optionsEn = "True|False", optionsAr = "صح|خطأ", correctAnswer = "0",
            explanationEn = "K (metal) transfers 1 electron to F (nonmetal), creating oppositely charged ions.",
            explanationAr = "يفقد البوتاسيوم الفلزي إلكتروناً للفلور اللافلزي فتنشأ رابطة أيونية متجاذبة."
        ),
        QuizQuestionEntity(
            id = "q_u2_l1_03", unitId = "unit_2", lessonId = "u2_l1",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Which list contains ONLY covalent molecular compounds?",
            questionAr = "أي قائمة تحتوي على مركبات تساهمية جزيئية فقط؟",
            optionsEn = "CO₂, NH₃, CH₄, H₂O|NaCl, KBr, CaO, MgF₂|NaCl, H₂O, Fe, Cu|Al₂O₃, LiF, HCl, MgO",
            optionsAr = "CO₂, NH₃, CH₄, H₂O|NaCl, KBr, CaO, MgF₂|NaCl, H₂O, Fe, Cu|Al₂O₃, LiF, HCl, MgO",
            correctAnswer = "0",
            explanationEn = "Every formula in CO₂, NH₃, CH₄, and H₂O pairs nonmetals exclusively.",
            explanationAr = "جميعها مكونة من لافلزات فقط لذا روابطها تساهمية."
        ),
        QuizQuestionEntity(
            id = "q_u2_l1_04", unitId = "unit_2", lessonId = "u2_l1",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "How many total shared electrons exist inside a double covalent bond (like O=O in O₂)?",
            questionAr = "كم عدد الإلكترونات المشتركة في الرابطة التساهمية الثنائية (مثل O=O في جزيء الأكسجين)؟",
            optionsEn = "2 electrons (1 pair)|4 electrons (2 pairs)|6 electrons (3 pairs)|8 electrons",
            optionsAr = "إلكترونان (زوج واحد)|4 إلكترونات (زوجان)|6 إلكترونات (3 أزواج)|8 إلكترونات",
            correctAnswer = "1",
            explanationEn = "A single bond shares 2 e⁻, a double bond shares 4 e⁻, and a triple bond shares 6 e⁻.",
            explanationAr = "الرابطة الأحادية تشارك بزوج واحد (2)، والثنائية بزوجين (4 إلكترونات)."
        ),
        QuizQuestionEntity(
            id = "q_u2_l1_05", unitId = "unit_2", lessonId = "u2_l1",
            questionType = "SHORT_ANSWER", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Write the chemical formula for Aluminum Oxide formed from Al³⁺ and O²⁻.",
            questionAr = "اكتب الصيغة الكيميائية لأكسيد الألومنيوم الناتج من Al³⁺ و O²⁻.",
            optionsEn = "", optionsAr = "", correctAnswer = "Al2O3|al2o3|Al₂O₃",
            explanationEn = "2 Al³⁺ (+6) balance 3 O²⁻ (-6) → Al₂O₃.",
            explanationAr = "أيونان Al³⁺ (+6) يتعادلان مع 3 أيونات O²⁻ (-6) فتنتج Al2O3."
        ),
        QuizQuestionEntity(
            id = "q_u2_l1_06", unitId = "unit_2", lessonId = "u2_l1",
            questionType = "FILL_BLANK", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "Fill the blank: Most main-group atoms bond until they surround themselves with 8 valence electrons, known as the ______ rule.",
            questionAr = "أكمل الفراغ: تميل الذرات للارتباط حتى تصل إلى 8 إلكترونات في غلاف التكافؤ وفق قاعدة ______.",
            optionsEn = "", optionsAr = "", correctAnswer = "octet|Octet|الثمانية|ثمانية",
            explanationEn = "The Octet Rule explains noble-gas valence stability (except H/He which seek 2).",
            explanationAr = "تسمى قاعدة الثمانية لأن غلاف التكافؤ يستقر بثمانية إلكترونات."
        ),
        QuizQuestionEntity(
            id = "q_u2_l1_07", unitId = "unit_2", lessonId = "u2_l1",
            questionType = "MCQ", difficultyLevel = "HARD", dokLevel = "DOK3",
            questionEn = "Which molecule contains a TRIPLE covalent bond (6 shared electrons) between its two atoms?",
            questionAr = "أي جزيء يحتوي على رابطة تساهمية ثلاثية (6 إلكترونات مشتركة) بين ذرتيه؟",
            optionsEn = "Nitrogen gas N₂|Chlorine gas Cl₂|Hydrogen gas H₂|Oxygen gas O₂",
            optionsAr = "غاز النيتروجين N₂|غاز الكلور Cl₂|غاز الهيدروجين H₂|غاز الأكسجين O₂",
            correctAnswer = "0",
            explanationEn = "Two N atoms (5 valence e⁻ each) share 3 pairs (N≡N) so each achieves a full octet.",
            explanationAr = "تتشارك ذرتا النيتروجين 3 أزواج من الإلكترونات (N≡N) للوصول للثمانية، مما يجعل N₂ خاملاً نسبياً."
        ),
        QuizQuestionEntity(
            id = "q_u2_l1_08", unitId = "unit_2", lessonId = "u2_l1",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Polyatomic ions like Sulfate SO₄²⁻ inside Calcium Sulfate (CaSO₄) exhibit:",
            questionAr = "الأيون متعدد الذرات مثل الكبريتات SO₄²⁻ في ملح CaSO₄ يتميز بوجود:",
            optionsEn = "Covalent bonds inside SO₄²⁻ AND ionic bonding to Ca²⁺|Only metallic bonds|No chemical bonds|Nuclear fusion",
            optionsAr = "روابط تساهمية داخل SO₄²⁻ ورابطة أيونية مع Ca²⁺|روابط فلزية فقط|بلا روابط|اندماج نووي",
            correctAnswer = "0",
            explanationEn = "Polyatomic ions hold together internally by covalent bonds and bond ionically to counter-ions.",
            explanationAr = "داخل المجموعة الذرية تكون الروابط تساهمية، ومع الكاتيون Ca²⁺ تكون الرابطة أيونية."
        ),
        QuizQuestionEntity(
            id = "q_u2_l1_09", unitId = "unit_2", lessonId = "u2_l1",
            questionType = "ORDERING", difficultyLevel = "HARD", dokLevel = "DOK3",
            questionEn = "Order carbon–carbon bond lengths from LONGEST to SHORTEST: (1) C≡C triple  (2) C=C double  (3) C–C single",
            questionAr = "رتّب طول الرابطة الكربونية من الأطول إلى الأقصر: (1) C≡C ثلاثية  (2) C=C ثنائية  (3) C–C أحادية",
            optionsEn = "C–C > C=C > C≡C|C≡C > C=C > C–C|C=C > C–C > C≡C|C–C > C≡C > C=C",
            optionsAr = "C–C > C=C > C≡C|C≡C > C=C > C–C|C=C > C–C > C≡C|C–C > C≡C > C=C",
            correctAnswer = "0",
            explanationEn = "More shared electron pairs pull the two carbon nuclei closer, making triple bonds shortest and strongest.",
            explanationAr = "كلما زاد عدد أزواج الإلكترونات المشتركة زاد الجذب وقصر طول الرابطة: الأحادية أطول ثم الثنائية ثم الثلاثية."
        ),

        // --- u2_l2: Lewis Structures & VSEPR 3D Geometry (9 new) ---
        QuizQuestionEntity(
            id = "q_u2_l2_01", unitId = "unit_2", lessonId = "u2_l2",
            questionType = "MCQ", difficultyLevel = "EASY", dokLevel = "DOK1", visualAssetId = "vis_vsepr",
            questionEn = "Diagram [VSEPR]: What is the geometry and bond angle of BF₃ (3 bonding pairs, 0 lone pairs)?",
            questionAr = "المخطط [VSEPR]: ما الشكل الهندسي ومقدار الزاوية لجزيء BF₃ (3 أزواج رابطة، 0 أزواج حرة)؟",
            optionsEn = "Trigonal Planar, 120°|Linear, 180°|Bent, 104.5°|Tetrahedral, 109.5°",
            optionsAr = "مثلث مستوٍ، 120°|خطي، 180°|منحنٍ، 104.5°|رباعي الأوجه، 109.5°",
            correctAnswer = "0",
            explanationEn = "Three electron domains spread evenly in a plane at 120°.",
            explanationAr = "ثلاثة أزواج رابطة دون أزواج حرة تتوزع في مستوى واحد بزاوية 120°."
        ),
        QuizQuestionEntity(
            id = "q_u2_l2_02", unitId = "unit_2", lessonId = "u2_l2",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2", visualAssetId = "vis_vsepr",
            questionEn = "Ammonia (NH₃) has 3 N–H bonds and 1 lone pair on Nitrogen. Predict its molecular geometry:",
            questionAr = "تمتلك الأمونيا NH₃ ثلاث روابط و زوجاً غير رابطاً واحداً على النيتروجين. ما شكلها الجزيئي؟",
            optionsEn = "Trigonal Pyramidal (~107°)|Linear (180°)|Trigonal Planar (120°)|Octahedral (90°)",
            optionsAr = "هرم ثلاثي (~107°)|خطي (180°)|مثلث مستوٍ (120°)|ثماني الأوجه (90°)",
            correctAnswer = "0",
            explanationEn = "1 lone pair pushes the 3 N–H bonds downward into a Trigonal Pyramid at 107°.",
            explanationAr = "يدفع الزوج غير الرابط الروابط الثلاث لأسفل ليكون الشكل هرمياً ثلاثياً بزاوية ~107°."
        ),
        QuizQuestionEntity(
            id = "q_u2_l2_03", unitId = "unit_2", lessonId = "u2_l2",
            questionType = "ORDERING", difficultyLevel = "HARD", dokLevel = "DOK3", visualAssetId = "vis_vsepr",
            questionEn = "Order bond angles from SMALLEST to LARGEST: (1) CH₄ (109.5°)  (2) H₂O (104.5°)  (3) BF₃ (120°)  (4) CO₂ (180°)",
            questionAr = "رتّب زوايا الروابط من الأصغر إلى الأكبر: (1) CH₄  (2) H₂O  (3) BF₃  (4) CO₂",
            optionsEn = "H₂O < CH₄ < BF₃ < CO₂|CO₂ < BF₃ < CH₄ < H₂O|CH₄ < H₂O < BF₃ < CO₂|H₂O < BF₃ < CH₄ < CO₂",
            optionsAr = "H₂O < CH₄ < BF₃ < CO₂|CO₂ < BF₃ < CH₄ < H₂O|CH₄ < H₂O < BF₃ < CO₂|H₂O < BF₃ < CH₄ < CO₂",
            correctAnswer = "0",
            explanationEn = "104.5° (H₂O) < 109.5° (CH₄) < 120° (BF₃) < 180° (CO₂).",
            explanationAr = "الترتيب الصحيح: 104.5° (الماء) < 109.5° (الميثان) < 120° (BF₃) < 180° (CO₂)."
        ),
        QuizQuestionEntity(
            id = "q_u2_l2_04", unitId = "unit_2", lessonId = "u2_l2",
            questionType = "TRUE_FALSE", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "True or False: Lone pairs occupy more angular space and repel stronger than bonding electron pairs.",
            questionAr = "صح أم خطأ: تشغل الأزواج غير الرابطة حيزاً أكبر وتتنافر بقوة أشد من الأزواج الرابطة.",
            optionsEn = "True|False", optionsAr = "صح|خطأ", correctAnswer = "0",
            explanationEn = "Lone-pair–lone-pair repulsion > lone-pair–bond > bond–bond, explaining why H₂O compresses to 104.5°.",
            explanationAr = "تنافر الأزواج الحرة أكبر لأنها تخضع لنواة واحدة فقط فتضغط الزاوية بين الروابط."
        ),
        QuizQuestionEntity(
            id = "q_u2_l2_05", unitId = "unit_2", lessonId = "u2_l2",
            questionType = "SHORT_ANSWER", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "How many total valence electrons are drawn in the Lewis dot structure of Methane (CH₄)?",
            questionAr = "كم مجموع إلكترونات التكافؤ المرسومة في تركيب لويس لجزيء الميثان (CH₄)؟",
            optionsEn = "", optionsAr = "", correctAnswer = "8",
            explanationEn = "Carbon contributes 4 + four Hydrogens contribute 4 = 8 total valence electrons.",
            explanationAr = "الكربون (4) + 4 هيدروجين (4) = 8 إلكترونات تكافؤ."
        ),
        QuizQuestionEntity(
            id = "q_u2_l2_06", unitId = "unit_2", lessonId = "u2_l2",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "How many lone pairs sit on the Carbon atom in a Carbon Dioxide (O=C=O) Lewis structure?",
            questionAr = "كم عدد الأزواج غير الرابطة على ذرة الكربون المركزية في جزيء O=C=O؟",
            optionsEn = "0 lone pairs|1 lone pair|2 lone pairs|4 lone pairs",
            optionsAr = "صفر (0)|زوج واحد (1)|زوجان (2)|4 أزواج",
            correctAnswer = "0",
            explanationEn = "All 4 of Carbon's valence electrons form two double bonds, leaving 0 lone pairs on C.",
            explanationAr = "استُخدمت إلكترونات الكربون الأربعة كلها في الرابطتين الثنائيتين فلا توجد أزواج حرة عليه."
        ),
        QuizQuestionEntity(
            id = "q_u2_l2_07", unitId = "unit_2", lessonId = "u2_l2",
            questionType = "FILL_BLANK", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "Fill the blank: VSEPR theory stands for Valence Shell Electron Pair ______.",
            questionAr = "أكمل الفراغ: تقوم نظرية VSEPR على مبدأ ______ أزواج إلكترونات غلاف التكافؤ.",
            optionsEn = "", optionsAr = "", correctAnswer = "Repulsion|repulsion|تنافر|التنافر",
            explanationEn = "Valence Shell Electron Pair Repulsion minimizes repulsions around central atoms.",
            explanationAr = "ترتكز النظرية على تقليل التنافر بين أزواج الإلكترونات حول الذرة المركزية."
        ),
        QuizQuestionEntity(
            id = "q_u2_l2_08", unitId = "unit_2", lessonId = "u2_l2",
            questionType = "MCQ", difficultyLevel = "HARD", dokLevel = "DOK3",
            questionEn = "Predict the shape and polarity of H₂S (Sulfur is directly under Oxygen in Group 16):",
            questionAr = "توقع الشكل الجزيئي والقطبية لجزيء كبريتيد الهيدروجين H₂S (الكبريت تحت الأكسجين بالمجموعة 16):",
            optionsEn = "Bent (~92°–104°) and polar|Linear (180°) and nonpolar|Tetrahedral (109.5°) and nonpolar|Trigonal planar",
            optionsAr = "منحنٍ وقطبي|خطي 180° وغير قطبي|رباعي الأوجه غير قطبي|مثلث مستوٍ",
            correctAnswer = "0",
            explanationEn = "Like Oxygen, Sulfur has 6 valence electrons: 2 single H–S bonds + 2 lone pairs → Bent shape.",
            explanationAr = "مثل الماء يمتلك الكبريت زوجين حرين ورابطتين أحاديتين فيكون شكله منحنياً وقطبياً."
        ),
        QuizQuestionEntity(
            id = "q_u2_l2_09", unitId = "unit_2", lessonId = "u2_l2",
            questionType = "MATCHING", difficultyLevel = "MEDIUM", dokLevel = "DOK2", visualAssetId = "vis_vsepr",
            questionEn = "Match molecule to VSEPR angle: [1] CO₂  [2] BF₃  [3] CH₄  [4] H₂O",
            questionAr = "طابق الجزيء بزاويته: [1] CO₂  [2] BF₃  [3] CH₄  [4] H₂O",
            optionsEn = "1-180°, 2-120°, 3-109.5°, 4-104.5°|1-104.5°, 2-180°, 3-120°, 4-109.5°|1-120°, 2-109.5°, 3-180°, 4-90°|1-109.5°, 2-104.5°, 3-120°, 4-180°",
            optionsAr = "1-180°، 2-120°، 3-109.5°، 4-104.5°|1-104.5°، 2-180°، 3-120°، 4-109.5°|1-120°، 2-109.5°، 3-180°، 4-90°|1-109.5°، 2-104.5°، 3-120°، 4-180°",
            correctAnswer = "0",
            explanationEn = "Linear=180°, Trigonal Planar=120°, Tetrahedral=109.5°, Bent=104.5°.",
            explanationAr = "خطي 180°، مثلث مستوٍ 120°، رباعي الأوجه 109.5°، ومنحنٍ 104.5°."
        ),

        // --- u2_l3: Metallic Bonding & Intermolecular Forces (9 new) ---
        QuizQuestionEntity(
            id = "q_u2_l3_01", unitId = "unit_2", lessonId = "u2_l3",
            questionType = "MCQ", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "Why are metals ductile (can be drawn into wires) and malleable (hammered into sheets)?",
            questionAr = "لماذا يسهل طرق الفلزات وسحبها على شكل أسلاك دون أن تنكسر؟",
            optionsEn = "Mobile sea electrons act as a flexible cushion as cation layers slide|Ionic crystals dissolve in air|Metals contain hydrogen bonds|Atoms freeze into squares",
            optionsAr = "لأن بحر الإلكترونات الحرة يحافظ على التجاذب أثناء انزلاق طبقات الأيونات|لأنها تذوب في الهواء|لأنها تحوي روابط هيدروجينية|لأنها غير موصلة",
            correctAnswer = "0",
            explanationEn = "Non-directional metallic bonding adapts immediately when positive ion rows slide past each other.",
            explanationAr = "انزلاق طبقات الكاتيونات داخل بحر الإلكترونات يحافظ على الترابط دون تنافر كالبلورات الأيونية."
        ),
        QuizQuestionEntity(
            id = "q_u2_l3_02", unitId = "unit_2", lessonId = "u2_l3",
            questionType = "ORDERING", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Rank intermolecular forces from WEAKEST to STRONGEST for small molecules: (1) H-Bonding  (2) London Dispersion  (3) Dipole-Dipole",
            questionAr = "رتّب قوى التجاذب بين الجزيئات من الأضعف إلى الأقوى: (1) الهيدروجينية  (2) تشتت لندن  (3) ثنائية القطب",
            optionsEn = "London Dispersion < Dipole-Dipole < H-Bonding|H-Bonding < Dipole-Dipole < London|Dipole-Dipole < London < H-Bonding|H-Bonding < London < Dipole-Dipole",
            optionsAr = "تشتت لندن < ثنائية القطب < الهيدروجينية|الهيدروجينية < ثنائية القطب < لندن|ثنائية القطب < لندن < الهيدروجينية|الهيدروجينية < لندن < ثنائية القطب",
            correctAnswer = "0",
            explanationEn = "For comparable molar masses: London Dispersion < Dipole-Dipole < Hydrogen Bonding.",
            explanationAr = "للجزيئات متقاربة الكتلة: قوى لندن الأضعف، ثم ثنائية القطب، والأقوى هي الرابطة الهيدروجينية."
        ),
        QuizQuestionEntity(
            id = "q_u2_l3_03", unitId = "unit_2", lessonId = "u2_l3",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "To form Hydrogen Bonds between identical molecules, Hydrogen must bond covalently to:",
            questionAr = "لكي تتكون روابط هيدروجينية بين الجزيئات يجب أن يرتبط الهيدروجين تساهمياً بأحد العناصر:",
            optionsEn = "N, O, or F|C, S, or P|Na, K, or Ca|He, Ne, or Ar",
            optionsAr = "N أو O أو F|C أو S أو P|Na أو K أو Ca|He أو Ne أو Ar",
            correctAnswer = "0",
            explanationEn = "Small highly electronegative Nitrogen, Oxygen, or Fluorine create intense δ⁺H attractions.",
            explanationAr = "الذرات الصغيرة عالية السالبية (النيتروجين والأكسجين والفلور) فقط هي التي تصنع روابط هيدروجينية قوية."
        ),
        QuizQuestionEntity(
            id = "q_u2_l3_04", unitId = "unit_2", lessonId = "u2_l3",
            questionType = "MCQ", difficultyLevel = "HARD", dokLevel = "DOK3",
            questionEn = "Why does Ethanol (CH₃CH₂OH, bp 78°C) have a higher boiling point than Dimethyl Ether (CH₃OCH₃, bp -24°C)?",
            questionAr = "لماذا يغلي الإيثانول (78°م) عند درجة أعلى بكثير من ثنائي ميثيل إيثر (-24°م) رغم تساوي الصيغة الجزيئية؟",
            optionsEn = "Ethanol contains an –OH group forming strong Hydrogen Bonds|Ether is ionic|Ethanol has double the molar mass|Ether is a metal",
            optionsAr = "الإيثانول يحوي مجموعة –OH فتتشكل بين جزيئاته روابط هيدروجينية قوية|الإيثر أيوني|الإيثانول كتلته المولية مضاعفة|الإيثر فلز",
            correctAnswer = "0",
            explanationEn = "Although both are C₂H₆O, only ethanol has O–H for intermolecular H-bonding.",
            explanationAr = "يمتلك الإيثانول ذرة H مرتبطة مباشرة بالأكسجين فتتشكل روابط هيدروجينية ترفع درجة الغليان."
        ),
        QuizQuestionEntity(
            id = "q_u2_l3_05", unitId = "unit_2", lessonId = "u2_l3",
            questionType = "FILL_BLANK", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "Fill the blank: Bronze (Cu + Sn) and Steel (Fe + C) are metallic mixtures called ______.",
            questionAr = "أكمل الفراغ: البرونز (نحاس + قصدير) والفولاذ (حديد + كربون) مخاليط فلزية تسمى ______.",
            optionsEn = "", optionsAr = "", correctAnswer = "alloys|Alloys|سبائك|سبيكة|السبائك",
            explanationEn = "Alloys blend metals or carbon into metal lattices to increase strength and corrosion resistance.",
            explanationAr = "السبائك (Alloys) تقوّي البنية البلورية للفلز بتقييد انزلاق الطبقات."
        ),
        QuizQuestionEntity(
            id = "q_u2_l3_06", unitId = "unit_2", lessonId = "u2_l3",
            questionType = "TRUE_FALSE", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "True or False: Boiling liquid water breaks the covalent O–H bonds inside water molecules rather than intermolecular H-bonds.",
            questionAr = "صح أم خطأ: عند غليان الماء تنكسر الروابط التساهمية داخل جزيء H₂O بدلاً من الروابط الهيدروجينية بين الجزيئات.",
            optionsEn = "True|False", optionsAr = "صح|خطأ", correctAnswer = "1",
            explanationEn = "False! Boiling is a physical change overcoming intermolecular H-bonds; intact H₂O molecules escape as steam.",
            explanationAr = "خطأ! الغليان يتغلب على الروابط الهيدروجينية بين الجزيئات فتتبخر جزيئات H₂O كاملة كما هي."
        ),
        QuizQuestionEntity(
            id = "q_u2_l3_07", unitId = "unit_2", lessonId = "u2_l3",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Why do Halogens shift from gas (F₂, Cl₂) → liquid (Br₂) → solid (I₂) down Group 17?",
            questionAr = "لماذا تتدرج الهالوجينات من غاز (F₂, Cl₂) إلى سائل (Br₂) ثم صلب (I₂) بالنزول في المجموعة 17؟",
            optionsEn = "Larger electron clouds increase London dispersion attractions|I₂ becomes an ionic salt|Bromine forms metallic bonds|F₂ has stronger hydrogen bonds",
            optionsAr = "زيادة عدد الإلكترونات وحجم السحابة يرفع قوى تشتت لندن بين الجزيئات|اليود ملح أيوني|البروم رابطته فلزية|الفلور يكون روابط هيدروجينية",
            correctAnswer = "0",
            explanationEn = "Bigger, more polarizable electron clouds in Br₂ and I₂ generate stronger London dispersion forces.",
            explanationAr = "كلما كبرت السحابة الإلكترونية زادت قابلية الاستقطاب وقويت قوى تشتت لندن."
        ),
        QuizQuestionEntity(
            id = "q_u2_l3_08", unitId = "unit_2", lessonId = "u2_l3",
            questionType = "MCQ", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "Which force explains why water beads into rounded droplets on a waxed leaf (surface tension)?",
            questionAr = "ما القوة المسؤولة عن تكوّر قطرات الماء وظاهرة التوتر السطحي العالي له؟",
            optionsEn = "Cohesive Hydrogen Bonding between H₂O molecules|Ionic repulsion|Metallic electron sea|Nuclear attraction",
            optionsAr = "قوى التماسك عبر الروابط الهيدروجينية بين جزيئات الماء|التنافر الأيوني|بحر الإلكترونات|التجاذب النووي",
            correctAnswer = "0",
            explanationEn = "Strong H-bond cohesion pulls surface water molecules inward tightly.",
            explanationAr = "الروابط الهيدروجينية تشد جزيئات السطح نحو الداخل منتجةً توتراً سطحياً عالياً."
        ),
        QuizQuestionEntity(
            id = "q_u2_l3_09", unitId = "unit_2", lessonId = "u2_l3",
            questionType = "MCQ", difficultyLevel = "HARD", dokLevel = "DOK3",
            questionEn = "Why is Steel (Iron + Carbon) significantly harder than pure Iron?",
            questionAr = "لماذا يكون الفولاذ (حديد + كربون) أصلب وأقوى من الحديد النقي؟",
            optionsEn = "Interstitial Carbon atoms wedge between Iron atoms and resist layer sliding|Carbon turns Iron into a gas|Steel removes all valence electrons|Carbon makes Iron radioactive",
            optionsAr = "تدخل ذرات الكربون في الفراغات البينية وتعيق انزلاق طبقات الحديد|يحول الكربون الحديد لغاز|يزيل الكربون الإلكترونات|يجعله مشعاً",
            correctAnswer = "0",
            explanationEn = "Smaller interstitial atoms disrupt regular metal rows so layers cannot slide easily.",
            explanationAr = "وجود ذرات الكربون في الفجوات يعوق انزلاق طبقات الفلز تحت الضغط."
        ),

        // --- u2_l4: Bond Polarity, Electronegativity & Electrolytes (7 new) ---
        QuizQuestionEntity(
            id = "q_u2_l4_01", unitId = "unit_2", lessonId = "u2_l4",
            questionType = "MCQ", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "Classify the H–Cl bond (EN: H = 2.2, Cl = 3.2; ΔEN = 1.0):",
            questionAr = "صنّف الرابطة H–Cl علماً أن السالبية H = 2.2 و Cl = 3.2 (الفرق 1.0):",
            optionsEn = "Polar Covalent (δ⁺H–Clδ⁻)|Nonpolar Covalent|Metallic|Ionic Crystal",
            optionsAr = "تساهمية قطبية (δ⁺H–Clδ⁻)|تساهمية غير قطبية|فلزية|بلورة أيونية",
            correctAnswer = "0",
            explanationEn = "0.4 < ΔEN < 1.8 corresponds to polar covalent sharing skewed toward Cl.",
            explanationAr = "فرق السالبية بين 0.4 و1.8 يعني رابطة تساهمية قطبية تنحاز نحو الكلور."
        ),
        QuizQuestionEntity(
            id = "q_u2_l4_02", unitId = "unit_2", lessonId = "u2_l4",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Which diatomic gas contains a purely NONPOLAR covalent bond (ΔEN = 0)?",
            questionAr = "أي غاز ثنائي الذرة يمتلك رابطة تساهمية غير قطبية تماماً (ΔEN = 0)؟",
            optionsEn = "Cl₂|HCl|CO|NO",
            optionsAr = "Cl₂|HCl|CO|NO",
            correctAnswer = "0",
            explanationEn = "Identical Chlorine atoms attract bonding electrons equally (3.2 - 3.2 = 0).",
            explanationAr = "الذرتان متطابقتان في السالبية الكهربائية لذا التوزيع متماثل تماماً."
        ),
        QuizQuestionEntity(
            id = "q_u2_l4_03", unitId = "unit_2", lessonId = "u2_l4",
            questionType = "TRUE_FALSE", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "True or False: Sugar dissolved in distilled water does NOT light a conductivity bulb because neutral sucrose molecules carry no net charge.",
            questionAr = "صح أم خطأ: محلول السكر في الماء المقطر لا يضيء مصباح التوصيل الكهربائي لأن جزيئات السكروز متعادلة بلا أيونات حرة.",
            optionsEn = "True|False", optionsAr = "صح|خطأ", correctAnswer = "0",
            explanationEn = "Sucrose is a molecular nonelectrolyte that dissolves without dissociating into ions.",
            explanationAr = "السكر مادة لا إلكتروليتية تذوب كجزيئات متعادلة لا توصل التيار الكهربائي."
        ),
        QuizQuestionEntity(
            id = "q_u2_l4_04", unitId = "unit_2", lessonId = "u2_l4",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "If EN(O) = 3.4 and EN(H) = 2.2, which atom holds the partial negative charge δ⁻ in water?",
            questionAr = "بما أن سالبية الأكسجين 3.4 والهيدروجين 2.2، أي ذرة تحمل الشحنة الجزئية السالبة δ⁻ في الماء؟",
            optionsEn = "Oxygen (Oδ⁻)|Hydrogen (Hδ⁻)|Both equal zero|Sodium",
            optionsAr = "الأكسجين (Oδ⁻)|الهيدروجين (Hδ⁻)|كلاهما صفر|الصوديوم",
            correctAnswer = "0",
            explanationEn = "More electronegative Oxygen pulls shared electron density toward itself, gaining δ⁻.",
            explanationAr = "تجذب ذرة الأكسجين الأعلى سالبية الإلكترونات نحوها فتحمل شحنة جزئية سالبة δ⁻."
        ),
        QuizQuestionEntity(
            id = "q_u2_l4_05", unitId = "unit_2", lessonId = "u2_l4",
            questionType = "SHORT_ANSWER", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Calculate ΔEN for a C–O bond given EN(C) = 2.5 and EN(O) = 3.4 (one decimal place).",
            questionAr = "احسب فرق السالبية ΔEN لرابطة C–O إذا كانت سالبية C = 2.5 و O = 3.4.",
            optionsEn = "", optionsAr = "", correctAnswer = "0.9|.9",
            explanationEn = "|3.4 - 2.5| = 0.9 (Polar Covalent).",
            explanationAr = "|3.4 − 2.5| = 0.9 (تساهمية قطبية)."
        ),
        QuizQuestionEntity(
            id = "q_u2_l4_06", unitId = "unit_2", lessonId = "u2_l4",
            questionType = "FILL_BLANK", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "Fill the blank: A substance like NaCl that dissolves into free ions to conduct electric current is called a strong ______.",
            questionAr = "أكمل الفراغ: المادة التي تتفكك في الماء إلى أيونات حرة موصلة للتيار كملح الطعام تسمى ______ قوياً.",
            optionsEn = "", optionsAr = "", correctAnswer = "electrolyte|Electrolyte|إلكتروليت|كهرل",
            explanationEn = "Strong electrolytes dissociate 100% into mobile cations and anions.",
            explanationAr = "الإلكتروليت القوي يتأين كلياً في الماء موصلاً الكهرباء بشدة."
        ),
        QuizQuestionEntity(
            id = "q_u2_l4_07", unitId = "unit_2", lessonId = "u2_l4",
            questionType = "MCQ", difficultyLevel = "HARD", dokLevel = "DOK3",
            questionEn = "Why does a thin stream of water bend toward a negatively charged plastic comb while hexane (C₆H₁₄) falls straight?",
            questionAr = "لماذا ينحني خيط رفيع من الماء نحو مشط بلاستيكي مشحون بينما يسقط الهكسان C₆H₁₄ مستقيماً؟",
            optionsEn = "Water consists of permanent polar dipoles attracted to charges, while hexane is nonpolar|Water is an ionic crystal|Hexane is heavier than lead|Plastic melts water",
            optionsAr = "جزيئات الماء ثنائية القطب دائمة تنجذب للشحنة، بينما الهكسان غير قطبي|الماء بلورة أيونية|الهكسان أثقل من الرصاص|البلاستيك يصهر الماء",
            correctAnswer = "0",
            explanationEn = "Water's permanent molecular dipole aligns δ⁺ hydrogens toward the negative rod.",
            explanationAr = "توجه جزيئات الماء القطبية أقطابها الموجبة δ⁺ نحو المشط السالب فينجذب التيار."
        ),

        // --- u2_l5: Crystal Lattices, Density & Properties of Matter (10 new) ---
        QuizQuestionEntity(
            id = "q_u2_l5_01", unitId = "unit_2", lessonId = "u2_l5",
            questionType = "MCQ", difficultyLevel = "EASY", dokLevel = "DOK1", visualAssetId = "vis_lattice",
            questionEn = "Diagram [Lattice vs Wax]: Why does crystalline NaCl shatter cleanly when struck with a hammer?",
            questionAr = "المخطط [الشبكة البلورية]: لماذا تنكسر بلورة ملح NaCl وتتهشم عند طرقها بمطرقة؟",
            optionsEn = "Shifting one crystal plane aligns + beside + and - beside -, causing sharp electrostatic repulsion|Salt turns into liquid mercury|Metallic electrons evaporate|Covalent rings collapse",
            optionsAr = "انزلاق طبقة يجعل الأيونات المتماثلة (+ أمام + و - أمام -) تتنافر فتنشطر البلورة|يتحول لزئبق|تتبخر الإلكترونات|تنهار الحلقات",
            correctAnswer = "0",
            explanationEn = "Displacing an ionic lattice plane puts like-charged ions adjacent, fracturing the brittle crystal.",
            explanationAr = "انزياح الصفوف الأيونية يضع الشحنات المتشابهة متجاورة فيتولد تنافر يكسر البلورة."
        ),
        QuizQuestionEntity(
            id = "q_u2_l5_02", unitId = "unit_2", lessonId = "u2_l5",
            questionType = "STOICHIOMETRY", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "A brass cylinder has mass m = 42.0 g and displaces 5.0 cm³ of water. Calculate its density:",
            questionAr = "أسطوانة نحاس أصفر كتلتها 42.0 جم وأزاحت 5.0 سم³ من الماء. احسب كثافتها:",
            optionsEn = "8.4 g/cm³|0.12 g/cm³|37.0 g/cm³|210 g/cm³",
            optionsAr = "8.4 جم/سم³|0.12 جم/سم³|37.0 جم/سم³|210 جم/سم³",
            correctAnswer = "0",
            explanationEn = "Density d = m / V = 42.0 g / 5.0 cm³ = 8.4 g/cm³.",
            explanationAr = "الكثافة = الكتلة / الحجم = 42.0 / 5.0 = 8.4 جم/سم³."
        ),
        QuizQuestionEntity(
            id = "q_u2_l5_03", unitId = "unit_2", lessonId = "u2_l5",
            questionType = "MCQ", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "Olive oil (d = 0.91 g/mL) and pure water (d = 1.00 g/mL) are shaken together and settle. Which stays on top and why?",
            questionAr = "عند رجّ زيت الزيتون (0.91 جم/مل) مع الماء (1.00 جم/مل)، أي طبقة تطفو للأعلى ولماذا؟",
            optionsEn = "Oil floats on top because it is less dense and nonpolar (immiscible)|Water floats on top|Both mix into a single clear solution|Oil freezes instantly",
            optionsAr = "يطفو الزيت في الأعلى لأنه أقل كثافة وغير قطبي (لا يمتزج)|يطفو الماء|يمتزجان تماماً|يتجمد الزيت",
            correctAnswer = "0",
            explanationEn = "Nonpolar oil does not mix with polar H₂O and floats because 0.91 < 1.00 g/mL.",
            explanationAr = "الزيت غير قطبي فلا يذوب في الماء القطبي، ويطفو لصغر كثافته."
        ),
        QuizQuestionEntity(
            id = "q_u2_l5_04", unitId = "unit_2", lessonId = "u2_l5",
            questionType = "TRUE_FALSE", difficultyLevel = "MEDIUM", dokLevel = "DOK2", visualAssetId = "vis_lattice",
            questionEn = "True or False: MgO (charges +2/-2) has higher lattice energy and a much higher melting point (~2852 °C) than NaCl (+1/-1, 801 °C).",
            questionAr = "صح أم خطأ: طاقة الشبكة البلورية ودرجة انصهار MgO (+2/-2) أعلى بكثير من NaCl (+1/-1).",
            optionsEn = "True|False", optionsAr = "صح|خطأ", correctAnswer = "0",
            explanationEn = "Doubling ionic charges dramatically boosts Coulombic lattice attraction, raising melting point.",
            explanationAr = "تضاعف شحنات الأيونات يضاعف قوة الجذب في الشبكة البلورية فترتفع درجة الانصهار."
        ),
        QuizQuestionEntity(
            id = "q_u2_l5_05", unitId = "unit_2", lessonId = "u2_l5",
            questionType = "FILL_BLANK", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Fill the blank: The solubility rule stating polar solvents dissolve polar/ionic solutes is 'like dissolves ______'.",
            questionAr = "أكمل الفراغ: القاعدة الكيميائية التي تفسر ذوبان القطبي في القطبي وغير القطبي في غير القطبي هي: الشبيه يذيب ______.",
            optionsEn = "", optionsAr = "", correctAnswer = "like|Like|الشبيه|شبيهه|المماثل",
            explanationEn = "'Like dissolves like' explains why ionic NaCl dissolves in polar water while wax dissolves in hexane.",
            explanationAr = "قاعدة 'الشبيه يذيب الشبيه' تفسر ذوبانية المواد القطبية والأيونية في المذيبات القطبية."
        ),
        QuizQuestionEntity(
            id = "q_u2_l5_06", unitId = "unit_2", lessonId = "u2_l5",
            questionType = "SHORT_ANSWER", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "What mass in grams does 25.0 mL of Ethanol occupy if its density is 0.79 g/mL? (Give exact number with 2 decimals)",
            questionAr = "كم تبلغ كتلة 25.0 مل من الإيثانول بالجرام إذا كانت كثافته 0.79 جم/مل؟",
            optionsEn = "", optionsAr = "", correctAnswer = "19.75",
            explanationEn = "m = d × V = 0.79 × 25.0 = 19.75 g.",
            explanationAr = "الكتلة = الكثافة × الحجم = 0.79 × 25.0 = 19.75 جم."
        ),
        QuizQuestionEntity(
            id = "q_u2_l5_07", unitId = "unit_2", lessonId = "u2_l5",
            questionType = "MCQ", difficultyLevel = "HARD", dokLevel = "DOK3",
            questionEn = "Three unlabeled white powders are tested: Sample A melts at 62 °C and won't conduct in water; B melts at 801 °C and conducts brightly when dissolved; C melts at 186 °C, dissolves in water, and doesn't light the bulb. Identify A, B, C:",
            questionAr = "ثلاثة مساحيق بيضاء: A ينصهر عند 62°م ولا يذوب، B ينصهر عند 801°م ويوصل الكهرباء بقوة في الماء، C ينصهر عند 186°م ويذوب دون توصيل. ما هي بالترتيب؟",
            optionsEn = "A=Paraffin Wax, B=NaCl Salt, C=Sucrose Sugar|A=NaCl, B=Wax, C=Sugar|A=Sugar, B=NaCl, C=Wax|A=Iron, B=Sugar, C=NaCl",
            optionsAr = "A=شمع، B=ملح NaCl، C=سكر|A=ملح، B=شمع، C=سكر|A=سكر، B=ملح، C=شمع|A=حديد، B=سكر، C=ملح",
            correctAnswer = "0",
            explanationEn = "Nonpolar wax melts low & insoluble; Ionic NaCl melts high & conducts; Polar covalent sugar dissolves as neutral molecules.",
            explanationAr = "الشمع غير قطبي (انصهار منخفض)، والملح أيوني (انصهار عالٍ وإلكتروليت)، والسكر تساهمي قطبي يذوب دون تأين."
        ),
        QuizQuestionEntity(
            id = "q_u2_l5_08", unitId = "unit_2", lessonId = "u2_l5",
            questionType = "MCQ", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "Which pair of liquids is completely IMMISCIBLE (forms two separate layers)?",
            questionAr = "أي زوج من السوائل غير ممتزج ويشكّل طبقتين منفصلتين عند المزج؟",
            optionsEn = "Water and Cooking Oil|Water and Vinegar|Water and Ethanol|Water and Food Coloring",
            optionsAr = "الماء وزيت الطبخ|الماء والخل|الماء والإيثانول|الماء وملون الطعام",
            correctAnswer = "0",
            explanationEn = "Nonpolar oil droplets cannot H-bond strongly with water, separating into two immiscible phases.",
            explanationAr = "الزيت غير قطبي والماء قطبي لذا ينفصلان في طبقتين متمايزتين."
        ),
        QuizQuestionEntity(
            id = "q_u2_l5_09", unitId = "unit_2", lessonId = "u2_l5",
            questionType = "ORDERING", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Order density tower layers from TOP (least dense) to BOTTOM (most dense): (1) Honey 1.42  (2) Water 1.00  (3) Oil 0.85",
            questionAr = "رتّب طبقات برج الكثافة من الأعلى إلى الأسفل: (1) عسل 1.42  (2) ماء 1.00  (3) زيت 0.85",
            optionsEn = "Oil (top) → Water → Honey (bottom)|Honey → Water → Oil|Water → Oil → Honey|Oil → Honey → Water",
            optionsAr = "زيت (أعلى) → ماء → عسل (أسفل)|عسل → ماء → زيت|ماء → زيت → عسل|زيت → عسل → ماء",
            correctAnswer = "0",
            explanationEn = "Lowest density floats at the top (0.85 < 1.00 < 1.42 g/mL).",
            explanationAr = "الأقل كثافة يطفو في القمة والأثقل يستقر في القاع: زيت ← ماء ← عسل."
        ),
        QuizQuestionEntity(
            id = "q_u2_l5_10", unitId = "unit_2", lessonId = "u2_l5",
            questionType = "MCQ", difficultyLevel = "HARD", dokLevel = "DOK3",
            questionEn = "Why does Diamond (pure Carbon network) have a melting point above 3500 °C while Dry Ice (CO₂) sublimes at -78 °C?",
            questionAr = "لماذا ينصهر الألماس فوق 3500°م بينما يتسامى الجليد الجاف CO₂ عند -78°م رغم أن كليهما تساهمي؟",
            optionsEn = "Diamond links every C atom in a continuous 3D covalent network, whereas dry ice has weak forces between discrete CO₂ molecules|Dry ice is an alkali metal|Diamond is an ionic lattice|CO₂ has no electrons",
            optionsAr = "الألماس شبكة تساهمية ثلاثية الأبعاد متصلة أما CO₂ فجزيئات منفصلة بينها قوى ضعيفة|الجليد الجاف فلز|الألماس أيوني|CO₂ بلا إلكترونات",
            correctAnswer = "0",
            explanationEn = "Covalent network solids require breaking true covalent bonds to melt; molecular solids only separate weak intermolecular attractions.",
            explanationAr = "في الألماس نحتاج لكسر روابط تساهمية قوية، بينما في CO₂ نتغلب على قوى لندن الضعيفة بين الجزيئات."
        )
    )
}
