package com.example.domain.model

import com.example.data.local.QuizQuestionEntity

object ChemQuizBankUnit5 {
    val questions: List<QuizQuestionEntity> = listOf(
        // ==================== UNIT 5 (43 new + 12 existing = 55) ====================
        // --- u5_l1: States of Matter & Kinetic Molecular Theory (8 new) ---
        QuizQuestionEntity(
            id = "q_u5_l1_01", unitId = "unit_5", lessonId = "u5_l1",
            questionType = "MCQ", difficultyLevel = "EASY", dokLevel = "DOK1", visualAssetId = "vis_boyle",
            questionEn = "Diagram [Boyle's Syringe]: Pushing the piston inward to halve gas volume (at constant T) causes wall collision frequency and pressure to:",
            questionAr = "المخطط [مكبس بويل]: ضغط المكبس لتقليص الحجم إلى النصف (بثبات الحرارة) يجعل عدد التصادمات والضغط:",
            optionsEn = "Double (2×)|Drop by half (0.5×)|Stay zero|Turn into solid ice",
            optionsAr = "يتضاعف (2×)|ينخفض للنصف|ينعدم|يتجمد",
            correctAnswer = "0",
            explanationEn = "Halving container volume doubles collisions per unit area per second → Pressure doubles (P₁V₁ = P₂V₂).",
            explanationAr = "تقليص الحجم للنصف يضاعف تصادم الجزيئات بالجدار فيتضاعف الضغط."
        ),
        QuizQuestionEntity(
            id = "q_u5_l1_02", unitId = "unit_5", lessonId = "u5_l1",
            questionType = "TRUE_FALSE", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "True or False: In solids, particles vibrate around fixed positions rather than sliding freely past each other.",
            questionAr = "صح أم خطأ: تهتز جسيمات المادة الصلبة في مواضعها الثابتة ولا تنساب بحرية كالسوائل.",
            optionsEn = "True|False", optionsAr = "صح|خطأ", correctAnswer = "0",
            explanationEn = "Strong attractions lock solid particles into ordered vibrating lattices (fixed shape & volume).",
            explanationAr = "تتماسك جسيمات الصلب في مواضع ثابتة وتهتز موضعياً مما يمنحه شكلاً وحجماً ثابتين."
        ),
        QuizQuestionEntity(
            id = "q_u5_l1_03", unitId = "unit_5", lessonId = "u5_l1",
            questionType = "ORDERING", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "Order states of matter from LOWEST kinetic energy & spacing to HIGHEST: (1) Gas  (2) Solid  (3) Liquid",
            questionAr = "رتّب حالات المادة من الأقل طاقة حركية وتباعداً إلى الأعلى: (1) غاز  (2) صلب  (3) سائل",
            optionsEn = "Solid < Liquid < Gas|Gas < Liquid < Solid|Liquid < Solid < Gas|Solid < Gas < Liquid",
            optionsAr = "صلب < سائل < غاز|غاز < سائل < صلب|سائل < صلب < غاز|صلب < غاز < سائل",
            correctAnswer = "0",
            explanationEn = "Solids vibrate tightly, liquids slide closely, and gases move rapidly far apart.",
            explanationAr = "الصلب متقارب ومهتز، السائل ينزلق، والغاز متباعد وسريع الحركة."
        ),
        QuizQuestionEntity(
            id = "q_u5_l1_04", unitId = "unit_5", lessonId = "u5_l1",
            questionType = "SHORT_ANSWER", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "Convert 100 °C to Kelvin temperature (T_K = °C + 273).",
            questionAr = "حوّل 100 درجة مئوية إلى مقياس كلفن (T = °C + 273).",
            optionsEn = "", optionsAr = "", correctAnswer = "373|373K|373.15",
            explanationEn = "100 + 273 = 373 K.",
            explanationAr = "100 + 273 = 373 K."
        ),
        QuizQuestionEntity(
            id = "q_u5_l1_05", unitId = "unit_5", lessonId = "u5_l1",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "At identical temperature 25 °C, which gas molecule diffuses fastest across a room: H₂ (M=2), He (M=4), NH₃ (M=17), or CO₂ (M=44)?",
            questionAr = "عند درجة الحرارة نفسها 25°م، أي غاز ينتشر بأقصى سرعة في الغرفة: H₂ (M=2) أم He (M=4) أم NH₃ (M=17) أم CO₂ (M=44)؟",
            optionsEn = "Hydrogen H₂ (lightest molar mass = highest average speed)|CO₂ (heaviest mass)|NH₃|All travel identically",
            optionsAr = "الهيدروجين H₂ (أخف كتلة مولية = أسرع حركة)|CO₂ (الأثقل)|NH₃|كلها بالسرعة نفسها",
            correctAnswer = "0",
            explanationEn = "By KE = ½mv², identical average kinetic energy means the lightest molecule (H₂) moves fastest.",
            explanationAr = "بتساوي الطاقة الحركية ½mv² يكون الجزيء الأخف كتلة هو الأعلى سرعةً وانتشاراً."
        ),
        QuizQuestionEntity(
            id = "q_u5_l1_06", unitId = "unit_5", lessonId = "u5_l1",
            questionType = "STOICHIOMETRY", difficultyLevel = "MEDIUM", dokLevel = "DOK2", visualAssetId = "vis_boyle",
            questionEn = "Boyle's Law: 3.0 L of Argon at 4.0 atm expands to 6.0 L at constant temperature. Find new pressure P₂:",
            questionAr = "قانون بويل: تمدد 3.0 لتر أرغون عند ضغط 4.0 atm إلى 6.0 لتر بثبات الحرارة. احسب الضغط الجديد:",
            optionsEn = "2.0 atm|8.0 atm|1.5 atm|0.5 atm",
            optionsAr = "2.0 atm|8.0 atm|1.5 atm|0.5 atm",
            correctAnswer = "0",
            explanationEn = "P₂ = (4.0 × 3.0) / 6.0 = 2.0 atm.",
            explanationAr = "P₂ = (4.0 × 3.0) / 6.0 = 2.0 atm."
        ),
        QuizQuestionEntity(
            id = "q_u5_l1_07", unitId = "unit_5", lessonId = "u5_l1",
            questionType = "FILL_BLANK", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "Fill the blank: Gases are easily ______ because huge empty space exists between fast-moving molecules.",
            questionAr = "أكمل الفراغ: الغازات قابلة لـ ______ بسهولة نظراً لوجود فراغات كبيرة جداً بين جزيئاتها.",
            optionsEn = "", optionsAr = "", correctAnswer = "compressible|compressed|انضغاط|الانضغاط|للانضغاط",
            explanationEn = "Vast empty intermolecular space lets gas pistons squeeze molecules closer together.",
            explanationAr = "المسافات الشاسعة بين جسيمات الغاز تسمح بانضغاطه بسهولة."
        ),
        QuizQuestionEntity(
            id = "q_u5_l1_08", unitId = "unit_5", lessonId = "u5_l1",
            questionType = "MCQ", difficultyLevel = "HARD", dokLevel = "DOK3",
            questionEn = "Why do car tire pressures rise after highway driving on a hot UAE afternoon?",
            questionAr = "لماذا يرتفع ضغط إطارات السيارة بعد القيادة على طريق سريع في يوم حار؟",
            optionsEn = "Higher Kelvin temperature speeds up trapped air molecules inside constant-volume tires, causing harder wall collisions|Extra air leaks inside through rubber|Tires freeze larger|Gravity decreases",
            optionsAr = "ارتفاع الحرارة يزيد سرعة جزيئات الهواء المحبوس فتصطدم بجدار الإطار بقوة وتردد أكبر|يتسرب هواء للداخل|يتجمد الإطار|تقل الجاذبية",
            correctAnswer = "0",
            explanationEn = "Gay-Lussac's relationship (P/T = const at fixed V): faster thermal motion produces higher pressure.",
            explanationAr = "ثبات الحجم وارتفاع الحرارة بالكلفن يزيد قوة وتكرار تصادمات الهواء فيرتفع الضغط."
        ),

        // --- u5_l2: Exothermic vs. Endothermic & Activation Energy (9 new) ---
        QuizQuestionEntity(
            id = "q_u5_l2_01", unitId = "unit_5", lessonId = "u5_l2",
            questionType = "MCQ", difficultyLevel = "EASY", dokLevel = "DOK1", visualAssetId = "vis_enthalpy",
            questionEn = "Diagram [Energy Profile]: In an EXOTHERMIC reaction, how does product enthalpy compare to reactant enthalpy?",
            questionAr = "المخطط [مخطط الطاقة]: في التفاعل الطارد للحرارة، كيف تكون طاقة النواتج مقارنة بطاقة المتفاعلات؟",
            optionsEn = "Products sit LOWER than reactants (ΔH < 0)|Products sit HIGHER than reactants (ΔH > 0)|Activation peak is negative|Enthalpy is zero",
            optionsAr = "طاقة النواتج أقل من طاقة المتفاعلات (ΔH < 0)|النواتج أعلى (ΔH > 0)|طاقة التنشيط سالبة|المحتوى صفر",
            correctAnswer = "0",
            explanationEn = "Surplus chemical energy releases into the surroundings, leaving lower-energy products (ΔH < 0).",
            explanationAr = "يفقد النظام طاقة للوسط فتستقر النواتج عند مستوى طاقة أدنى (ΔH سالبة)."
        ),
        QuizQuestionEntity(
            id = "q_u5_l2_02", unitId = "unit_5", lessonId = "u5_l2",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2", visualAssetId = "vis_enthalpy",
            questionEn = "On a potential energy diagram, Reactants = 40 kJ, Transition Peak = 110 kJ, Products = 90 kJ. Find Ea and ΔH:",
            questionAr = "في مخطط طاقة: المتفاعلات 40 kJ، القمة 110 kJ، النواتج 90 kJ. احسب طاقة التنشيط Ea و ΔH:",
            optionsEn = "Ea = +70 kJ, ΔH = +50 kJ (Endothermic)|Ea = +110 kJ, ΔH = -50 kJ|Ea = +20 kJ, ΔH = -70 kJ|Ea = +70 kJ, ΔH = -50 kJ (Exothermic)",
            optionsAr = "Ea = +70 kJ و ΔH = +50 kJ (ماص)|Ea = 110 و ΔH = -50|Ea = 20 و ΔH = -70|Ea = 70 و ΔH = -50",
            correctAnswer = "0",
            explanationEn = "Ea = Peak - Reactants = 110 - 40 = +70 kJ; ΔH = Products - Reactants = 90 - 40 = +50 kJ (Endothermic).",
            explanationAr = "Ea = 110 − 40 = +70 kJ، وΔH = 90 − 40 = +50 kJ (ماص للحرارة)."
        ),
        QuizQuestionEntity(
            id = "q_u5_l2_03", unitId = "unit_5", lessonId = "u5_l2",
            questionType = "STOICHIOMETRY", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Calorimetry: A 100 g water bath warms from 20.0 °C to 30.0 °C (c = 4.18 J/g·°C). Calculate heat q absorbed by water:",
            questionAr = "المسعر: ارتفعت حرارة 100 جم ماء من 20.0°م إلى 30.0°م (c = 4.18). احسب كمية الحرارة q:",
            optionsEn = "4,180 J (4.18 kJ)|418 J|41,800 J|836 J",
            optionsAr = "4,180 جول (4.18 kJ)|418 جول|41,800 جول|836 جول",
            correctAnswer = "0",
            explanationEn = "q = m·c·ΔT = 100 × 4.18 × (30 - 20) = 4,180 J.",
            explanationAr = "q = 100 × 4.18 × 10 = 4,180 جول."
        ),
        QuizQuestionEntity(
            id = "q_u5_l2_04", unitId = "unit_5", lessonId = "u5_l2",
            questionType = "TRUE_FALSE", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "True or False: Instant cold packs use Ammonium Nitrate dissolving in water, an endothermic process that absorbs heat.",
            questionAr = "صح أم خطأ: تعتمد كمادات التبريد الفورية على ذوبان نترات الأمونيوم الماص للحرارة الذي يمتص حرارة المحلول.",
            optionsEn = "True|False", optionsAr = "صح|خطأ", correctAnswer = "0",
            explanationEn = "Endothermic dissolution drops water temperature rapidly to cool sports injuries.",
            explanationAr = "ذوبان نترات الأمونيوم ماص للحرارة فيبرد الكيس فوراً."
        ),
        QuizQuestionEntity(
            id = "q_u5_l2_05", unitId = "unit_5", lessonId = "u5_l2",
            questionType = "FILL_BLANK", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "Fill the blank: The minimum collision energy needed to climb the transition barrier and start a reaction is called ______ energy (Ea).",
            questionAr = "أكمل الفراغ: الحد الأدنى من الطاقة اللازم لبدء التفاعل وتجاوز المعقد المنشط يسمى طاقة ______ (Ea).",
            optionsEn = "", optionsAr = "", correctAnswer = "activation|Activation|التنشيط|تنشيط",
            explanationEn = "Activation Energy Ea represents the barrier height from reactants up to the transition state.",
            explanationAr = "تُسمى طاقة التنشيط Ea."
        ),
        QuizQuestionEntity(
            id = "q_u5_l2_06", unitId = "unit_5", lessonId = "u5_l2",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Bond breaking requires absorbing energy (endothermic), whereas forming new product bonds:",
            questionAr = "تكسير الروابط في المتفاعلات عملية ماصة تحتاج طاقة، بينما تكوين الروابط الجديدة في النواتج:",
            optionsEn = "Releases energy (exothermic)|Absorbs nuclear radiation|Destroys all mass|Freezes gases",
            optionsAr = "يطلق طاقة (طارد للحرارة)|يمتص إشعاعاً نووياً|يدمر الكتلة|يجمد الغازات",
            correctAnswer = "0",
            explanationEn = "Breaking bonds costs energy (+); forming stable product bonds releases energy (-).",
            explanationAr = "تكوين الروابط يطلق طاقة مستقرة، وإذا فاق الطاقة الممتصة للتكسير كان التفاعل طارداً إجمالاً."
        ),
        QuizQuestionEntity(
            id = "q_u5_l2_07", unitId = "unit_5", lessonId = "u5_l2",
            questionType = "SHORT_ANSWER", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "In an energy profile, Reactants sit at 80 kJ and Products sit at 35 kJ. State ΔH in kJ (include - or + sign).",
            questionAr = "في مخطط طاقة، المتفاعلات عند 80 kJ والنواتج عند 35 kJ. احسب ΔH بوحدة kJ مع الإشارة.",
            optionsEn = "", optionsAr = "", correctAnswer = "-45|-45 kJ|-45kJ",
            explanationEn = "ΔH = H_products - H_reactants = 35 - 80 = -45 kJ (Exothermic).",
            explanationAr = "ΔH = 35 − 80 = -45 kJ."
        ),
        QuizQuestionEntity(
            id = "q_u5_l2_08", unitId = "unit_5", lessonId = "u5_l2",
            questionType = "MATCHING", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "Match examples: [1] Burning Methane  [2] Baking Soda + Vinegar  [3] Melting Ice",
            questionAr = "طابق التغيرات: [1] احتراق الميثان  [2] خل + بيكربونات  [3] انصهار الجليد",
            optionsEn = "1-Exothermic, 2-Endothermic, 3-Endothermic|1-Endothermic, 2-Exothermic, 3-Exothermic|1-Exothermic, 2-Exothermic, 3-Endothermic|All Exothermic",
            optionsAr = "1-طارد، 2-ماص، 3-ماص|1-ماص، 2-طارد، 3-طارد|1-طارد، 2-طارد، 3-ماص|كلها طاردة",
            correctAnswer = "0",
            explanationEn = "Combustion releases heat (-ΔH); vinegar+soda and melting ice absorb heat (+ΔH).",
            explanationAr = "الاحتراق طارد للحرارة، بينما الخل+البيكربونات وانصهار الجليد ماصان للحرارة."
        ),
        QuizQuestionEntity(
            id = "q_u5_l2_09", unitId = "unit_5", lessonId = "u5_l2",
            questionType = "MCQ", difficultyLevel = "HARD", dokLevel = "DOK3", visualAssetId = "vis_enthalpy",
            questionEn = "If forward activation energy Ea(fwd) = 60 kJ and enthalpy ΔH = -40 kJ (exothermic), what is the REVERSE activation energy Ea(rev)?",
            questionAr = "إذا كانت طاقة التنشيط الأمامية 60 kJ و ΔH = -40 kJ (طارد)، فكم تبلغ طاقة التنشيط للتفاعل العكسي؟",
            optionsEn = "100 kJ|20 kJ|40 kJ|60 kJ",
            optionsAr = "100 kJ|20 kJ|40 kJ|60 kJ",
            correctAnswer = "0",
            explanationEn = "Climbing back from Products (-40 relative to reactants) up to the peak (+60) takes 60 + 40 = 100 kJ!",
            explanationAr = "للعودة من النواتج المنخفضة (-40) إلى القمة (+60) يلزم الصعود 40 + 60 = 100 kJ."
        ),

        // --- u5_l3: Reaction Rates, Collision Theory & Catalysts (7 new) ---
        QuizQuestionEntity(
            id = "q_u5_l3_01", unitId = "unit_5", lessonId = "u5_l3",
            questionType = "MCQ", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "According to Collision Theory, what TWO requirements make a collision 'effective'?",
            questionAr = "حسب نظرية التصادم، ما الشرطان اللازمان لحدوث تصادم فعّال ينتج تفاعلاً؟",
            optionsEn = "Energy ≥ Activation Energy (Ea) AND proper spatial orientation|Zero velocity and dark lighting|Equal molar masses and magnetic spin|Freezing below 0 °C",
            optionsAr = "طاقة ≥ طاقة التنشيط Ea والاتجاه الهندسي المناسب|توقف الحركة والظلام|تساوي الكتل المولية|التجميد",
            correctAnswer = "0",
            explanationEn = "Particles must collide fast enough to exceed Ea and align reactive bonds correctly.",
            explanationAr = "يجب أن يتصادم الجسيمان بطاقة كافية لتجاوز Ea وباتجاه صحيح."
        ),
        QuizQuestionEntity(
            id = "q_u5_l3_02", unitId = "unit_5", lessonId = "u5_l3",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Why does heating a chemical reaction speed up the rate dramatically?",
            questionAr = "لماذا يسرّع التسخين معدل التفاعل الكيميائي بشكل ملحوظ؟",
            optionsEn = "More molecules move faster AND far more collisions exceed Activation Energy Ea|Heating reduces particle count|Heating raises Ea|Heating deletes catalysts",
            optionsAr = "تزداد سرعة الجزيئات فتتضاعف نسبة التصادمات التي تتجاوز طاقة التنشيط Ea|يقل عدد الجسيمات|يرتفع حاجز Ea|يختفي الحفاز",
            correctAnswer = "0",
            explanationEn = "A small +10 °C rise roughly doubles the fraction of collisions surpassing Ea.",
            explanationAr = "رفع الحرارة يزيد الطاقة الحركية فتقوى التصادمات ويتضاعف عدد الجسيمات المتجاوزة لـ Ea."
        ),
        QuizQuestionEntity(
            id = "q_u5_l3_03", unitId = "unit_5", lessonId = "u5_l3",
            questionType = "TRUE_FALSE", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "True or False: A catalyst is permanently consumed inside products after speeding up a reaction.",
            questionAr = "صح أم خطأ: يُستهلك العامل الحفاز نهائياً في التفاعل ولا يمكن استرجاعه بعد انتهائه.",
            optionsEn = "True|False", optionsAr = "صح|خطأ", correctAnswer = "1",
            explanationEn = "False — a catalyst accelerates reaction rate without being permanently consumed (e.g., MnO₂ decomposing H₂O₂).",
            explanationAr = "خطأ — يسرّع العامل الحفاز التفاعل ويخرج كيميائياً دون استهلاك."
        ),
        QuizQuestionEntity(
            id = "q_u5_l3_04", unitId = "unit_5", lessonId = "u5_l3",
            questionType = "FILL_BLANK", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "Fill the blank: Crushing a solid marble chunk into fine powder accelerates reaction rate by increasing exposed ______ area.",
            questionAr = "أكمل الفراغ: طحن قطعة الرخام إلى مسحوق ناعم يسرّع التفاعل بزيادة مساحة ______ المعرض للتصادم.",
            optionsEn = "", optionsAr = "", correctAnswer = "surface|Surface|السطح|سطح",
            explanationEn = "Grinding exposes many more solid particles to acid collisions per second.",
            explanationAr = "زيادة مساحة السطح تضاعف نقاط التلامس والتصادم مع الحمض."
        ),
        QuizQuestionEntity(
            id = "q_u5_l3_05", unitId = "unit_5", lessonId = "u5_l3",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "How do biological ENZYMES speed up reactions inside living cells at mild body temperature (37 °C)?",
            questionAr = "كيف تسرّع الإنزيمات الحيوية التفاعلات داخل جسم الإنسان عند درجة 37°م المعتدلة؟",
            optionsEn = "They act as biological catalysts lowering Activation Energy Ea|They boil cell water to 120 °C|They turn cells into NaCl|They block all collisions",
            optionsAr = "تعمل كعوامل حفازة حيوية تخفض طاقة التنشيط Ea|تغلي الماء داخل الخلية|تحول الخلايا لملح|تمنع التصادمات",
            correctAnswer = "0",
            explanationEn = "Enzymes bind substrates specifically to lower Ea without heating the cell.",
            explanationAr = "الإنزيمات محفزات بروتينية تخفض حاجز طاقة التنشيط داخل الكائنات الحية."
        ),
        QuizQuestionEntity(
            id = "q_u5_l3_06", unitId = "unit_5", lessonId = "u5_l3",
            questionType = "MCQ", difficultyLevel = "HARD", dokLevel = "DOK3",
            questionEn = "Graph Check: On a CO₂ volume vs time curve for CaCO₃ + HCl, how can you tell Trial 2 was FASTER than Trial 1 if both used identical limiting moles?",
            questionAr = "منحنى السرعة: في رسم حجم غاز CO₂ مع الزمن، كيف تميز أن المحاولة 2 كانت أسرع من 1 رغم تساوي كمية المتفاعل المحدد؟",
            optionsEn = "Trial 2 has a steeper initial slope and flattens out earlier at the same final volume|Trial 2 produces zero CO₂|Trial 2 ends at half the volume|Trial 2 slopes downward below zero",
            optionsAr = "منحنى 2 يكون ميله الابتدائي أكثر انحداراً ويصل للثبات الأفقي أبكر عند الارتفاع النهائي نفسه|ينتج صفراً|يصل لنصف الحجم|يهبط تحت الصفر",
            correctAnswer = "0",
            explanationEn = "Faster rate = steeper slope initially, plateauing sooner at identical final total gas yield.",
            explanationAr = "الميل الأكثر انحداراً يعني سرعة أكبر، والوصول للثبات مبكراً عند الارتفاع نفسه يثبت تساوي الكمية."
        ),
        QuizQuestionEntity(
            id = "q_u5_l3_07", unitId = "unit_5", lessonId = "u5_l3",
            questionType = "SHORT_ANSWER", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "What black solid catalyst is dropped into Hydrogen Peroxide (H₂O₂) in 'Elephant Toothpaste' or Lab #16 to rapidly release O₂?",
            questionAr = "ما اسم أو صيغة العامل الحفاز الأسود المضاف لفوق أكسيد الهيدروجين H₂O₂ لتسريع تفككه وإطلاق O₂؟",
            optionsEn = "", optionsAr = "", correctAnswer = "MnO2|mno2|MnO₂|manganese dioxide|ثاني أكسيد المنغنيز",
            explanationEn = "Manganese(IV) oxide (MnO₂) rapidly catalyzes 2H₂O₂ → 2H₂O + O₂↑.",
            explanationAr = "ثاني أكسيد المنغنيز MnO₂ عامل حفاز فعال جداً لتفكك H₂O₂."
        ),

        // --- u5_l4: Gas Laws: Boyle's, Charles's & Heating Curves (9 new) ---
        QuizQuestionEntity(
            id = "q_u5_l4_01", unitId = "unit_5", lessonId = "u5_l4",
            questionType = "MCQ", difficultyLevel = "EASY", dokLevel = "DOK1", visualAssetId = "vis_heating",
            questionEn = "Diagram [Heating Curve]: On a water heating curve starting from -20 °C ice to 120 °C steam, how many flat plateaus appear?",
            questionAr = "المخطط [منحنى التسخين]: عند تسخين جليد من -20°م إلى بخار عند 120°م، كم منطقة أفقية ثابتة الحرارة تظهر؟",
            optionsEn = "Two plateaus (Melting at 0 °C and Boiling at 100 °C)|Zero plateaus|Five plateaus|One plateau at 50 °C",
            optionsAr = "منطقتان (الانصهار عند 0°م والغليان عند 100°م)|صفر|خمس مناطق|واحدة عند 50°م",
            correctAnswer = "0",
            explanationEn = "Phase changes absorb latent heat at constant temperature during melting (0 °C) and boiling (100 °C).",
            explanationAr = "تثبت درجة الحرارة عند التحولين: الانصهار (0°م) والغليان (100°م)."
        ),
        QuizQuestionEntity(
            id = "q_u5_l4_02", unitId = "unit_5", lessonId = "u5_l4",
            questionType = "STOICHIOMETRY", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Charles's Law: 4.0 L of gas at 27 °C (300 K) cools at constant pressure to -123 °C (150 K). Find final volume V₂:",
            questionAr = "قانون شارل: غاز حجمه 4.0 لتر عند 27°م (300 K) بُرّد بثبات الضغط إلى -123°م (150 K). ما حجمه الجديد؟",
            optionsEn = "2.0 L|4.0 L|8.0 L|1.0 L",
            optionsAr = "2.0 L|4.0 L|8.0 L|1.0 L",
            correctAnswer = "0",
            explanationEn = "Halving absolute Kelvin temperature (300 K → 150 K) halves volume: 4.0 × (150/300) = 2.0 L.",
            explanationAr = "انخفاض حرارة كلفن للنصف ينقص الحجم للنصف ليصبح 2.0 لتر."
        ),
        QuizQuestionEntity(
            id = "q_u5_l4_03", unitId = "unit_5", lessonId = "u5_l4",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2", visualAssetId = "vis_heating",
            questionEn = "Why does the vaporization plateau at 100 °C last longer than the melting plateau at 0 °C for the same water sample?",
            questionAr = "لماذا تكون مرحلة الغليان (100°م) أطول وتستهلك طاقة أكبر من مرحلة الانصهار (0°م) للعينة نفسها؟",
            optionsEn = "Vaporizing breaks EVERY hydrogen bond completely apart, whereas melting only loosens rigid ice|Ice is heavier than liquid|Water boils at 0 °C|Steam freezes at 100 °C",
            optionsAr = "التبخر يفك كل الروابط الهيدروجينية تماماً، بينما الانصهار يفكك الانتظام البلوري جزئياً فقط|الثلج أثقل|يغلي عند الصفر|البخار يتجمد",
            correctAnswer = "0",
            explanationEn = "Latent heat of vaporization (~2260 J/g) far exceeds heat of fusion (~334 J/g).",
            explanationAr = "الحرارة الكامنة للتبخر أكبر بكثير لأنها تفصل الجزيئات تماماً إلى غاز حر."
        ),
        QuizQuestionEntity(
            id = "q_u5_l4_04", unitId = "unit_5", lessonId = "u5_l4",
            questionType = "TRUE_FALSE", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "True or False: In Charles's Law calculations (V₁/T₁ = V₂/T₂), plugging in degrees Celsius instead of Kelvin gives wrong answers.",
            questionAr = "صح أم خطأ: استخدام الدرجة المئوية بدلاً من كلفن مباشرة في قانون شارل يعطي نتائج خاطئة.",
            optionsEn = "True|False", optionsAr = "صح|خطأ", correctAnswer = "0",
            explanationEn = "Gas volume is directly proportional to Kelvin absolute temperature, never Celsius (which can be 0 or negative).",
            explanationAr = "صح — التناسب الطردي للحجم يكون مع درجة حرارة كلفن المطلقة فقط."
        ),
        QuizQuestionEntity(
            id = "q_u5_l4_05", unitId = "unit_5", lessonId = "u5_l4",
            questionType = "SHORT_ANSWER", difficultyLevel = "MEDIUM", dokLevel = "DOK2", visualAssetId = "vis_boyle",
            questionEn = "Boyle's Law: A scuba tank holds 12.0 L of air at 200 atm. What volume (L) will it fill at 1.0 atm surface pressure?",
            questionAr = "قانون بويل: أسطوانة غوص سعتها 12.0 لتراً بضغط 200 atm. كم لتراً تشغل عند الضغط السطحي 1.0 atm؟",
            optionsEn = "", optionsAr = "", correctAnswer = "2400|2400 L|2400L|2,400",
            explanationEn = "V₂ = (P₁V₁)/P₂ = (200 × 12.0) / 1.0 = 2,400 L.",
            explanationAr = "V₂ = 200 × 12.0 = 2400 لتر."
        ),
        QuizQuestionEntity(
            id = "q_u5_l4_06", unitId = "unit_5", lessonId = "u5_l4",
            questionType = "MATCHING", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "Match gas laws: [1] Boyle's Law  [2] Charles's Law  [3] Gay-Lussac's Law",
            questionAr = "طابق قوانين الغاز: [1] بويل  [2] شارل  [3] جاي–لوساك",
            optionsEn = "1-(P₁V₁=P₂V₂, const T), 2-(V₁/T₁=V₂/T₂, const P), 3-(P₁/T₁=P₂/T₂, const V)|1-V/T, 2-PV, 3-P/V|1-P/T, 2-PV, 3-V/T|All use Celsius",
            optionsAr = "1-(P₁V₁=P₂V₂ بثبات T)، 2-(V₁/T₁=V₂/T₂ بثبات P)، 3-(P₁/T₁=P₂/T₂ بثبات V)|1-V/T، 2-PV، 3-P/V|1-P/T، 2-PV، 3-V/T|كلها بالمئوية",
            correctAnswer = "0",
            explanationEn = "Boyle links P & V inversely; Charles links V & T directly; Gay-Lussac links P & T directly.",
            explanationAr = "بويل (علاقة عكسية بين P و V)، شارل (طردية بين V و T)، جاي–لوساك (طردية بين P و T)."
        ),
        QuizQuestionEntity(
            id = "q_u5_l4_07", unitId = "unit_5", lessonId = "u5_l4",
            questionType = "MCQ", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "What phase transition occurs when solid dry ice (CO₂) turns directly into CO₂ gas without melting into liquid?",
            questionAr = "ما اسم تحول الجليد الجاف (CO₂ الصلب) مباشرة إلى غاز دون المرور بالحالة السائلة؟",
            optionsEn = "Sublimation|Condensation|Freezing|Deposition",
            optionsAr = "التسامي (Sublimation)|التكثف|التجمد|الترسيب",
            correctAnswer = "0",
            explanationEn = "Solid → Gas directly is sublimation (e.g., dry ice and iodine crystals).",
            explanationAr = "التحول المباشر من صلب إلى غاز يسمى التسامي."
        ),
        QuizQuestionEntity(
            id = "q_u5_l4_08", unitId = "unit_5", lessonId = "u5_l4",
            questionType = "MCQ", difficultyLevel = "HARD", dokLevel = "DOK3", visualAssetId = "vis_heating",
            questionEn = "On the SLOPED segments of a heating curve (e.g., warming liquid water 10 °C → 90 °C), what form of particle energy increases?",
            questionAr = "على الأجزاء المائلة الصاعدة من منحنى التسخين (مثلاً تسخين الماء من 10°م إلى 90°م)، أي طاقة للجسيمات تزداد؟",
            optionsEn = "Average Kinetic Energy (molecules speed up)|Only nuclear mass|Only color wavelength|Potential energy stays dropping",
            optionsAr = "متوسط الطاقة الحركية (تزداد سرعة حركة الجزيئات)|الكتلة النووية فقط|الطول الموجي للون|تنخفض الطاقة",
            correctAnswer = "0",
            explanationEn = "Sloped lines raise temperature (kinetic energy), while flat plateaus change phase (potential energy).",
            explanationAr = "المنحدرات ترفع درجة الحرارة أي الطاقة الحركية، أما الخطوط الأفقية فتغير الطاقة الكامنة لتفكيك الروابط."
        ),
        QuizQuestionEntity(
            id = "q_u5_l4_09", unitId = "unit_5", lessonId = "u5_l4",
            questionType = "STOICHIOMETRY", difficultyLevel = "HARD", dokLevel = "DOK3",
            questionEn = "Combined Gas Law: A weather balloon holds 10.0 L at 1.0 atm and 300 K. At high altitude, P = 0.25 atm and T = 225 K. Find V₂:",
            questionAr = "القانون العام للغازات: منطاد حجمه 10.0 لتر عند 1.0 atm و 300 K. ارتفع إلى ضغط 0.25 atm وحرارة 225 K. احسب الحجم الجديد:",
            optionsEn = "30.0 L|10.0 L|40.0 L|3.3 L",
            optionsAr = "30.0 L|10.0 L|40.0 L|3.3 L",
            correctAnswer = "0",
            explanationEn = "V₂ = (P₁V₁T₂)/(P₂T₁) = (1.0 × 10.0 × 225) / (0.25 × 300) = 2250 / 75 = 30.0 L.",
            explanationAr = "V₂ = (1.0 × 10.0 × 225) / (0.25 × 300) = 30.0 لتر."
        ),

        // --- u5_l5: Reversible Reactions & Le Chatelier's Principle (10 new) ---
        QuizQuestionEntity(
            id = "q_u5_l5_01", unitId = "unit_5", lessonId = "u5_l5",
            questionType = "MCQ", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "At Dynamic Chemical Equilibrium, which two quantities are ALWAYS equal?",
            questionAr = "عند الاتزان الكيميائي الديناميكي، ما القيمتان المتساويتان دائماً؟",
            optionsEn = "Rate of forward reaction and rate of reverse reaction|Mass of beaker and mass of water|Activation energy and 0 kJ|Number of protons and neutrons",
            optionsAr = "سرعة التفاعل الأمامي وسرعة التفاعل العكسي|كتلة الكأس والماء|طاقة التنشيط وصفر|البروتونات والنيوترونات",
            correctAnswer = "0",
            explanationEn = "Forward and reverse reactions keep running at identical speeds, keeping macroscopic concentrations constant.",
            explanationAr = "تتساوى سرعتا التفاعل الأمامي والعكسي فتثبت تراكيز المتفاعلات والنواتج."
        ),
        QuizQuestionEntity(
            id = "q_u5_l5_02", unitId = "unit_5", lessonId = "u5_l5",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2", visualAssetId = "vis_equilibrium",
            questionEn = "Diagram [Equilibrium]: For N₂O₄(colorless) + Heat ⇌ 2NO₂(brown), plunging the sealed tube into an ICE BATH makes it:",
            questionAr = "المخطط [الاتزان]: للتفاعل الماص N₂O₄(عديم اللون) + حرارة ⇌ 2NO₂(بني)، وضع الأنبوب في حمام ثلجي يجعله:",
            optionsEn = "Turn pale/nearly colorless by shifting LEFT|Turn dark black|Explode immediately|Freeze into copper metal",
            optionsAr = "يبهت ويصبح فاتحاً جداً لانزياحه نحو اليسار|يسود تماماً|ينفجر|يتحول لنحاس",
            correctAnswer = "0",
            explanationEn = "Cooling removes heat, shifting equilibrium LEFT to replace heat and convert brown NO₂ back to colorless N₂O₄.",
            explanationAr = "سحب الحرارة بالتبريد يزيح الاتزان يساراً لتعويضها فيزداد N₂O₄ عديم اللون."
        ),
        QuizQuestionEntity(
            id = "q_u5_l5_03", unitId = "unit_5", lessonId = "u5_l5",
            questionType = "TRUE_FALSE", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "True or False: Adding a catalyst shifts a chemical equilibrium toward the right-hand products.",
            questionAr = "صح أم خطأ: إضافة العامل الحفاز تزيح موضع الاتزان الكيميائي نحو تكوين مزيد من النواتج.",
            optionsEn = "True|False", optionsAr = "صح|خطأ", correctAnswer = "1",
            explanationEn = "False — a catalyst speeds up forward AND reverse rates equally, reaching equilibrium faster without shifting its position.",
            explanationAr = "خطأ — الحفاز يسرع التفاعلين الأمامي والعكسي بالقدر نفسه فيصل للاتزان أسرع دون إزاحته."
        ),
        QuizQuestionEntity(
            id = "q_u5_l5_04", unitId = "unit_5", lessonId = "u5_l5",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2", visualAssetId = "vis_equilibrium",
            questionEn = "In N₂(g) + 3H₂(g) ⇌ 2NH₃(g) (4 gas moles → 2 gas moles), increasing total pressure by compressing the reactor shifts equilibrium:",
            questionAr = "في N₂ + 3H₂ ⇌ 2NH₃ (4 مول غاز مقابل 2 مول غاز)، زيادة الضغط بتقليص الحجم تزيح الاتزان نحو:",
            optionsEn = "Right (fewer gas moles = more NH₃)|Left (more gas moles)|No shift at all|Destroys N₂ atoms",
            optionsAr = "اليمين (جانب المولات الغازية الأقل = زيادة NH₃)|اليسار|لا يتغير|يفني النيتروجين",
            correctAnswer = "0",
            explanationEn = "Le Chatelier relieves high pressure by favoring the side occupying fewer gas moles (4 mol → 2 mol).",
            explanationAr = "لتخفيف الضغط المرتفع ينزاح الاتزان نحو الجانب ذي العدد الأقل من مولات الغاز (اليمين)."
        ),
        QuizQuestionEntity(
            id = "q_u5_l5_05", unitId = "unit_5", lessonId = "u5_l5",
            questionType = "FILL_BLANK", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "Fill the blank: The double-arrow symbol ______ indicates a reversible chemical reaction.",
            questionAr = "أكمل الفراغ: يشير رمز السهمين المتعاكسين ______ إلى أن التفاعل الكيميائي عكوسي (انعكاسي).",
            optionsEn = "", optionsAr = "", correctAnswer = "⇌|<=>|↔|reversible arrow|سهمين متعاكسين",
            explanationEn = "⇌ denotes simultaneous forward and reverse reaction directions.",
            explanationAr = "الرمز ⇌ يدل على سير التفاعل في الاتجاهين الأمامي والعكسي."
        ),
        QuizQuestionEntity(
            id = "q_u5_l5_06", unitId = "unit_5", lessonId = "u5_l5",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "In the Haber process N₂ + 3H₂ ⇌ 2NH₃ + 92 kJ, continuously liquefying and REMOVING NH₃ shifts equilibrium:",
            questionAr = "في صناعة الأمونيا N₂ + 3H₂ ⇌ 2NH₃ + حرارة، سحب غاز NH₃ أولاً بأول يزيح الاتزان نحو:",
            optionsEn = "Right, generating even more ammonia continuously|Left, converting ammonia back|Stops the reaction completely|Turns H₂ liquid at 500 °C",
            optionsAr = "اليمين لإنتاج كميات إضافية من الأمونيا باستمرار|اليسار|يتوقف التفاعل|يتحول الهيدروجين لسائل",
            correctAnswer = "0",
            explanationEn = "Removing product pulls equilibrium right to replace lost NH₃.",
            explanationAr = "سحب أحد النواتج يدفع النظام باستمرار لتعويضه بالانزياح يميناً."
        ),
        QuizQuestionEntity(
            id = "q_u5_l5_07", unitId = "unit_5", lessonId = "u5_l5",
            questionType = "MCQ", difficultyLevel = "HARD", dokLevel = "DOK3",
            questionEn = "For H₂(g) + I₂(g) ⇌ 2HI(g) (2 gas moles on left = 2 gas moles on right), how does squeezing volume affect equilibrium position?",
            questionAr = "للتفاعل H₂(g) + I₂(g) ⇌ 2HI(g) (مولان غاز يساراً = مولان يميناً)، كيف يؤثر زيادة الضغط على موضع الاتزان؟",
            optionsEn = "No shift in equilibrium composition because both sides hold equal gas moles (2 vs 2)|Shifts strongly right|Shifts strongly left|All HI precipitates solid",
            optionsAr = "لا ينزاح الاتزان لتساوي عدد مولات الغاز في الطرفين (2 مقابل 2)|ينزاح يميناً|ينزاح يساراً|يترسب HI",
            correctAnswer = "0",
            explanationEn = "Pressure changes only shift gas equilibria when Δn_gas ≠ 0.",
            explanationAr = "تغير الضغط لا يزيح الاتزان الغازي إذا تساوت أعداد مولات الغازات في المتفاعلات والنواتج."
        ),
        QuizQuestionEntity(
            id = "q_u5_l5_08", unitId = "unit_5", lessonId = "u5_l5",
            questionType = "SHORT_ANSWER", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "Name the French chemist who formulated the equilibrium shift principle when stress is applied to a system.",
            questionAr = "ما اسم العالم الفرنسي الذي صاغ مبدأ إزاحة الاتزان الكيميائي عند تعرضه لمؤثر خارجي؟",
            optionsEn = "", optionsAr = "", correctAnswer = "Le Chatelier|le chatelier|Chatelier|لوشاتيليه|لو شاتيليه",
            explanationEn = "Henri Louis Le Chatelier (1884).",
            explanationAr = "العالم هنري لوشاتيليه."
        ),
        QuizQuestionEntity(
            id = "q_u5_l5_09", unitId = "unit_5", lessonId = "u5_l5",
            questionType = "MATCHING", difficultyLevel = "HARD", dokLevel = "DOK3",
            questionEn = "Match stresses on A(g) + B(g) ⇌ C(g) + Heat: [1] Add A  [2] Heat flask  [3] Increase Pressure  [4] Add Catalyst",
            questionAr = "طابق أثر المؤثر على A(g)+B(g) ⇌ C(g)+حرارة: [1] إضافة A  [2] تسخين  [3] زيادة الضغط  [4] إضافة حفاز",
            optionsEn = "1-Right, 2-Left, 3-Right, 4-No Shift|1-Left, 2-Right, 3-Left, 4-Right|1-Right, 2-Right, 3-Left, 4-No Shift|All shift Left",
            optionsAr = "1-يمين، 2-يسار، 3-يمين، 4-لا إزاحة|1-يسار، 2-يمين، 3-يسار، 4-يمين|1-يمين، 2-يمين، 3-يسار، 4-لا إزاحة|كلها يسار",
            correctAnswer = "0",
            explanationEn = "Adding reactant→Right; Heating exothermic→Left; Higher P (2→1 mol)→Right; Catalyst→No shift.",
            explanationAr = "إضافة متفاعل (يمين)، تسخين طارد (يسار)، زيادة ضغط نحو مول أقل (يمين)، الحفاز لا يزيح."
        ),
        QuizQuestionEntity(
            id = "q_u5_l5_10", unitId = "unit_5", lessonId = "u5_l5",
            questionType = "MCQ", difficultyLevel = "HARD", dokLevel = "DOK3",
            questionEn = "Why does opening a warm soda bottle cause rapid CO₂ fizzing in terms of Le Chatelier's Principle: CO₂(g) ⇌ CO₂(aq) + Heat?",
            questionAr = "كيف يفسر مبدأ لوشاتيليه فوران مشروب غازي دافئ عند فتحه: CO₂(g) ⇌ CO₂(aq) + حرارة؟",
            optionsEn = "Releasing cap drops CO₂ pressure AND warmth shifts left, driving dissolved CO₂(aq) back into gas bubbles|CO₂ freezes inside water|Sugar turns into nitrogen|Acid turns into sodium",
            optionsAr = "فتح الغطاء يخفض الضغط والحرارة العالية تزيح الاتزان يساراً فينطلق CO₂ الذائب كفقاعات غازية|يتجمد CO₂|يتحول السكر لنيتروجين|يتحول لصوديوم",
            correctAnswer = "0",
            explanationEn = "Both low CO₂ pressure above liquid and higher temperature drive dissolved gas out of solution.",
            explanationAr = "انخفاض الضغط وارتفاع الحرارة يدفعان الغاز الذائب للانفلات نحو الطور الغازي."
        )
    )
}
