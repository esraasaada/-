package com.example.domain.model

import com.example.data.local.LabReportEntity
import com.example.data.local.LessonEntity
import com.example.data.local.LessonPlanEntity
import com.example.data.local.LocalChatMessageEntity
import com.example.data.local.QuizQuestionEntity
import com.example.data.local.StudentProfileEntity
import com.example.data.local.TeacherAssignmentEntity
import com.example.data.local.TeacherClassEntity
import com.example.data.local.VirtualLabProgressEntity

object ChemSeedDataCatalog {
    val lessons = (listOf(
        // Unit 1: Atomic Structure & Periodic Trends (3 lessons)
        LessonEntity(
            id = "u1_l1", unitId = "unit_1", unitOrder = 1, lessonOrder = 1,
            titleEn = "Subatomic Particles & Isotopes",
            titleAr = "الجسيمات دون الذرية والنظائر",
            objectivesEn = "• Identify protons, neutrons, and electrons by charge and location.\n• Calculate mass number A and neutron count for isotopes.",
            objectivesAr = "• تحديد البروتونات والنيوترونات والإلكترونات من حيث الشحنة والموقع.\n• حساب العدد الكتلي A وعدد النيوترونات للنظائر.",
            vocabularyEn = "Atomic Number (Z) • Mass Number (A) • Isotope • Nucleus",
            vocabularyAr = "العدد الذري (Z) • العدد الكتلي (A) • النظير • النواة",
            summaryEn = "Every atom consists of a dense nucleus (protons & neutrons) surrounded by electrons. Isotopes share atomic number Z but differ in mass number A.",
            summaryAr = "تتكون الذرة من نواة موجبة تحتوي البروتونات والنيوترونات، وتدور حولها الإلكترونات السالبة. النظائر تتفق في العدد الذري وتختلف في العدد الكتلي.",
            contentEn = "An element's identity is determined strictly by its atomic number (Z), the number of protons in its nucleus. In a neutral atom, electrons equal protons.\n\nMass number (A) equals protons plus neutrons (A = Z + N). Isotopes of the same element (such as ¹²C and ¹⁴C) have identical electron counts and chemical properties, differing only in neutron count and mass.",
            contentAr = "تُحدَّد هوية العنصر الكيميائي بعدده الذري (Z) الذي يمثل عدد البروتونات داخل النواة. وفي الذرة المتعادلة كهربائياً يتساوى عدد الإلكترونات مع البروتونات.\n\nأما العدد الكتلي (A) فيساوي مجموع البروتونات والنيوترونات (A = Z + N). نظائر العنصر الواحد تتطابق كيميائياً وتختلف في عدد النيوترونات فقط.",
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
            id = "u1_l2", unitId = "unit_1", unitOrder = 1, lessonOrder = 2,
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
            id = "u1_l3", unitId = "unit_1", unitOrder = 1, lessonOrder = 3,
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

        // Unit 2: Chemical Bonding, Geometry & Forces (3 lessons)
        LessonEntity(
            id = "u2_l1", unitId = "unit_2", unitOrder = 2, lessonOrder = 1,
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
            id = "u2_l2", unitId = "unit_2", unitOrder = 2, lessonOrder = 2,
            titleEn = "Lewis Structures & VSEPR 3D Geometry",
            titleAr = "تراكيب لويس والأشكال الجزيئية VSEPR",
            objectivesEn = "• Identify bonding pairs and lone pairs around central atoms.\n• Predict Linear, Bent, Trigonal Planar, and Tetrahedral shapes.",
            objectivesAr = "• تحديد الأزواج الرابطة وغير الرابطة حول الذرة المركزية.\n• توقع الأشكال الخطية والمنحنية والمستوية ورباعي الأوجه.",
            vocabularyEn = "Lewis Structure • Lone Pair • VSEPR • Bond Angle",
            vocabularyAr = "تركيب لويس • زوج غير رابط • تنافر أزواج التكافؤ • زاوية الرابطة",
            summaryEn = "Electron regions repel maximally around the central atom; lone pairs push harder than bonded atoms, compressing bond angles.",
            summaryAr = "تتنافر مناطق الإلكترونات لأقصى حد حول الذرة المركزية؛ وتضغط الأزواج غير الرابطة زوايا الروابط كما في الماء.",
            contentEn = "CO₂ has two double bonds and zero lone pairs on carbon, making it Linear (180°). H₂O has two O–H bonds plus two lone pairs on oxygen, bending the angle to 104.5°.\n\nCH₄ places four C–H single bonds in a symmetric 3D Tetrahedral arrangement (109.5°), making methane nonpolar.",
            contentAr = "يمتلك ثاني أكسيد الكربون رابطتين ثنائيتين دون أزواج حرة فيأخذ شكلاً خطياً (180°)، بينما يحتوي الماء على زوجين غير رابطين يضغطان الزاوية إلى 104.5°.",
            keyEquation = "CO₂: 180° Linear | H₂O: 104.5° Bent | CH₄: 109.5° Tetrahedral",
            reviewEn = "Quick Review: Count both bonded atoms and lone pairs around the center atom.",
            reviewAr = "مراجعة سريعة: عدّ الذرات المرتبطة والأزواج غير الرابطة حول الذرة المركزية.",
            activityPromptEn = "VSEPR Shape Matcher",
            activityPromptAr = "تحديد الشكل الهندسي",
            activityQuestionEn = "What is the bond angle and shape of a Carbon Dioxide (CO₂) molecule?",
            activityQuestionAr = "ما شكل جزيء ثاني أكسيد الكربون (CO₂) ومقدار زاويته؟",
            activityOptionsEn = "Bent 104.5°|Linear 180°|Tetrahedral 109.5°|Trigonal Planar 120°",
            activityOptionsAr = "منحنٍ 104.5°|خطي 180°|رباعي الأوجه 109.5°|مثلث مستوٍ 120°",
            activityCorrectIndex = 1
        ),
        LessonEntity(
            id = "u2_l3", unitId = "unit_2", unitOrder = 2, lessonOrder = 3,
            titleEn = "Metallic Bonding & Intermolecular Forces",
            titleAr = "الرابطة الفلزية والقوى بين الجزيئات",
            objectivesEn = "• Explain conductivity and malleability via the metallic sea of electrons.\n• Rank London dispersion, dipole-dipole, and hydrogen bonds.",
            objectivesAr = "• تفسير التوصيل والطرق في الفلزات ببحر الإلكترونات.\n• ترتيب القوى البينية ومقارنة درجات الغليان.",
            vocabularyEn = "Sea of Electrons • Alloy • Hydrogen Bond • Dipole-Dipole",
            vocabularyAr = "بحر الإلكترونات • السبيكة • الرابطة الهيدروجينية • ثنائي القطب",
            summaryEn = "Delocalized metallic electrons allow metals to conduct and bend; hydrogen bonding elevates water's boiling point dramatically.",
            summaryAr = "تسمح الإلكترونات الحرة في الفلزات بالتوصيل والطرق، وترفع الروابط الهيدروجينية درجة غليان الماء بشكل ملحوظ.",
            contentEn = "In metallic crystals, positive metal cations sit inside a mobile sea of valence electrons. When hammered, layers slide smoothly without breaking the metallic attraction.\n\nBetween covalent molecules, Hydrogen Bonding (H covalently bound to N, O, or F) is the strongest intermolecular attraction.",
            contentAr = "تنغمس كاتيونات الفلز في بحر من الإلكترونات الحرة فتسمح بالتشكيل والتوصيل. أما بين الجزيئات التساهمية فتكون الرابطة الهيدروجينية (H مع N أو O أو F) الأقوى.",
            keyEquation = "Dispersion < Dipole-Dipole < H-Bond (H–N, H–O, H–F)",
            reviewEn = "Quick Review: Stronger intermolecular forces produce higher boiling points and surface tension.",
            reviewAr = "مراجعة سريعة: كلما زادت قوى التجاذب بين الجزيئات ارتفعت درجة الغليان.",
            activityPromptEn = "Boiling Point Reasoning",
            activityPromptAr = "تحليل درجات الغليان",
            activityQuestionEn = "Why does Water (H₂O, 18 g/mol) boil at 100°C while Methane (CH₄, 16 g/mol) boils at -161°C?",
            activityQuestionAr = "لماذا يغلي الماء عند 100°م بينما يغلي الميثان عند -161°م رغم تقارب الكتلة المولية؟",
            activityOptionsEn = "Water forms ionic bonds|Water forms strong hydrogen bonds|Methane is a metal|Methane has a heavier nucleus",
            activityOptionsAr = "الماء مركب أيوني|الماء يكون روابط هيدروجينية قوية|الميثان فلز|الميثان أثقل نواة",
            activityCorrectIndex = 1
        ),

        // Unit 3: Reactions & Stoichiometry (3 lessons)
        LessonEntity(
            id = "u3_l1", unitId = "unit_3", unitOrder = 3, lessonOrder = 1,
            titleEn = "Balancing Equations & the Mole",
            titleAr = "وزن المعادلات والمول الكيميائي",
            objectivesEn = "• Balance equations using stoichiometric coefficients.\n• Apply Avogadro's number (6.022 × 10²³ particles/mol).",
            objectivesAr = "• وزن المعادلات باستخدام المعاملات.\n• تطبيق عدد أفوجادرو لربط المول بعدد الجسيمات.",
            vocabularyEn = "Conservation of Mass • Coefficient • Mole • Avogadro's Number",
            vocabularyAr = "حفظ الكتلة • المعامل • المول • عدد أفوجادرو",
            summaryEn = "Equations balance atom counts via coefficients; 1 mole equals 6.022 × 10²³ particles.",
            summaryAr = "تتوازن الذرات بتعديل المعاملات، ويحتوي المول الواحد على 6.022 × 10²³ جسيماً.",
            contentEn = "Lavoisier's law states total mass stays constant. Adjust coefficients in front of formulas—never subscripts.\n\nOne mole of any substance counts 6.022 × 10²³ atoms, molecules, or formula units.",
            contentAr = "تُوزن المعادلات بتغيير المعاملات فقط حفاظاً على الكتلة. ويحتوي المول الواحد من أي مادة على 6.022 × 10²³ جسيماً.",
            keyEquation = "2H₂ + O₂ → 2H₂O  |  1 mol = 6.022×10²³",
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
            id = "u3_l2", unitId = "unit_3", unitOrder = 3, lessonOrder = 2,
            titleEn = "Types of Chemical Reactions",
            titleAr = "أنواع التفاعلات الكيميائية الخمسة",
            objectivesEn = "• Distinguish physical vs chemical changes via lab evidence.\n• Classify Synthesis, Decomposition, Single/Double Replacement & Combustion.",
            objectivesAr = "• التمييز بين التغير الفيزيائي والكيميائي.\n• تصنيف تفاعلات الاتحاد والتفكك والإحلال والاحتراق.",
            vocabularyEn = "Synthesis • Decomposition • Single Replacement • Double Replacement • Precipitate",
            vocabularyAr = "اتحاد • تفكك • إحلال بسيط • إحلال مزدوج • راسب",
            summaryEn = "Recognizing reaction patterns lets chemists predict products, gas evolution, and insoluble precipitates.",
            summaryAr = "يساعد تصنيف أنماط التفاعلات الخمسة على توقع النواتج وتكوّن الغازات أو الرواسب.",
            contentEn = "Synthesis joins substances (2Mg + O₂ → 2MgO). Decomposition splits one reactant (2H₂O₂ → 2H₂O + O₂).\n\nIn Single Replacement, a more active metal displaces another (Zn + CuSO₄ → ZnSO₄ + Cu). Double Replacement exchanges ions often yielding a colorful precipitate (Pb(NO₃)₂ + 2KI → PbI₂↓ + 2KNO₃).",
            contentAr = "في الاتحاد تندمج المواد لتكوين مركب واحد، وفي التفكك تنقسم مادة واحدة. في الإحلال البسيط يحل فلز أنشط محل آخر، وفي المزدوج تتبادل الأيونات لتكوين راسب أو ماء أو غاز.",
            keyEquation = "A+B→AB | AB→A+B | A+BC→AC+B | AB+CD→AD+CB",
            reviewEn = "Quick Review: Color change, precipitate, gas bubbles, or temperature shift signal chemical change.",
            reviewAr = "مراجعة سريعة: تغير اللون أو الراسب أو الغاز أو الحرارة دليل على التفاعل الكيميائي.",
            activityPromptEn = "Reaction Classification Check",
            activityPromptAr = "تصنيف التفاعل",
            activityQuestionEn = "Which reaction type occurs when Zn strip replaces Cu²⁺ in CuSO₄ solution?",
            activityQuestionAr = "ما نوع التفاعل عند وضع شريط خارصين في محلول كبريتات النحاس؟",
            activityOptionsEn = "Synthesis|Decomposition|Single Replacement|Combustion",
            activityOptionsAr = "اتحاد|تفكك|إحلال بسيط|احتراق",
            activityCorrectIndex = 2
        ),
        LessonEntity(
            id = "u3_l3", unitId = "unit_3", unitOrder = 3, lessonOrder = 3,
            titleEn = "Molar Mass & Stoichiometry Calculations",
            titleAr = "الكتلة المولية والحسابات الكيميائية",
            objectivesEn = "• Calculate molar mass M of multi-element formulas and hydrates.\n• Convert grams ↔ moles ↔ products and find limiting reactants.",
            objectivesAr = "• حساب الكتلة المولية للمركبات والأملاح المائية.\n• التحويل بين الكتلة والمولات وتحديد المتفاعل المحدد.",
            vocabularyEn = "Molar Mass (M) • Limiting Reactant • Excess Reactant • Percent Yield",
            vocabularyAr = "الكتلة المولية • المتفاعل المحدد • المادة الفائضة • النسبة المئوية للمردود",
            summaryEn = "Divide mass by molar mass (n = m/M), apply balanced mole ratios, and verify which reactant runs out first.",
            summaryAr = "احسب المولات من العلاقة n = m/M، ثم استخدم النسب المولية للمعادلة لتحديد المتفاعل المحدد وكتلة الناتج.",
            contentEn = "To convert grams of CaCO₃ (M = 100.09 g/mol) into moles, divide m / M. Next multiply by the stoichiometric ratio from the balanced equation.\n\nThe limiting reactant produces the smaller amount of product and controls theoretical yield.",
            contentAr = "لإيجاد عدد المولات نقسم الكتلة بالجرام على الكتلة المولية (n = m/M). المتفاعل المحدد هو الذي يُستهلك أولاً ويحدد كمية النواتج القصوى.",
            keyEquation = "n = m / M  |  % Yield = (Actual / Theoretical) × 100",
            reviewEn = "Quick Review: Open Chem Tools → Molar Mass & Stoichiometry Converter to test any formula!",
            reviewAr = "مراجعة سريعة: استخدم حاسبة الكتلة المولية ومحول الحسابات للتدرب على أي صيغة!",
            activityPromptEn = "Stoichiometry Ratio Challenge",
            activityPromptAr = "تحدي الحسابات المولية",
            activityQuestionEn = "How many moles are present in 36 g of pure Water (H₂O, M = 18 g/mol)?",
            activityQuestionAr = "كم عدد المولات الموجودة في 36 جم من الماء النقي (M = 18 g/mol)؟",
            activityOptionsEn = "0.5 mol|1.0 mol|2.0 mol|18.0 mol",
            activityOptionsAr = "0.5 مول|1.0 مول|2.0 مول|18.0 مول",
            activityCorrectIndex = 2
        ),

        // Unit 4: Acids, Bases, Solutions & Titration (3 lessons)
        LessonEntity(
            id = "u4_l1", unitId = "unit_4", unitOrder = 4, lessonOrder = 1,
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
            reviewEn = "Quick Review: Try the Acid-Base Indicators virtual lab to observe these color shifts!",
            reviewAr = "مراجعة سريعة: جرب مختبر الكواشف الافتراضي لمشاهدة تغير الألوان!",
            activityPromptEn = "pH Indicator Diagnostic",
            activityPromptAr = "اختبار الكواشف",
            activityQuestionEn = "What color does red cabbage indicator turn in vinegar (acid, pH ~2.5)?",
            activityQuestionAr = "ما اللون الذي يظهره كاشف الملفوف الأحمر في الخل الحمضي (pH ~2.5)؟",
            activityOptionsEn = "Red / Pink|Emerald Green|Bright Yellow|Colorless",
            activityOptionsAr = "أحمر / وردي|أخضر زمردي|أصفر ساطع|عديم اللون",
            activityCorrectIndex = 0
        ),
        LessonEntity(
            id = "u4_l2", unitId = "unit_4", unitOrder = 4, lessonOrder = 2,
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
        ),
        LessonEntity(
            id = "u4_l3", unitId = "unit_4", unitOrder = 4, lessonOrder = 3,
            titleEn = "Solutions, Dilution & Burette Titration",
            titleAr = "المحاليل والتخفيف والمعايرة الحجمية بالسحاحة",
            objectivesEn = "• Calculate Molarity M = n / V and dilution volumes M₁V₁ = M₂V₂.\n• Perform acid-base titration to detect the equivalence endpoint.",
            objectivesAr = "• حساب المولارية ومعادلة التخفيف M₁V₁ = M₂V₂.\n• تنفيذ المعايرة بالسحاحة وتحديد نقطة التكافؤ.",
            vocabularyEn = "Molarity • Dilution • Burette • Equivalence Point • Phenolphthalein",
            vocabularyAr = "المولارية • التخفيف • السحاحة • نقطة التكافؤ • الفينولفثالين",
            summaryEn = "Molarity measures moles per liter; diluting adds solvent while keeping moles equal; titration finds unknown molarity at endpoint.",
            summaryAr = "تقيس المولارية عدد المولات في اللتر؛ يحفظ التخفيف عدد المولات؛ وتحدد المعايرة التركيز المجهول بدقة عند نقطة التكافؤ.",
            contentEn = "When adding water to a concentrated stock solution, solute moles stay fixed: M₁V₁ = M₂V₂.\n\nIn a titration, standard NaOH drips slowly from a burette into unknown HCl containing phenolphthalein until the first persistent pale pink endpoint shows MaVa = MbVb.",
            contentAr = "عند التخفيف يزداد الحجم الكلي بينما يبقى عدد مولات المذاب ثابتاً (M₁V₁ = M₂V₂). وفي المعايرة نضيف القاعدة من السحاحة قطرة بقطرة حتى يثبت اللون الوردي الفاتح عند نقطة التكافؤ.",
            keyEquation = "M = n / V(L)  |  M₁V₁ = M₂V₂  |  MₐVₐ = M_bV_b",
            reviewEn = "Quick Review: Try the Interactive Burette Titration simulation in Virtual Lab #2!",
            reviewAr = "مراجعة سريعة: جرّب محاكاة المعايرة بالسحاحة في المختبر الافتراضي!",
            activityPromptEn = "Titration Equivalence Check",
            activityPromptAr = "حساب المعايرة",
            activityQuestionEn = "25 mL of HCl is neutralized by 25 mL of 0.40 M NaOH. What is the HCl molarity?",
            activityQuestionAr = "تعادل 25 مل من حمض HCl تماماً مع 25 مل من NaOH بتركيز 0.40 M. ما تركيز الحمض؟",
            activityOptionsEn = "0.20 M|0.40 M|0.80 M|1.00 M",
            activityOptionsAr = "0.20 M|0.40 M|0.80 M|1.00 M",
            activityCorrectIndex = 1
        ),

        // Unit 5: Gases, Energy & Reaction Rates (3 lessons)
        LessonEntity(
            id = "u5_l1", unitId = "unit_5", unitOrder = 5, lessonOrder = 1,
            titleEn = "States of Matter & Kinetic Molecular Theory",
            titleAr = "حالات المادة ونظرية الحركة الجزيئية",
            objectivesEn = "• Compare particle spacing and motion in solids, liquids, and gases.\n• Relate Kelvin temperature to gas pressure and volume.",
            objectivesAr = "• مقارنة حركة الجسيمات وتباعدها في الحالات الثلاث.\n• ربط درجة كلفن بضغط الغاز وحجمه.",
            vocabularyEn = "Kinetic Molecular Theory • Kelvin • Diffusion • Boyle's Law • Charles's Law",
            vocabularyAr = "نظرية الحركة الجزيئية • كلفن • الانتشار • قانون بويل • قانون شارل",
            summaryEn = "Gas particles move rapidly in straight lines; higher Kelvin temperature increases speed and collision pressure.",
            summaryAr = "تتحرك جسيمات الغاز بسرعة عشوائية، وتزيد الحرارة بالكلفن سرعتها ومعدل تصادمها بجدار الوعاء.",
            contentEn = "Always convert Celsius to Kelvin (K = °C + 273) in gas calculations. Boyle's Law shows pressure rises inversely as volume drops (P₁V₁ = P₂V₂).\n\nCharles's Law shows gas expands directly with Kelvin temperature (V₁/T₁ = V₂/T₂).",
            contentAr = "نستخدم درجة حرارة كلفن دائماً في قوانين الغازات (K = °C + 273). يتناسب الضغط عكسياً مع الحجم عند ثبات الحرارة (بويل)، ويتناسب الحجم طردياً مع كلفن عند ثبات الضغط (شارل).",
            keyEquation = "T(K) = °C + 273  |  P₁V₁ = P₂V₂  |  V₁/T₁ = V₂/T₂",
            reviewEn = "Quick Review: Smaller container = more collisions per second = higher pressure!",
            reviewAr = "مراجعة سريعة: صغر الحجم يزيد عدد التصادمات في الثانية فيرتفع الضغط!",
            activityPromptEn = "Gas Law Conceptual Check",
            activityPromptAr = "تطبيق قوانين الغاز",
            activityQuestionEn = "What is 25 °C expressed on the Kelvin absolute temperature scale?",
            activityQuestionAr = "كم تساوي 25 درجة مئوية على مقياس كلفن؟",
            activityOptionsEn = "248 K|273 K|298 K|325 K",
            activityOptionsAr = "248 K|273 K|298 K|325 K",
            activityCorrectIndex = 2
        ),
        LessonEntity(
            id = "u5_l2", unitId = "unit_5", unitOrder = 5, lessonOrder = 2,
            titleEn = "Exothermic vs. Endothermic & Activation Energy",
            titleAr = "الطاقة الحرارية وطاقة التنشيط ΔH و Ea",
            objectivesEn = "• Distinguish ΔH < 0 exothermic from ΔH > 0 endothermic diagrams.\n• Explain how activation energy Ea governs reaction start.",
            objectivesAr = "• التمييز بين التفاعل الطارد (ΔH < 0) والماص (ΔH > 0).\n• تفسير دور طاقة التنشيط Ea في بدء التفاعل.",
            vocabularyEn = "Enthalpy (ΔH) • Activation Energy (Ea) • Exothermic • Endothermic • Calorimetry",
            vocabularyAr = "المحتوى الحراري ΔH • طاقة التنشيط Ea • طارد للحرارة • ماص للحرارة • المسعر",
            summaryEn = "Exothermic processes release energy leaving lower-energy products; endothermic processes absorb energy.",
            summaryAr = "تطلق التفاعلات الطاردة حرارة فتكون طاقة النواتج أقل، بينما تمتص الماصة حرارة فتكون طاقة النواتج أعلى.",
            contentEn = "Energy absorbed to break reactant bonds minus energy released forming product bonds gives enthalpy change ΔH.\n\nEven exothermic reactions must climb an activation hill Ea before sliding down to products.",
            contentAr = "فرق الطاقة بين تكوين الروابط وتكسيرها يعطي ΔH. وحتى التفاعلات الطاردة تحتاج لاجتياز حاجز طاقة التنشيط Ea لبدء التفاعل.",
            keyEquation = "ΔH = H_products − H_reactants  |  Exo: ΔH < 0 , Endo: ΔH > 0",
            reviewEn = "Quick Review: Remember Calorimetry formula q = m·c·ΔT.",
            reviewAr = "مراجعة سريعة: تذكر علاقة المسعر الحراري q = m·c·ΔT.",
            activityPromptEn = "Enthalpy Profile Check",
            activityPromptAr = "قراءة مخطط الطاقة",
            activityQuestionEn = "When Magnesium reacts with HCl and warms the beaker from 22°C to 44°C, the reaction is:",
            activityQuestionAr = "عند تفاعل المغنيسيوم مع HCl وارتفاع الحرارة من 22°م إلى 44°م، يكون التفاعل:",
            activityOptionsEn = "Endothermic (ΔH > 0)|Exothermic (ΔH < 0)|Zero-heat|Physical freezing",
            activityOptionsAr = "ماصاً للحرارة (ΔH > 0)|طارداً للحرارة (ΔH < 0)|عديم الحرارة|تجمداً فيزيائياً",
            activityCorrectIndex = 1
        ),
        LessonEntity(
            id = "u5_l3", unitId = "unit_5", unitOrder = 5, lessonOrder = 3,
            titleEn = "Reaction Rates, Collision Theory & Catalysts",
            titleAr = "سرعة التفاعل ونظرية التصادم والمحفزات",
            objectivesEn = "• Control reaction speed using temperature, concentration, surface area, and catalysts.\n• Explain why catalysts lower Ea without being consumed.",
            objectivesAr = "• التحكم في سرعة التفاعل عبر الحرارة والتركيز ومساحة السطح والمحفزات.\n• تفسير عمل الحفاز في خفض طاقة التنشيط.",
            vocabularyEn = "Reaction Rate • Collision Theory • Surface Area • Catalyst • Equilibrium",
            vocabularyAr = "سرعة التفاعل • نظرية التصادم • مساحة السطح • العامل الحفاز • الاتزان",
            summaryEn = "Increasing collision frequency or lowering activation energy Ea accelerates chemical reaction rates.",
            summaryAr = "زيادة عدد التصادمات الفعالة أو خفض طاقة التنشيط بواسطة الحفاز يسرّع التفاعل الكيميائي.",
            contentEn = "Only effective collisions with enough kinetic energy and proper orientation convert reactants into products.\n\nCrushing marble increases surface area; heating boosts kinetic speed; raising molarity crowds particles; adding a catalyst provides a lower-Ea pathway.",
            contentAr = "تحدث التفاعلات عند تصادم الجسيمات بطاقة كافية واتجاه صحيح. يزيد الطحن مساحة السطح، وترفع الحرارة طاقة الحركة، ويفتح الحفاز مساراً ذا طاقة تنشيط أقل.",
            keyEquation = "Rate ∝ Effective Collisions / sec  |  Catalyst → Ea ↓",
            reviewEn = "Quick Review: Test all 4 rate factors live inside Virtual Lab #5!",
            reviewAr = "مراجعة سريعة: اختبر العوامل الأربعة عملياً في المختبر الافتراضي!",
            activityPromptEn = "Collision Rate Predictor",
            activityPromptAr = "توقع سرعة التفاعل",
            activityQuestionEn = "Which combination produces the FASTEST reaction rate between CaCO₃ and HCl?",
            activityQuestionAr = "أي حالة تعطي أسرع تفاعل بين كربونات الكالسيوم وحمض الهيدروكلوريك؟",
            activityOptionsEn = "Large chip + cold 0.5 M HCl|Powdered solid + warm 2.0 M HCl|Large chip + warm water|Powdered solid + ice bath",
            activityOptionsAr = "قطعة كبيرة + حمض بارد 0.5 M|مسحوق ناعم + حمض دافئ 2.0 M|قطعة كبيرة + ماء دافئ|مسحوق ناعم + حمام ثلجي",
            activityCorrectIndex = 1
        )
    ) + ChemSeedExtendedLessons.extraLessons).sortedWith(compareBy({ it.unitOrder }, { it.lessonOrder }))

    val lessonPlans = listOf(
        LessonPlanEntity(
            unitId = "unit_4",
            topicTitle = "Acid–Base Neutralization & Gas Evolution (5E Plan - Grade 10)",
            learningObjectives = "• Explain proton transfer between weak organic acids and bicarbonates.\n• Measure pH shift and endothermic cooling in a guided virtual lab.",
            keyVocabulary = "Acetic Acid, Sodium Bicarbonate, Endothermic, Effervescence, pH, Indicator",
            lessonSteps = "Engage (5m): Balloon surprise hook.\nExplore (12m): Virtual Lab 1 varied trials.\nExplain (10m): CH₃COOH + NaHCO₃ equation.\nElaborate (8m): Limiting reactant prediction.\nEvaluate (5m): Exit ticket + PDF log.",
            teachingResources = "Chemistry Universe Virtual Lab, bilingual male teacher voice, digital pH & temp sensors, PDF report exporter.",
            studentActivities = "Predict gas & cooling behavior, run varied simulations, log data table, export structured PDF report.",
            differentiation = "• Support (SOD/EAL): Simplified reading toggle, extra timer (1.5x), bilingual glossary.\n• Extension: Calculate limiting reactant CO₂ moles using n = m/M.",
            formativeAssessment = "Multi-type quiz (DOK 1–3) + Inquiry evaluation rubric + Exit ticket.",
            safetyNotes = "Wear goggles in physical lab; never seal pressurized flasks rigidly.",
            uaeConnection = "Links to UAE drinking-water desalination pH monitoring and clean-energy carbon capture."
        ),
        LessonPlanEntity(
            unitId = "unit_4",
            topicTitle = "Volumetric Burette Titration & Molarity Dilution (5E Plan)",
            learningObjectives = "• Compute M₁V₁ = M₂V₂ dilutions.\n• Perform interactive titration drop-by-drop to detect phenolphthalein endpoint.",
            keyVocabulary = "Burette, Equivalence Point, Endpoint, Indicator, Molarity",
            lessonSteps = "Engage: Vinegar purity mystery.\nExplore: Interactive Burette Lab.\nExplain: MaVa = MbVb math.\nElaborate: Multi-step stoichiometry.\nEvaluate: Titration challenge score.",
            teachingResources = "Interactive Burette Simulator, Chem Tools Dilution & pH Calculator.",
            studentActivities = "Deliver slow drops near pH 7 to hit pale pink within ±0.5 mL.",
            differentiation = "• Remediation: Guided titration hints.\n• Extension: Unknown weak diprotic acid inquiry.",
            formativeAssessment = "Titration precision check + Molarity quiz problems.",
            safetyNotes = "Rinse burette carefully and handle NaOH/HCl with gloves and eye protection.",
            uaeConnection = "UAE municipality labs run daily volumetric titrations for mineral & alkalinity safety."
        )
    )

    val quizQuestions = listOf(
        // Unit 1 (6 Qs)
        QuizQuestionEntity(
            id = "q_mcq_1", unitId = "unit_1", lessonId = "u1_l1",
            questionType = "MCQ", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "What determines the chemical identity of an element?",
            questionAr = "ما الذي يحدد الهوية الكيميائية للعنصر؟",
            optionsEn = "Number of neutrons|Number of protons (Z)|Mass number (A)|Number of isotopes",
            optionsAr = "عدد النيوترونات|عدد البروتونات (Z)|العدد الكتلي (A)|عدد النظائر",
            correctAnswer = "1",
            explanationEn = "DOK1: Atomic number Z (proton count) uniquely defines every element.",
            explanationAr = "DOK1: العدد الذري Z (عدد البروتونات) هو الهوية الفريدة لكل عنصر."
        ),
        QuizQuestionEntity(
            id = "q_tf_1", unitId = "unit_1", lessonId = "u1_l3",
            questionType = "TRUE_FALSE", difficultyLevel = "MEDIUM", dokLevel = "DOK2", visualAssetId = "vis_trends",
            questionEn = "True or False: Moving left to right across a period increases atomic radius.",
            questionAr = "صح أم خطأ: بالاتجاه من اليسار إلى اليمين في الدورة يزداد نصف القطر الذري.",
            optionsEn = "True|False", optionsAr = "صح|خطأ", correctAnswer = "1",
            explanationEn = "DOK2: False — higher nuclear charge pulls electrons closer, shrinking radius.",
            explanationAr = "DOK2: خطأ — زيادة جذب النواة عبر الدورة يقرب الإلكترونات فيقل نصف القطر."
        ),
        QuizQuestionEntity(
            id = "q_u1_3", unitId = "unit_1", lessonId = "u1_l1",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "DOK2: An isotope of Phosphorus-32 has Z = 15. How many neutrons does it contain?",
            questionAr = "DOK2: نظير الفوسفور-32 عدده الذري 15، كم عدد النيوترونات فيه؟",
            optionsEn = "15|17|32|47", optionsAr = "15|17|32|47", correctAnswer = "1",
            explanationEn = "Neutrons N = A - Z = 32 - 15 = 17.",
            explanationAr = "عدد النيوترونات N = 32 - 15 = 17."
        ),
        QuizQuestionEntity(
            id = "q_u1_4", unitId = "unit_1", lessonId = "u1_l2",
            questionType = "FILL_BLANK", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Fill the blank: The noble gas ______ has a full 2p⁶ valence shell with 10 total electrons.",
            questionAr = "أكمل الفراغ: الغاز النبيل ______ يمتلك 10 إلكترونات ومداراً خارجياً مكتملاً.",
            optionsEn = "", optionsAr = "", correctAnswer = "Ne|neon|النيون|نيون",
            explanationEn = "Neon (Z = 10) has configuration 1s² 2s² 2p⁶.",
            explanationAr = "النيون (Ne, Z=10) توزيعه 1s² 2s² 2p⁶."
        ),
        QuizQuestionEntity(
            id = "q_u1_5", unitId = "unit_1", lessonId = "u1_l3",
            questionType = "ORDERING", difficultyLevel = "MEDIUM", dokLevel = "DOK2", visualAssetId = "vis_trends",
            questionEn = "Order from SMALLEST to LARGEST atomic radius: (1) F  (2) C  (3) Li",
            questionAr = "رتّب من الأصغر إلى الأكبر في نصف القطر الذري: (1) F  (2) C  (3) Li",
            optionsEn = "F < C < Li|Li < C < F|C < F < Li|Li < F < C",
            optionsAr = "F < C < Li|Li < C < F|C < F < Li|Li < F < C",
            correctAnswer = "0",
            explanationEn = "DOK2: Atomic radius shrinks across Period 2 from Li → C → F.",
            explanationAr = "DOK2: يتناقص نصف القطر عبر الدورة الثانية من الليثيوم إلى الفلور."
        ),
        QuizQuestionEntity(
            id = "q_u1_6", unitId = "unit_1", lessonId = "u1_l1",
            questionType = "MCQ", difficultyLevel = "HARD", dokLevel = "DOK3",
            questionEn = "DOK3: Ion X²⁺ has 18 electrons. Identify element X.",
            questionAr = "DOK3: الأيون X²⁺ يحتوي 18 إلكتروناً، ما اسم العنصر X؟",
            optionsEn = "Argon (Z=18)|Calcium (Z=20)|Sulfur (Z=16)|Potassium (Z=19)",
            optionsAr = "الأرغون (Z=18)|الكالسيوم (Z=20)|الكبريت (Z=16)|البوتاسيوم (Z=19)",
            correctAnswer = "1",
            explanationEn = "Losing 2 electrons left 18, so neutral atom had 20 protons = Calcium.",
            explanationAr = "بما أنه فقد إلكترونين وبقي 18، فالذرة المتعادلة لها 20 بروتوناً (الكالسيوم)."
        ),

        // Unit 2 (6 Qs)
        QuizQuestionEntity(
            id = "q_match_1", unitId = "unit_2", lessonId = "u2_l1",
            questionType = "MATCHING", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Match each formula to its bonding/shape: [1] NaCl  [2] H₂O  [3] CO₂",
            questionAr = "طابق كل صيغة بوصفها: [1] NaCl  [2] H₂O  [3] CO₂",
            optionsEn = "1-Ionic, 2-Covalent Bent, 3-Linear|1-Covalent, 2-Linear, 3-Ionic|1-Metallic, 2-Ionic, 3-Bent|1-Linear, 2-Ionic, 3-Covalent",
            optionsAr = "1-أيونية، 2-تساهمية منحنية، 3-خطي|1-تساهمية، 2-خطي، 3-أيونية|1-فلزية، 2-أيونية، 3-منحنٍ|1-خطي، 2-أيونية، 3-تساهمية",
            correctAnswer = "0",
            explanationEn = "DOK2: NaCl is ionic lattice; H₂O is covalent bent (104.5°); CO₂ is linear (180°).",
            explanationAr = "DOK2: كلوريد الصوديوم أيوني، والماء تساهمي منحنٍ، وثاني أكسيد الكربون خطي."
        ),
        QuizQuestionEntity(
            id = "q_u2_2", unitId = "unit_2", lessonId = "u2_l4",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Why does molten MgCl₂ conduct electricity while solid MgCl₂ does not?",
            questionAr = "لماذا يوصل مصهور MgCl₂ الكهرباء بينما لا يوصلها وهو صلب؟",
            optionsEn = "Melting creates free protons|Melting frees Mg²⁺ and Cl⁻ ions to move|Solid MgCl₂ turns covalent|Electrons evaporate when heated",
            optionsAr = "الانصهار يولد بروتونات|الانصهار يحرر أيونات Mg²⁺ وCl⁻ للحركة|الصلب تساهمي|الإلكترونات تتبخر",
            correctAnswer = "1",
            explanationEn = "DOK2: Mobile charged ions are required for ionic electrical conduction.",
            explanationAr = "DOK2: التوصيل يتطلب حرية حركة الأيونات المشحونة عند الصهر أو الإذابة."
        ),
        QuizQuestionEntity(
            id = "q_u2_3", unitId = "unit_2", lessonId = "u2_l2",
            questionType = "MCQ", difficultyLevel = "EASY", dokLevel = "DOK1", visualAssetId = "vis_vsepr",
            questionEn = "What VSEPR molecular geometry does CH₄ adopt?",
            questionAr = "ما الشكل الهندسي لجزيء الميثان CH₄ وفق نظرية VSEPR؟",
            optionsEn = "Linear|Bent|Tetrahedral|Trigonal Planar",
            optionsAr = "خطي|منحنٍ|رباعي الأوجه|مثلث مستوٍ",
            correctAnswer = "2",
            explanationEn = "4 single bonds and 0 lone pairs produce a symmetric 109.5° tetrahedron.",
            explanationAr = "4 روابط أحادية دون أزواج حرة تعطي شكل رباعي الأوجه منتظم (109.5°)."
        ),
        QuizQuestionEntity(
            id = "q_u2_4", unitId = "unit_2", lessonId = "u2_l3",
            questionType = "TRUE_FALSE", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "True or False: Copper wires bend easily because metallic cations slide smoothly inside a delocalized electron sea.",
            questionAr = "صح أم خطأ: ينثني النحاس بسهولة لأن أيوناته تنزلق داخل بحر الإلكترونات الحرة.",
            optionsEn = "True|False", optionsAr = "صح|خطأ", correctAnswer = "0",
            explanationEn = "True — metallic sea-of-electrons attraction maintains bonding even when layers shift.",
            explanationAr = "صح — يحافظ بحر الإلكترونات على التماسك أثناء انزلاق طبقات الفلز."
        ),
        QuizQuestionEntity(
            id = "q_u2_5", unitId = "unit_2", lessonId = "u2_l3",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Which liquid exhibits strong intermolecular hydrogen bonding?",
            questionAr = "أي سائل يمتلك روابط هيدروجينية قوية بين جزيئاته؟",
            optionsEn = "CH₄|CO₂|NH₃|C₂H₆",
            optionsAr = "CH₄|CO₂|NH₃|C₂H₆",
            correctAnswer = "2",
            explanationEn = "DOK2: NH₃ contains H bonded directly to electronegative Nitrogen.",
            explanationAr = "DOK2: تحتوي الأمونيا NH₃ على هيدروجين مرتبط مباشرة بالنيتروجين."
        ),
        QuizQuestionEntity(
            id = "q_u2_6", unitId = "unit_2", lessonId = "u2_l1",
            questionType = "SHORT_ANSWER", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Write the chemical formula for Magnesium Chloride formed from Mg²⁺ and Cl⁻ ions.",
            questionAr = "اكتب الصيغة الكيميائية لكلوريد المغنيسيوم الناتج من Mg²⁺ وCl⁻.",
            optionsEn = "", optionsAr = "", correctAnswer = "MgCl2|mgcl2|MgCl₂",
            explanationEn = "One Mg²⁺ balances two Cl⁻ ions → MgCl₂.",
            explanationAr = "يتعادل أيون Mg²⁺ مع أيونين من Cl⁻ فتصبح الصيغة MgCl2."
        ),

        // Unit 3 + Unit 4 (q_short_2 properly placed in unit_4)
        QuizQuestionEntity(
            id = "q_short_1", unitId = "unit_3", lessonId = "u3_l1",
            questionType = "SHORT_ANSWER", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "Short Answer: What is the chemical symbol/formula for Carbon Dioxide gas?",
            questionAr = "إجابة قصيرة: اكتب الصيغة الكيميائية لغاز ثاني أكسيد الكربون؟",
            optionsEn = "", optionsAr = "", correctAnswer = "CO2|co2|CO₂",
            explanationEn = "Carbon Dioxide consists of one Carbon and two Oxygen atoms: CO₂ (CO2).",
            explanationAr = "يتكون ثاني أكسيد الكربون من ذرة كربون وذرتي أكسجين: CO2."
        ),
        QuizQuestionEntity(
            id = "q_short_2", unitId = "unit_4", lessonId = "u4_l1",
            questionType = "SHORT_ANSWER", difficultyLevel = "EASY", dokLevel = "DOK1", visualAssetId = "vis_ph",
            questionEn = "Short Answer: What is the numerical pH value of pure neutral water at 25°C?",
            questionAr = "إجابة قصيرة: ما قيمة الرقم الهيدروجيني (pH) للماء النقي المتعادل؟",
            optionsEn = "", optionsAr = "", correctAnswer = "7|7.0",
            explanationEn = "Pure neutral water has equal H⁺ and OH⁻ concentrations, giving pH = 7.",
            explanationAr = "الماء النقي متعادل وقيمة الرقم الهيدروجيني له تساوي 7."
        ),
        QuizQuestionEntity(
            id = "q_u3_3", unitId = "unit_3", lessonId = "u3_l1",
            questionType = "EQUATION_BALANCE", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Balance: __N₂ + __H₂ → __NH₃ (Pick correct coefficients)",
            questionAr = "زن المعادلة: __N₂ + __H₂ → __NH₃ (اختر المعاملات الصحيحة)",
            optionsEn = "1, 2, 2|1, 3, 2|2, 3, 2|1, 3, 1",
            optionsAr = "1, 2, 2|1, 3, 2|2, 3, 2|1, 3, 1",
            correctAnswer = "1",
            explanationEn = "1 N₂ + 3 H₂ → 2 NH₃ balances 2 N and 6 H on both sides.",
            explanationAr = "1 N₂ + 3 H₂ → 2 NH₃ يحقق تساوي ذرات N=2 وH=6 في الطرفين."
        ),
        QuizQuestionEntity(
            id = "q_u3_4", unitId = "unit_3", lessonId = "u3_l2",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Classify reaction: Pb(NO₃)₂(aq) + 2KI(aq) → PbI₂(s) + 2KNO₃(aq)",
            questionAr = "صنف التفاعل: Pb(NO₃)₂ + 2KI → PbI₂↓ + 2KNO₃",
            optionsEn = "Synthesis|Decomposition|Single Replacement|Double Replacement",
            optionsAr = "اتحاد|تفكك|إحلال بسيط|إحلال مزدوج",
            correctAnswer = "3",
            explanationEn = "DOK2: Two aqueous ionic compounds swap cations/anions to form yellow PbI₂ precipitate.",
            explanationAr = "DOK2: يتبادل مركبان أيونيان الأيونات لتكوين راسب PbI₂ الأصفر (إحلال مزدوج)."
        ),
        QuizQuestionEntity(
            id = "q_u3_5", unitId = "unit_3", lessonId = "u3_l3",
            questionType = "STOICHIOMETRY", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Calculate the Molar Mass of Calcium Hydroxide Ca(OH)₂ (Ca=40.1, O=16.0, H=1.0):",
            questionAr = "احسب الكتلة المولية لهيدروكسيد الكالسيوم Ca(OH)₂ (Ca=40.1, O=16, H=1):",
            optionsEn = "57.1 g/mol|58.1 g/mol|74.1 g/mol|98.1 g/mol",
            optionsAr = "57.1 جم/مول|58.1 جم/مول|74.1 جم/مول|98.1 جم/مول",
            correctAnswer = "2",
            explanationEn = "40.1 + 2×(16.0 + 1.0) = 40.1 + 34.0 = 74.1 g/mol.",
            explanationAr = "40.1 + 2×(16 + 1) = 74.1 جم/مول."
        ),
        QuizQuestionEntity(
            id = "q_u3_6", unitId = "unit_3", lessonId = "u3_l5",
            questionType = "STOICHIOMETRY", difficultyLevel = "HARD", dokLevel = "DOK3",
            questionEn = "DOK3: React 4.0 g H₂ (2 mol) with 32.0 g O₂ (1 mol) in 2H₂ + O₂ → 2H₂O. How many moles of H₂O form?",
            questionAr = "DOK3: تفاعل 4 جم H₂ (2 مول) مع 32 جم O₂ (1 مول). كم مولاً من الماء يتكون؟",
            optionsEn = "1.0 mol|2.0 mol|3.0 mol|4.0 mol",
            optionsAr = "1.0 مول|2.0 مول|3.0 مول|4.0 مول",
            correctAnswer = "1",
            explanationEn = "2:1 stoichiometric ratio matches completely, yielding 2.0 mol H₂O (36 g).",
            explanationAr = "النسبة 2:1 متكافئة تماماً فينتج 2.0 مول ماء (36 جم)."
        ),

        // Unit 4 (6 Qs)
        QuizQuestionEntity(
            id = "q_mcq_2", unitId = "unit_4", lessonId = "u4_l2",
            questionType = "MCQ", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "During the vinegar and baking soda reaction, the temperature of the flask:",
            questionAr = "أثناء تفاعل الخل وبيكربونات الصوديوم، فإن درجة حرارة الدورق:",
            optionsEn = "Decreases (endothermic)|Boils violently|Freezes solid|Stays unchanged",
            optionsAr = "تنخفض (ماص للحرارة)|تغلي بشدة|تتجمد|تبقى ثابتة",
            correctAnswer = "0",
            explanationEn = "The reaction absorbs thermal energy from the solution, making it endothermic.",
            explanationAr = "يمتص التفاعل حرارة من المحلول مما يخفض درجة الحرارة (ماص للحرارة)."
        ),
        QuizQuestionEntity(
            id = "q_tf_2", unitId = "unit_4", lessonId = "u4_l1",
            questionType = "TRUE_FALSE", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "True or False: Adding an acid to universal indicator lowers the pH below 7.",
            questionAr = "صح أم خطأ: إضافة حمض إلى الكاشف العام يخفض قيمة pH تحت 7.",
            optionsEn = "True|False", optionsAr = "صح|خطأ", correctAnswer = "0",
            explanationEn = "True — acids release H⁺ ions, producing pH values below 7.",
            explanationAr = "صح — الأحماض تزيد أيونات الهيدروجين فتصبح قيمة pH أقل من 7."
        ),
        QuizQuestionEntity(
            id = "q_u4_3", unitId = "unit_4", lessonId = "u4_l1",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "DOK2: Solution X has pH 2 and Solution Y has pH 4. How much stronger is X's [H⁺] acidity?",
            questionAr = "DOK2: المحلول X له pH=2 والمحلول Y له pH=4. كم مرة تزيد حموضة X عن Y؟",
            optionsEn = "2× stronger|10× stronger|20× stronger|100× stronger",
            optionsAr = "ضعفان|10 أضعاف|20 ضعفاً|100 ضعف",
            correctAnswer = "3",
            explanationEn = "Each pH unit is 10× change; 2 units difference = 10² = 100× higher [H⁺].",
            explanationAr = "كل وحدة pH تساوي 10 أضعاف؛ فرق وحدتين يعني 10×10 = 100 ضعف."
        ),
        QuizQuestionEntity(
            id = "q_u4_4", unitId = "unit_4", lessonId = "u4_l4",
            questionType = "STOICHIOMETRY", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Dilution: 50 mL of 4.0 M NaOH is diluted to 200 mL. What is the final molarity M₂?",
            questionAr = "تخفيف: خُفِّف 50 مل من NaOH بتركيز 4.0 M إلى 200 مل. ما التركيز الجديد؟",
            optionsEn = "0.5 M|1.0 M|2.0 M|16.0 M",
            optionsAr = "0.5 M|1.0 M|2.0 M|16.0 M",
            correctAnswer = "1",
            explanationEn = "M₂ = (M₁V₁)/V₂ = (4.0 × 50) / 200 = 1.0 M.",
            explanationAr = "M₂ = (4.0 × 50) / 200 = 1.0 M."
        ),
        QuizQuestionEntity(
            id = "q_u4_5", unitId = "unit_4", lessonId = "u4_l3",
            questionType = "MCQ", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "In an acid-base titration using phenolphthalein indicator, what signals the endpoint?",
            questionAr = "في معايرة حمض وقاعدة باستخدام الفينولفثالين، ما علامة نقطة النهاية؟",
            optionsEn = "Solution freezes|First persistent pale pink color|Black precipitate|CO₂ explosion",
            optionsAr = "تجمد المحلول|ثبات أول لون وردي فاتح|راسب أسود|انفجار غاز",
            correctAnswer = "1",
            explanationEn = "Phenolphthalein turns pale pink around pH 8.2 right at neutralization equivalence.",
            explanationAr = "يتحول الفينولفثالين للوردي الفاتح عند نقطة التكافؤ."
        ),
        QuizQuestionEntity(
            id = "q_u4_6", unitId = "unit_4", lessonId = "u4_l3",
            questionType = "EQUATION_BALANCE", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "Complete neutralization products: HCl(aq) + NaOH(aq) → ?",
            questionAr = "أكمل نواتج التعادل: HCl + NaOH → ?",
            optionsEn = "NaCl + H₂O|NaH + ClO|Na₂O + H₂|Cl₂ + NaOH",
            optionsAr = "NaCl + H₂O|NaH + ClO|Na₂O + H₂|Cl₂ + NaOH",
            correctAnswer = "0",
            explanationEn = "Strong acid + strong base yields salt (NaCl) and water (H₂O).",
            explanationAr = "حمض + قاعدة يعطي ملحاً (NaCl) وماءً (H₂O)."
        ),

        // Unit 5 (6 Qs)
        QuizQuestionEntity(
            id = "q_u5_1", unitId = "unit_5", lessonId = "u5_l1",
            questionType = "MCQ", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "According to Kinetic Molecular Theory, doubling Kelvin temperature of an ideal gas:",
            questionAr = "وفق نظرية الحركة الجزيئية، مضاعفة درجة الحرارة بالكلفن لغاز مثالي:",
            optionsEn = "Stops particles|Doubles average kinetic energy|Halves pressure at fixed V|Turns gas solid",
            optionsAr = "توقف الجسيمات|تضاعف متوسط الطاقة الحركية|تقلل الضغط للنصف|تجمد الغاز",
            correctAnswer = "1",
            explanationEn = "Average kinetic energy is directly proportional to absolute temperature in Kelvin.",
            explanationAr = "متوسط الطاقة الحركية للجسيمات يتناسب طردياً مع درجة الحرارة المطلقة بالكلفن."
        ),
        QuizQuestionEntity(
            id = "q_u5_2", unitId = "unit_5", lessonId = "u5_l1",
            questionType = "STOICHIOMETRY", difficultyLevel = "MEDIUM", dokLevel = "DOK2", visualAssetId = "vis_boyle",
            questionEn = "Boyle's Law: A 4.0 L gas sample at 1.0 atm is compressed to 2.0 L at constant T. Find final pressure.",
            questionAr = "قانون بويل: غاز حجمه 4.0 لتر عند ضغط 1.0 atm ضُغط إلى 2.0 لتر بثبات الحرارة. ما الضغط الجديد؟",
            optionsEn = "0.5 atm|1.0 atm|2.0 atm|4.0 atm",
            optionsAr = "0.5 atm|1.0 atm|2.0 atm|4.0 atm",
            correctAnswer = "2",
            explanationEn = "P₂ = P₁V₁/V₂ = (1.0 × 4.0) / 2.0 = 2.0 atm.",
            explanationAr = "P₂ = (1.0 × 4.0) / 2.0 = 2.0 atm."
        ),
        QuizQuestionEntity(
            id = "q_u5_3", unitId = "unit_5", lessonId = "u5_l3",
            questionType = "TRUE_FALSE", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "True or False: Adding a catalyst increases ΔH while keeping Activation Energy Ea unchanged.",
            questionAr = "صح أم خطأ: العامل الحفاز يزيد ΔH بينما يترك طاقة التنشيط Ea ثابتة.",
            optionsEn = "True|False", optionsAr = "صح|خطأ", correctAnswer = "1",
            explanationEn = "DOK2: False! A catalyst lowers Activation Energy Ea and leaves ΔH unchanged.",
            explanationAr = "DOK2: خطأ! العامل الحفاز يخفض طاقة التنشيط Ea فقط ولا يغير ΔH."
        ),
        QuizQuestionEntity(
            id = "q_u5_4", unitId = "unit_5", lessonId = "u5_l2",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2", visualAssetId = "vis_enthalpy",
            questionEn = "An energy profile shows reactants at 60 kJ and products at 20 kJ. Calculate ΔH.",
            questionAr = "في مخطط طاقة، طاقة المتفاعلات 60 kJ والنواتج 20 kJ. احسب ΔH.",
            optionsEn = "+40 kJ (Endothermic)|-40 kJ (Exothermic)|+80 kJ (Exothermic)|0 kJ",
            optionsAr = "+40 kJ (ماص)|-40 kJ (طارد)|+80 kJ (طارد)|0 kJ",
            correctAnswer = "1",
            explanationEn = "ΔH = H_products - H_reactants = 20 - 60 = -40 kJ (Exothermic).",
            explanationAr = "ΔH = 20 - 60 = -40 kJ (تفاعل طارد للحرارة)."
        ),
        QuizQuestionEntity(
            id = "q_u5_5", unitId = "unit_5", lessonId = "u5_l3",
            questionType = "ORDERING", difficultyLevel = "HARD", dokLevel = "DOK3",
            questionEn = "Order reaction speed from SLOWEST to FASTEST for CaCO₃ + HCl:",
            questionAr = "رتّب سرعة تفاعل CaCO₃ + HCl من الأبطأ إلى الأسرع:",
            optionsEn = "Cold lump < Room chip < Hot powder|Hot powder < Room chip < Cold lump|Room chip < Cold lump < Hot powder|Hot powder < Cold lump < Room chip",
            optionsAr = "قطعة باردة < قطعة عادية < مسحوق ساخن|مسحوق ساخن < قطعة عادية < قطعة باردة|قطعة عادية < قطعة باردة < مسحوق ساخن|مسحوق ساخن < قطعة باردة < قطعة عادية",
            correctAnswer = "0",
            explanationEn = "DOK3: Higher temperature and smaller particle size (powder) drastically boost effective collision rate.",
            explanationAr = "DOK3: ارتفاع الحرارة وزيادة مساحة السطح (المسحوق) يسرّعان التصادمات الفعالة."
        ),
        QuizQuestionEntity(
            id = "q_u5_6", unitId = "unit_5", lessonId = "u5_l3",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Why do catalytic converters speed up exhaust purification?",
            questionAr = "لماذا تسرّع المحولات الحفازة تنقية عوادم السيارات؟",
            optionsEn = "They freeze the exhaust|They provide an alternate pathway with lower Ea|They add extra CO₂ fuel|They eliminate collision theory",
            optionsAr = "تجمد الغازات|توفر مساراً بديلاً بطاقة تنشيط Ea أقل|تضيف وقوداً|تلغي التصادمات",
            correctAnswer = "1",
            explanationEn = "More colliding molecules exceed the lowered activation barrier per second.",
            explanationAr = "تتيح نسبة أكبر من التصادمات الفعالة بخفض طاقة التنشيط."
        ),

        // Expanded DOK1-DOK3 Bank (+2 per unit = 40 base questions)
        QuizQuestionEntity(
            id = "q_u1_7", unitId = "unit_1", lessonId = "u1_l4",
            questionType = "MCQ", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "During an atomic emission flame test, Copper(II) chloride (Cu²⁺) turns the Bunsen flame:",
            questionAr = "في اختبار اللهب لأيونات النحاس Cu²⁺، يتلون اللهب باللون:",
            optionsEn = "Crimson Red|Emerald Green|Pale White|Colorless",
            optionsAr = "أحمر قرمزي|أخضر زمردي|أبيض باهت|عديم اللون",
            correctAnswer = "1",
            explanationEn = "Excited Cu²⁺ valence electrons emit quantized photons near 515 nm (emerald green).",
            explanationAr = "تبعث إلكترونات النحاس المثارة طيفاً مميزاً باللون الأخضر الزمردي."
        ),
        QuizQuestionEntity(
            id = "q_u1_8", unitId = "unit_1", lessonId = "u1_l2",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Which electron configuration belongs to neutral Chlorine (Z = 17)?",
            questionAr = "ما التوزيع الإلكتروني الصحيح لذرة الكلور المتعادلة (Z = 17)؟",
            optionsEn = "1s² 2s² 2p⁶ 3s² 3p⁵|1s² 2s² 2p⁶ 3s¹|1s² 2s² 2p⁴|1s² 2s² 2p⁶ 3s² 3p⁶",
            optionsAr = "1s² 2s² 2p⁶ 3s² 3p⁵|1s² 2s² 2p⁶ 3s¹|1s² 2s² 2p⁴|1s² 2s² 2p⁶ 3s² 3p⁶",
            correctAnswer = "0",
            explanationEn = "2 + 2 + 6 + 2 + 5 = 17 electrons, leaving 7 valence electrons in Group 17.",
            explanationAr = "مجموع الإلكترونات 17 في المستويات التصاعدية وتقع في المجموعة 17."
        ),
        QuizQuestionEntity(
            id = "q_u2_7", unitId = "unit_2", lessonId = "u2_l4",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Which aqueous solution lights a conductivity tester bulb most brightly?",
            questionAr = "أي محلول مائي يضيء مصباح دائرة التوصيل الكهربائي بأقوى شدة؟",
            optionsEn = "Sucrose C₁₂H₂₂O₁₁(aq)|Pure distilled H₂O|Dissolved NaCl(aq)|Vegetable oil",
            optionsAr = "محلول السكروز|الماء المقطر النقي|محلول ملح الطعام NaCl|الزيت النباتي",
            correctAnswer = "2",
            explanationEn = "Strong electrolyte NaCl dissociates completely into mobile Na⁺ and Cl⁻ ions.",
            explanationAr = "ملح الطعام إلكتروليت قوي يتفكك كلياً إلى أيونات Na⁺ وCl⁻ الحرة."
        ),
        QuizQuestionEntity(
            id = "q_u2_8", unitId = "unit_2", lessonId = "u2_l4",
            questionType = "MCQ", difficultyLevel = "HARD", dokLevel = "DOK3",
            questionEn = "DOK3: Why is CO₂ a nonpolar molecule even though each C=O bond is polar?",
            questionAr = "DOK3: لماذا يُعد جزيء CO₂ غير قطبي رغم أن رابطة C=O قطبية؟",
            optionsEn = "Carbon has no electrons|Its linear 180° shape cancels opposing bond dipoles|Oxygen is a metal|It forms hydrogen bonds",
            optionsAr = "الكربون بلا إلكترونات|الشكل الخطي 180° يلغي عزمي القطبين المتعاكسين|الأكسجين فلز|يكوّن روابط هيدروجينية",
            correctAnswer = "1",
            explanationEn = "Symmetrical linear geometry (O=C=O) makes the two equal bond dipoles cancel out.",
            explanationAr = "التماثل الخطي بزاوية 180° يلغي تأثير الاستقطاب المتعاكس بين ذرتي الأكسجين."
        ),
        QuizQuestionEntity(
            id = "q_u3_7", unitId = "unit_3", lessonId = "u3_l2",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "In Zn(s) + CuSO₄(aq) → ZnSO₄(aq) + Cu(s), why does Zinc displace Copper?",
            questionAr = "في تفاعل Zn + CuSO₄ → ZnSO₄ + Cu، لماذا يحل الخارصين محل النحاس؟",
            optionsEn = "Copper is liquid|Zinc sits higher on the metal activity series than Copper|Zinc is a noble gas|Water freezes copper",
            optionsAr = "النحاس سائل|الخارصين أنشط كيميائياً من النحاس في سلسلة النشاط|الخارصين غاز نبيل|الماء يجمد النحاس",
            correctAnswer = "1",
            explanationEn = "More reactive metals oxidize and displace less reactive metal cations from solution.",
            explanationAr = "الفلز الأنشط يتأكسد بسهولة ويحل محل أيونات الفلز الأقل نشاطاً في المحلول."
        ),
        QuizQuestionEntity(
            id = "q_u3_8", unitId = "unit_3", lessonId = "u3_l3",
            questionType = "STOICHIOMETRY", difficultyLevel = "EASY", dokLevel = "DOK1", visualAssetId = "vis_mole",
            questionEn = "How many moles are present in 100.0 g of CaCO₃ (M = 100.0 g/mol)?",
            questionAr = "كم عدد المولات في 100.0 جم من كربونات الكالسيوم CaCO₃ (M = 100.0 جم/مول)؟",
            optionsEn = "0.25 mol|0.50 mol|1.00 mol|2.00 mol",
            optionsAr = "0.25 مول|0.50 مول|1.00 مول|2.00 مول",
            correctAnswer = "2",
            explanationEn = "n = m / M = 100.0 / 100.0 = 1.00 mol.",
            explanationAr = "n = m / M = 100.0 / 100.0 = 1.00 مول."
        ),
        QuizQuestionEntity(
            id = "q_u4_7", unitId = "unit_4", lessonId = "u4_l3",
            questionType = "STOICHIOMETRY", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Titration: 25.0 mL of HCl neutralizes completely with 25.0 mL of 0.50 M NaOH. What is HCl molarity?",
            questionAr = "معايرة: تعادل 25.0 مل من HCl تماماً مع 25.0 مل من NaOH بتركيز 0.50 M. ما تركيز الحمض؟",
            optionsEn = "0.25 M|0.50 M|1.00 M|2.00 M",
            optionsAr = "0.25 M|0.50 M|1.00 M|2.00 M",
            correctAnswer = "1",
            explanationEn = "MₐVₐ = M_bV_b → Mₐ = (0.50 × 25.0) / 25.0 = 0.50 M.",
            explanationAr = "بتطبيق MₐVₐ = M_bV_b يكون تركيز الحمض 0.50 M."
        ),
        QuizQuestionEntity(
            id = "q_u4_8", unitId = "unit_4", lessonId = "u4_l1",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2", visualAssetId = "vis_ph",
            questionEn = "In Red Cabbage natural indicator, a basic solution (pH > 8) shifts from violet toward:",
            questionAr = "في كاشف الملفوف الأحمر الطبيعي، يتحول المحلول القاعدي (pH > 8) من البنفسجي إلى:",
            optionsEn = "Bright Red|Turquoise / Blue-Green|Colorless|Black",
            optionsAr = "أحمر ساطع|تركواز / أزرق مخضر|عديم اللون|أسود",
            correctAnswer = "1",
            explanationEn = "Anthocyanin indicator shifts red in acids, violet at pH 7, and turquoise/green in bases.",
            explanationAr = "صبغة الأنثوسيانين تتحول للأحمر في الحمض وللتركواز والأخضر في القواعد."
        ),
        QuizQuestionEntity(
            id = "q_u5_7", unitId = "unit_5", lessonId = "u5_l1",
            questionType = "STOICHIOMETRY", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Charles's Law: A 2.0 L Helium balloon at 300 K is heated to 600 K at constant pressure. New volume?",
            questionAr = "قانون شارل: بالون هيليوم حجمه 2.0 لتر عند 300 K سُخّن إلى 600 K بثبات الضغط. الحجم الجديد؟",
            optionsEn = "1.0 L|2.0 L|4.0 L|6.0 L",
            optionsAr = "1.0 L|2.0 L|4.0 L|6.0 L",
            correctAnswer = "2",
            explanationEn = "V₂ = V₁ × (T₂ / T₁) = 2.0 × (600 / 300) = 4.0 L.",
            explanationAr = "يتناسب الحجم طردياً مع الحرارة بالكلفن: 2.0 × (600/300) = 4.0 لتر."
        ),
        QuizQuestionEntity(
            id = "q_u5_8", unitId = "unit_5", lessonId = "u5_l5",
            questionType = "MCQ", difficultyLevel = "HARD", dokLevel = "DOK3", visualAssetId = "vis_equilibrium",
            questionEn = "DOK3: In N₂O₄(colorless) + Heat ⇌ 2NO₂(brown), placing the sealed tube in HOT water shifts equilibrium:",
            questionAr = "DOK3: في الاتزان N₂O₄(عديم اللون) + حرارة ⇌ 2NO₂(بني)، وضع الأنبوب في ماء ساخن يزيح الاتزان نحو:",
            optionsEn = "Right (darker brown NO₂)|Left (paler colorless N₂O₄)|Freezes solid|Zero shift",
            optionsAr = "اليمين (يزداد اللون البني NO₂)|اليسار (يبهت اللون)|يتجمد|لا يتغير",
            correctAnswer = "0",
            explanationEn = "Le Chatelier: adding heat to an endothermic forward reaction drives it toward products (brown NO₂).",
            explanationAr = "وفق مبدأ لوشاتيليه، التسخين يدفع التفاعل الماص للحرارة نحو النواتج (NO₂ البني)."
        )
    ) + ChemSeedExtendedLessons.extraQuizQuestions + ChemQuizBankUnit12.questions + ChemQuizBankUnit34.questions + ChemQuizBankUnit5.questions

    val labReport = LabReportEntity(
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

    val virtualLabs = listOf(
        VirtualLabProgressEntity(id = "vinegar_baking_soda", paramA = 100, paramB = 10),
        VirtualLabProgressEntity(id = "indicators_dissolving", paramA = 100, paramB = 0),
        VirtualLabProgressEntity(id = "titration_burette", paramA = 0, paramB = 0),
        VirtualLabProgressEntity(id = "rate_temperature", paramA = 35, paramB = 1),
        VirtualLabProgressEntity(id = "boyles_law_piston", paramA = 50, paramB = 0)
    )

    val students = listOf(
        StudentProfileEntity(name = "Layla Al-Mansoor", gradeSection = "Grade 10 - A", localNotes = "Strong lab precision", xpBonus = 40, isSelected = true),
        StudentProfileEntity(name = "Omar Al-Nuaimi", gradeSection = "Grade 10 - A", localNotes = "Active in stoichiometry", xpBonus = 20, isSelected = false),
        StudentProfileEntity(name = "Sara Al-Hashimi", gradeSection = "Grade 10 - B", localNotes = "Preparing indicator report", xpBonus = 30, isSelected = false)
    )

    val classes = listOf(
        TeacherClassEntity(
            className = "Grade 10 - Section A (Advanced)",
            gradeSection = "Grade 10 - Section A",
            joinCode = "CHEM10A",
            teacherNotes = "Prepared by: Mrs. Israa Abu Saada • Morning lab cohort",
            announcementText = "Complete Vinegar & Baking Soda and Burette Titration labs this week."
        ),
        TeacherClassEntity(
            className = "Grade 10 - Section B (General)",
            gradeSection = "Grade 10 - Section B",
            joinCode = "CHEM10B",
            teacherNotes = "Prepared by: Mrs. Israa Abu Saada • Afternoon bilingual cohort",
            announcementText = "Review Unit 1 atomic structure with Game City challenges."
        )
    )

    val assignments = listOf(
        TeacherAssignmentEntity(
            unitId = "unit_4",
            titleEn = "Vinegar & Baking Soda Inquiry Report",
            titleAr = "تقرير استقصاء الخل والبيكربونات",
            descriptionEn = "Run at least 2 trials in Virtual Lab #1 and submit observations & PDF conclusion.",
            descriptionAr = "نفّذ محاولتين في المختبر الافتراضي الأول وأرسل الملاحظات والاستنتاج.",
            dueDateText = "2026-12-18",
            targetStudentName = "Layla Al-Mansoor",
            differentiationTrack = "STANDARD",
            isSubmitted = false
        ),
        TeacherAssignmentEntity(
            unitId = "unit_4",
            titleEn = "Burette Titration Precision Challenge",
            titleAr = "تحدي دقة المعايرة بالسحاحة",
            descriptionEn = "Reach pale pink phenolphthalein endpoint within ±0.5 mL of 25.0 mL NaOH.",
            descriptionAr = "صل إلى نقطة التكافؤ الوردية الفاتحة بدقة ±0.5 مل.",
            dueDateText = "2026-12-20",
            targetStudentName = "ALL",
            differentiationTrack = "ENRICHMENT",
            isSubmitted = false
        ),
        TeacherAssignmentEntity(
            unitId = "unit_1",
            titleEn = "Atomic Number & Isotopes Guided Check",
            titleAr = "مراجعة مبسطة: العدد الذري والنظائر",
            descriptionEn = "Review Unit 1 Lesson 1 with Simplified Reading + complete the 6-question practice quiz.",
            descriptionAr = "راجع درس النظائر بالقراءة المبسطة وأكمل الاختبار التفاعلي.",
            dueDateText = "2026-12-16",
            targetStudentName = "Omar Al-Nuaimi",
            differentiationTrack = "REMEDIAL",
            isSubmitted = true,
            studentSubmissionText = "Completed atom builder game and exit ticket!",
            teacherGrade = "92/100",
            teacherFeedback = "Excellent neutron calculations! Keep going — Mrs. Israa Abu Saada"
        )
    )

    val chatMessages = listOf(
        LocalChatMessageEntity(
            senderName = "Mrs. Israa Abu Saada",
            senderRole = "TEACHER",
            messageText = "Welcome to Chemistry Universe! Try the Vinegar + Baking Soda simulation and Burette Titration lab. | أهلاً بكم في عالم الكيمياء! جرّبوا محاكاة الخل والبيكربونات والمعايرة بالسحاحة.",
            timestamp = System.currentTimeMillis() - 3600_000L
        ),
        LocalChatMessageEntity(
            senderName = "Layla Al-Mansoor",
            senderRole = "STUDENT",
            messageText = "I noticed the flask temperature dropped by 2.8°C during the reaction! Is that endothermic? | لاحظت انخفاض حرارة الدورق بمقدار 2.8 درجة، هل هذا تفاعل ماص للحرارة؟",
            timestamp = System.currentTimeMillis() - 1800_000L
        ),
        LocalChatMessageEntity(
            senderName = "Mrs. Israa Abu Saada",
            senderRole = "TEACHER",
            messageText = "Yes, excellent observation! Thermal energy is absorbed as carbonic acid decomposes into water and CO₂. | نعم، ملاحظة ممتازة! التفاعل يمتص حرارة لتفكك حمض الكربونيك.",
            timestamp = System.currentTimeMillis() - 900_000L
        )
    )
}
