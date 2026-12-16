package com.example.domain.model

import com.example.data.local.LessonEntity
import com.example.data.local.QuizQuestionEntity

data class WorkedExampleItem(
    val lessonId: String,
    val problemEn: String,
    val problemAr: String,
    val solutionEn: String,
    val solutionAr: String
)

data class LessonMiniQuizItem(
    val questionEn: String,
    val questionAr: String,
    val optionsEn: List<String>,
    val optionsAr: List<String>,
    val correctIndex: Int,
    val explanationEn: String,
    val explanationAr: String
)

object ChemSeedExtendedLessons {
    val extraLessons: List<LessonEntity> = listOf(
        // Unit 1 additions (l4, l5)
        LessonEntity(
            id = "u1_l4", unitId = "unit_1", unitOrder = 1, lessonOrder = 4,
            titleEn = "Atomic Emission Spectra & Quantum Jumps",
            titleAr = "أطياف الانبعاث الذرية والقفزات الكمومية",
            objectivesEn = "• Explain line spectra via electrons jumping between quantized energy shells.\n• Identify metal cations by characteristic flame-test colors.",
            objectivesAr = "• تفسير أطياف الانبعاث الخطية بانتقال الإلكترونات بين مستويات الطاقة.\n• تمييز أيونات الفلزات من ألوان اختبار اللهب.",
            vocabularyEn = "Photon • Quantum • Ground State • Excited State • Emission Spectrum",
            vocabularyAr = "فوتون • كمّ • الحالة المستقرة • الحالة المثارة • طيف الانبعاث",
            summaryEn = "Heating atoms excites electrons to higher shells; falling back emits photons with exact wavelengths and signature flame colors.",
            summaryAr = "يرفع التسخين الإلكترونات إلى مدارات أعلى، وعند عودتها تطلق فوتونات بألوان مميزة لكل عنصر.",
            contentEn = "Bohr discovered electrons occupy fixed quantized energy levels (n = 1, 2, 3...). Absorbing thermal or electrical energy promotes an electron to an excited state.\n\nWhen the electron drops back to a lower level, it releases a photon equal to ΔE = h·f. Sodium glows golden yellow (589 nm), Copper glows emerald green, and Lithium glows crimson red.",
            contentAr = "أثبت نموذج بور أن الإلكترونات تشغل مستويات طاقة محددة الكمية. عند امتصاص الطاقة تقفز لمستوى أعلى (حالة مثارة)، وحين تعود تطلق فوتوناً طاقته ΔE = h·f. لذلك يلون الصوديوم اللهب بالأصفر الذهبي والنحاس بالأخضر الزمردي.",
            keyEquation = "ΔE = E_high − E_low = h · c / λ",
            reviewEn = "Quick Review: Continuous rainbows show all colors; atomic spectra show sharp bright lines unique like fingerprints.",
            reviewAr = "مراجعة سريعة: طيف الانبعاث الذري خطوط ملونة محددة تشبه البصمة الفريدة لكل عنصر.",
            activityPromptEn = "Flame Test Photon Match",
            activityPromptAr = "مطابقة لون اختبار اللهب",
            activityQuestionEn = "When a Copper(II) salt crystal is heated in a Bunsen flame, what color identifies Cu²⁺?",
            activityQuestionAr = "عند تسخين ملح النحاس الثنائي Cu²⁺ في لهب بنزن، ما اللون المميز الناتج؟",
            activityOptionsEn = "Crimson Red|Golden Yellow|Emerald Green|Dark Violet",
            activityOptionsAr = "أحمر قرمزي|أصفر ذهبي|أخضر زمردي|بنفسجي داكن",
            activityCorrectIndex = 2
        ),
        LessonEntity(
            id = "u1_l5", unitId = "unit_1", unitOrder = 1, lessonOrder = 5,
            titleEn = "Periodic Families, Ions & Octet Reactivity",
            titleAr = "عائلات الجدول الدوري وتكون الأيونات",
            objectivesEn = "• Compare Alkali Metals, Halogens, and Noble Gases by valence shell.\n• Predict stable ion charges (e.g., Na⁺, Mg²⁺, O²⁻, Cl⁻).",
            objectivesAr = "• مقارنة الفلزات القلوية والهالوجينات والغازات النبيلة حسب التكافؤ.\n• توقع شحنات الأيونات المستقرة للعناصر الشائعة.",
            vocabularyEn = "Alkali Metals • Halogens • Noble Gases • Cation • Anion",
            vocabularyAr = "الفلزات القلوية • الهالوجينات • الغازات النبيلة • كاتيون • أنيون",
            summaryEn = "Elements in the same column share valence electrons and reactivity: Group 1 metals form +1 cations while Group 17 nonmetals form -1 anions.",
            summaryAr = "تتشابه عناصر المجموعة الواحدة في إلكترونات التكافؤ؛ تفقد فلزات المجموعة 1 إلكتروناً (+1) وتكتسب الهالوجينات إلكتروناً (-1).",
            contentEn = "Group 1 Alkali Metals (Li, Na, K) have 1 outer electron that they lose readily to reach a noble-gas core, reacting vigorously with water. Group 17 Halogens (F, Cl, Br) have 7 valence electrons and gain 1 electron to form -1 halides.\n\nGroup 18 Noble Gases possess filled outer shells and remain unreactive.",
            contentAr = "تمتلك الفلزات القلوية إلكترون تكافؤ واحداً فتتفاعل بقوة وتكون كاتيونات (+1)، بينما تمتلك الهالوجينات 7 إلكترونات تكافؤ فتكتسب إلكتروناً لتصبح أنيونات (-1). أما الغازات النبيلة فغلافها مكتمل ومستقر.",
            keyEquation = "Group 1 → M⁺ | Group 2 → M²⁺ | Group 16 → X²⁻ | Group 17 → X⁻",
            reviewEn = "Quick Review: Metals lose electrons to form positive cations; nonmetals gain electrons to form negative anions.",
            reviewAr = "مراجعة سريعة: الفلزات تميل لفقد الإلكترونات (أيون موجب) واللافلزات لاكتسابها (أيون سالب).",
            activityPromptEn = "Ion Charge Predictor",
            activityPromptAr = "توقع شحنة الأيون",
            activityQuestionEn = "Aluminum sits in Group 13 (3 valence electrons). What stable ion does Aluminum form?",
            activityQuestionAr = "يقع الألومنيوم في المجموعة 13 (3 إلكترونات تكافؤ)، ما شحنة أيونه المستقر؟",
            activityOptionsEn = "Al⁻|Al³⁻|Al²⁺|Al³⁺",
            activityOptionsAr = "Al⁻|Al³⁻|Al²⁺|Al³⁺",
            activityCorrectIndex = 3
        ),

        // Unit 2 additions (l4, l5)
        LessonEntity(
            id = "u2_l4", unitId = "unit_2", unitOrder = 2, lessonOrder = 4,
            titleEn = "Bond Polarity, Electronegativity & Electrolytes",
            titleAr = "قطبية الروابط والإلكتروليتات والتوصيل",
            objectivesEn = "• Calculate ΔEN to classify nonpolar covalent, polar covalent, and ionic bonds.\n• Explain why dissolved salts conduct electricity while sugar solutions do not.",
            objectivesAr = "• استخدام فرق السالبية الكهربائية ΔEN لتصنيف الروابط.\n• تفسير توصيل المحاليل الأيونية للكهرباء مقارنة بالسكروز.",
            vocabularyEn = "Electronegativity Difference (ΔEN) • Polar Bond • Dipole • Electrolyte",
            vocabularyAr = "فرق السالبية الكهربائية • رابطة قطبية • ثنائي القطب • إلكتروليت",
            summaryEn = "Unequal electron sharing (0.4 < ΔEN < 1.8) creates polar bonds; dissolved mobile ions make electrolytes conduct electrical current.",
            summaryAr = "المشاركة غير المتكافئة للإلكترونات تنتج روابط قطبية، وحرية الأيونات المذابة تجعل المحلول موصلاً للكهرباء.",
            contentEn = "When two identical atoms share electrons (Cl–Cl, ΔEN = 0), sharing is symmetrical (nonpolar). Between H (2.2) and Cl (3.2), ΔEN = 1.0 pulls electron density toward Cl, forming δ⁺H–Clδ⁻.\n\nIn water, ionic NaCl separates into hydrated Na⁺ and Cl⁻ ions (strong electrolyte), whereas molecular sugar stays uncharged.",
            contentAr = "عند تساوي السالبية تكون الرابطة تساهمية غير قطبية، وعند تفاوتها بين 0.4 و1.8 تنجذب الإلكترونات نحو الذرة الأعلى سالبية مكونة أقطاباً جزئية δ⁺ وδ⁻. وعند إذابة الملح في الماء تتحرر الأيونات الموصلة للكهرباء.",
            keyEquation = "ΔEN ≤ 0.4 Nonpolar | 0.4–1.8 Polar Covalent | ≥ 1.8 Ionic",
            reviewEn = "Quick Review: Symmetric 3D shapes like CO₂ and CH₄ can remain nonpolar overall even with polar bonds!",
            reviewAr = "مراجعة سريعة: الجزيئات المتماثلة مثل CO₂ وCH₄ غير قطبية إجمالاً رغم قطبية روابطها.",
            activityPromptEn = "Electrolyte Brightness Test",
            activityPromptAr = "اختبار التوصيل الكهربائي",
            activityQuestionEn = "Which beaker lights a conductivity tester lamp brightly without adding heat?",
            activityQuestionAr = "أي محلول يضيء مصباح التوصيل الكهربائي بوضوح في درجة حرارة الغرفة؟",
            activityOptionsEn = "Pure distilled water|Sugar dissolved in water|NaCl dissolved in water|Hexane C₆H₁₄",
            activityOptionsAr = "ماء مقطر نقي|ماء وسكر (سكروز)|محلول كلوريد الصوديوم NaCl|هكسان نقي",
            activityCorrectIndex = 2
        ),
        LessonEntity(
            id = "u2_l5", unitId = "unit_2", unitOrder = 2, lessonOrder = 5,
            titleEn = "Crystal Lattices, Density & Properties of Matter",
            titleAr = "الشبكات البلورية والكثافة وخصائص المركبات",
            objectivesEn = "• Relate ionic crystal lattice energy to high melting points and brittleness.\n• Compare melting point, solubility, and density across bonding types.",
            objectivesAr = "• ربط قوة الشبكة البلورية بارتفاع درجة الانصهار وهشاشة البلورات.\n• مقارنة الذوبانية والكثافة بين المركبات الأيونية والتساهمية.",
            vocabularyEn = "Crystal Lattice • Lattice Energy • Brittleness • Immiscible • Density (d = m/V)",
            vocabularyAr = "الشبكة البلورية • طاقة الشبكة • الهشاشة • غير ممتزج • الكثافة",
            summaryEn = "3D ionic lattices require high thermal energy to melt and shatter when shifted; like dissolves like governs polarity mixing.",
            summaryAr = "تتطلب البلورات الأيونية حرارة عالية لانصهارها وتنكسر عند الطرق؛ وتتحكم القطبية في امتزاج السوائل وكثافتها.",
            contentEn = "Alternating + and - ions pack tightly in a crystal lattice. A hammer shifts one layer so like charges repel (+ beside +), cracking the crystal cleanly.\n\nBy contrast, nonpolar candle wax melts easily below 65 °C because only weak dispersion forces separate molecules. Polar water (d = 1.00 g/mL) separates cleanly below nonpolar oil (d = 0.85 g/mL).",
            contentAr = "تترتب الأيونات الموجبة والسالبة في شبكة بلورية متماسكة تمنح الملح درجة انصهار مرتفعة، لكن انزلاق طبقة واحدة يجعل الشحنات المتشابهة تتنافر فتنكسر البلورة. بينما تنصهر المواد التساهمية كالشمع بسهولة لضعف القوى البينية.",
            keyEquation = "d = m / V  |  Like Dissolves Like (Polar ↔ Polar)",
            reviewEn = "Quick Review: Compare melting NaCl (801 °C) vs Sugar (186 °C) vs Candle Wax (60 °C) in Virtual Lab #11.",
            reviewAr = "مراجعة سريعة: قارن انصهار الملح والسكر والشمع في المختبر الافتراضي رقم 11.",
            activityPromptEn = "Lattice & Melting Comparison",
            activityPromptAr = "تحليل درجات الانصهار",
            activityQuestionEn = "Why does Sodium Chloride (801 °C) melt at a much higher temperature than Paraffin Wax (~60 °C)?",
            activityQuestionAr = "لماذا تبلغ درجة انصهار ملح الطعام 801°م بينما ينصهر شمع البارافين عند ~60°م؟",
            activityOptionsEn = "NaCl has a light molar mass|NaCl ions attract strongly throughout a 3D crystal lattice|Wax contains metallic sea electrons|Wax is a strong ionic salt",
            activityOptionsAr = "الملح كتلته المولية صغيرة|أيونات NaCl ترتبط بقوى جذب كهربائية في شبكة بلورية ثلاثية الأبعاد|الشمع يمتلك بحر إلكترونات|الشمع ملح أيوني قوي",
            activityCorrectIndex = 1
        ),

        // Unit 3 additions (l4, l5)
        LessonEntity(
            id = "u3_l4", unitId = "unit_3", unitOrder = 3, lessonOrder = 4,
            titleEn = "Physical vs. Chemical Changes & Precipitation",
            titleAr = "التغيرات الفيزيائية والكيميائية وتكوين الرواسب",
            objectivesEn = "• Distinguish physical phase/dissolving changes from true chemical reactions.\n• Write net ionic equations showing spectator ions and solid precipitates.",
            objectivesAr = "• التمييز بين التغير الفيزيائي والتفاعل الكيميائي بأدلة مخبرية.\n• كتابة المعادلة الأيونية الصافية لتفاعلات الترسيب.",
            vocabularyEn = "Physical Change • Chemical Change • Precipitate • Net Ionic Equation • Spectator Ion",
            vocabularyAr = "تغير فيزيائي • تفاعل كيميائي • راسب • معادلة أيونية صافية • أيون متفرج",
            summaryEn = "Physical changes alter state or appearance without breaking chemical bonds; chemical reactions rearrange atoms to yield precipitates, gases, or new substances.",
            summaryAr = "التغير الفيزيائي يبدّل الشكل أو الحالة فقط، أما التفاعل الكيميائي فيعيد ترتيب الذرات منتجاً مواد جديدة أو رواسب أو غازات.",
            contentEn = "Melting ice or dissolving salt in water leaves H₂O and Na⁺/Cl⁻ intact—reversing by freezing or evaporation. Mixing clear Pb(NO₃)₂ and KI instantly forms bright yellow insoluble PbI₂(s) crystals.\n\nEliminating unchanged spectator ions (K⁺, NO₃⁻) leaves the Net Ionic Equation: Pb²⁺(aq) + 2I⁻(aq) → PbI₂(s).",
            contentAr = "انصهار الجليد أو ذوبان الملح تغيرات فيزيائية لا تكوّن مواد جديدة. أما خلط محلولين لنترات الرصاص ويوديد البوتاسيوم فيكوّن فوراً راسباً أصفر صلباً هو يوديد الرصاص (Pb²⁺ + 2I⁻ → PbI₂↓).",
            keyEquation = "Pb²⁺(aq) + 2I⁻(aq) → PbI₂(s)↓  (Spectators: K⁺, NO₃⁻)",
            reviewEn = "Quick Review: Test 3 precipitation reactions inside Virtual Lab #6!",
            reviewAr = "مراجعة سريعة: شاهد تكون الرواسب الذهبية والبيضاء والزرقاء في المختبر رقم 6.",
            activityPromptEn = "Change Evidence Classifier",
            activityPromptAr = "تمييز الأدلة الكيميائية",
            activityQuestionEn = "Which observation is clear evidence of a CHEMICAL change rather than a physical change?",
            activityQuestionAr = "أي مشاهدة تعد دليلاً واضحاً على حدوث تفاعل كيميائي وليس تغيراً فيزيائياً؟",
            activityOptionsEn = "Ice cube melting on a plate|Dissolving table salt in warm water|Yellow solid forming when two clear solutions mix|Crushing chalk into fine powder",
            activityOptionsAr = "ذوبان مكعب ثلج|ذوبان ملح الطعام في ماء دافئ|تكوّن راسب أصفر عند خلط محلولين شفافين|طحن الطباشير إلى مسحوق",
            activityCorrectIndex = 2
        ),
        LessonEntity(
            id = "u3_l5", unitId = "unit_3", unitOrder = 3, lessonOrder = 5,
            titleEn = "Limiting Reactant, Excess & Percent Yield",
            titleAr = "المتفاعل المحدد والمادة الفائضة والمردود المئوي",
            objectivesEn = "• Identify which reactant runs out first (Limiting Reactant) using mole ratios.\n• Calculate theoretical yield, excess remaining, and percentage yield.",
            objectivesAr = "• تحديد المتفاعل المحدد الذي ينفد أولاً باستخدام النسب المولية.\n• حساب المردود النظري والمادة الفائضة والنسبة المئوية للمردود.",
            vocabularyEn = "Limiting Reactant • Excess Reactant • Theoretical Yield • Actual Yield • Percent Yield",
            vocabularyAr = "المتفاعل المحدد • المادة الفائضة • المردود النظري • المردود الفعلي • النسبة المئوية للمردود",
            summaryEn = "Whichever reactant makes fewer moles of product limits total yield; leftover reagent remains as unreacted excess.",
            summaryAr = "المتفاعل الذي ينتج كمية أقل من النواتج هو المتفاعل المحدد للتفاعل، وما يتبقى من الآخر يسمى المادة الفائضة.",
            contentEn = "In Mg(s) + 2HCl(aq) → MgCl₂ + H₂(g), each 1 mole of Mg needs 2 moles of HCl. If you mix 1.0 mol Mg with 1.0 mol HCl, HCl runs out first (making only 0.50 mol H₂) while 0.50 mol Mg remains untouched.\n\nPercent Yield compares actual lab mass collected divided by theoretical math prediction: (Actual / Theoretical) × 100%.",
            contentAr = "في تفاعل Mg + 2HCl يتطلب كل مول مغنيسيوم مولين من الحمض. إذا توفر 1 مول من كل منهما ينفد الحمض أولاً وينتج 0.5 مول هيدروجين ويتبقى فائض من المغنيسيوم.",
            keyEquation = "% Yield = (Actual Yield / Theoretical Yield) × 100%",
            reviewEn = "Quick Review: Practice exact Mg + 2HCl stoichiometry in Virtual Lab #5 & the Limiting Reactant game!",
            reviewAr = "مراجعة سريعة: اختبر المتفاعل المحدد عملياً في المختبر رقم 5 ولعبة المتفاعل المحدد!",
            activityPromptEn = "Limiting Reactant Challenge",
            activityPromptAr = "حساب المتفاعل المحدد",
            activityQuestionEn = "For 2H₂ + O₂ → 2H₂O, if 4 mol H₂ mix with 1 mol O₂, how many moles of H₂O can form?",
            activityQuestionAr = "في التفاعل 2H₂ + O₂ → 2H₂O، عند خلط 4 مول H₂ مع 1 مول O₂، كم مول ماء يتكون؟",
            activityOptionsEn = "1.0 mol H₂O|2.0 mol H₂O|4.0 mol H₂O|5.0 mol H₂O",
            activityOptionsAr = "1.0 مول H₂O|2.0 مول H₂O|4.0 مول H₂O|5.0 مول H₂O",
            activityCorrectIndex = 1
        ),

        // Unit 4 additions (l4, l5)
        LessonEntity(
            id = "u4_l4", unitId = "unit_4", unitOrder = 4, lessonOrder = 4,
            titleEn = "Solution Concentration, Molarity & Dilutions",
            titleAr = "تركيز المحاليل والمولارية ومعادلة التخفيف",
            objectivesEn = "• Compute molar concentration M = n / V(L) from solute mass.\n• Apply dilution conservation M₁V₁ = M₂V₂ safely in solution prep.",
            objectivesAr = "• حساب التركيز المولاري M = n / V(L) بدلالة الكتلة والحجم.\n• تطبيق معادلة التخفيف M₁V₁ = M₂V₂ لتحضير المحاليل.",
            vocabularyEn = "Solute • Solvent • Molarity (M) • Stock Solution • Dilution",
            vocabularyAr = "مذاب • مذيب • المولارية • محلول قياسي • التخفيف",
            summaryEn = "Molarity expresses moles of solute per liter of solution; adding solvent keeps solute moles equal so M₁V₁ = M₂V₂.",
            summaryAr = "تعبر المولارية عن عدد مولات المذاب في اللتر؛ وعند إضافة المذيب تبقى المولات ثابتة وتتحقق العلاقة M₁V₁ = M₂V₂.",
            contentEn = "Be careful to convert milliliters to liters (÷ 1000) before dividing n / V. Dissolving 0.50 mol NaCl (29.2 g) into 0.50 L total solution yields 1.0 M.\n\nWhen diluting 25 mL of 1.0 M HCl up to 250 mL with distilled water, volume grows 10× so concentration drops 10× to 0.10 M (raising pH from 0.0 to 1.0).",
            contentAr = "احرص دائماً على تحويل الملليلترات إلى لترات (÷ 1000) عند حساب المولارية M = n / V. وعند تخفيف 25 مل من حمض 1.0 M إلى 250 مل ينخفض التركيز عشرة أضعاف إلى 0.10 M.",
            keyEquation = "M = n / V(L)  |  M₁V₁ = M₂V₂  |  pH = −log₁₀[H⁺]",
            reviewEn = "Quick Review: Always add acid to water slowly — 'Do what you oughta, add acid to water!'",
            reviewAr = "مراجعة سريعة: عند التخفيف أضف الحمض للماء ببطء وحذر دائماً.",
            activityPromptEn = "Dilution Volume Calculator",
            activityPromptAr = "حساب التخفيف",
            activityQuestionEn = "What final volume V₂ is needed to dilute 20 mL of 2.0 M HCl to make 0.50 M HCl?",
            activityQuestionAr = "ما الحجم الكلي V₂ اللازم لتخفيف 20 مل من HCl بتركيز 2.0 M ليصبح 0.50 M؟",
            activityOptionsEn = "40 mL|60 mL|80 mL|100 mL",
            activityOptionsAr = "40 مل|60 مل|80 مل|100 مل",
            activityCorrectIndex = 2
        ),
        LessonEntity(
            id = "u4_l5", unitId = "unit_4", unitOrder = 4, lessonOrder = 5,
            titleEn = "Acid-Base Neutralization, Equivalence & Endpoint",
            titleAr = "معادلات التعادل ونقطة التكافؤ ونقطة النهاية",
            objectivesEn = "• Distinguish Equivalence Point (stoichiometric n_H⁺ = n_OH⁻) from Indicator Endpoint.\n• Select proper indicators (Phenolphthalein, Bromothymol Blue, Methyl Orange) and read titration curves.",
            objectivesAr = "• التفريق الدقيق بين نقطة التكافؤ (التساوي المولي) ونقطة نهاية الكاشف.\n• اختيار الكاشف المناسب وقراءة منحنى المعايرة الحمضية القاعدية.",
            vocabularyEn = "Neutralization • Salt • Equivalence Point • Endpoint • Titration Curve",
            vocabularyAr = "تعادل • ملح • نقطة التكافؤ • نقطة النهاية • منحنى المعايرة",
            summaryEn = "At equivalence point, stoichiometric acid equals base (pH 7 for HCl + NaOH); the indicator changes color visibly at the endpoint.",
            summaryAr = "عند نقطة التكافؤ تتساوى مولات الحمض والقاعدة، بينما تمثل نقطة النهاية لحظة تغير لون الكاشف المرئي.",
            contentEn = "Strong acid + strong base titration (HCl + NaOH → NaCl + H₂O) produces an S-shaped pH curve rising steeply near equivalence (pH 7.00). Adding just 0.1 mL near equivalence jumps pH by several units!\n\nChoose an indicator whose transition range sits on the steep vertical segment: Phenolphthalein shifts colorless → pale pink at pH 8.2–10.0, Bromothymol Blue shifts yellow → blue across pH 6.0–7.6, and Methyl Orange shifts red → yellow across pH 3.1–4.4.",
            contentAr = "في معايرة حمض قوي وقاعدة قوية يرتفع منحنى pH فجأة وبحدة عند نقطة التكافؤ (pH = 7.00). لذا نختار كاشفاً يتغير لونه عند القفزة الحادة مثل الفينولفثالين (8.2–10.0) أو أزرق بروموثيمول (6.0–7.6).",
            keyEquation = "MₐVₐ = M_bV_b  |  H⁺(aq) + OH⁻(aq) → H₂O(l)",
            reviewEn = "Quick Review: Practice micro-dropping 0.1 mL in Virtual Lab #3 to compare Equivalence vs Endpoint!",
            reviewAr = "مراجعة سريعة: تدرب على التقطير الدقيق (0.1 مل) في مختبر السحاحة وقارن نقطة التكافؤ بنقطة النهاية.",
            activityPromptEn = "Equivalence vs Endpoint",
            activityPromptAr = "التمييز بين التكافؤ والنهاية",
            activityQuestionEn = "In an HCl + NaOH titration with Phenolphthalein, what happens scientifically at pH 7.00?",
            activityQuestionAr = "في معايرة HCl + NaOH باستخدام الفينولفثالين، ماذا يحدث علمياً عند pH = 7.00؟",
            activityOptionsEn = "Equivalence point is reached (moles H⁺ = moles OH⁻), right before pink endpoint at pH 8.2|All acid boils away|The solution turns bright red|Molarity becomes zero",
            activityOptionsAr = "تتحقق نقطة التكافؤ (تساوي المولات) قبل تغير اللون الوردي عند pH 8.2|يتبخر الحمض تماماً|يتلون المحلول بالأحمر الداكن|تصبح المولارية صفراً",
            activityCorrectIndex = 0
        ),

        // Unit 5 additions (l4, l5)
        LessonEntity(
            id = "u5_l4", unitId = "unit_5", unitOrder = 5, lessonOrder = 4,
            titleEn = "Gas Laws: Boyle's, Charles's & Heating Curves",
            titleAr = "قوانين الغازات (بويل وشارل) ومنحنيات التسخين",
            objectivesEn = "• Solve quantitative problems with Boyle's (P₁V₁ = P₂V₂) and Charles's (V₁/T₁ = V₂/T₂) laws.\n• Interpret flat plateaus on heating curves where latent heat drives phase changes.",
            objectivesAr = "• حل مسائل قانون بويل وقانون شارل بوحدة كلفن.\n• تفسير المناطق الأفقية في منحنى التسخين أثناء تحول الحالة.",
            vocabularyEn = "Boyle's Law • Charles's Law • Melting Plateau • Vaporization • Latent Heat",
            vocabularyAr = "قانون بويل • قانون شارل • ثبات درجة الانصهار • التبخر • الحرارة الكامنة",
            summaryEn = "Gas pressure varies inversely with volume and volume scales linearly with Kelvin temperature; temperature stays constant during melting and boiling plateaus.",
            summaryAr = "يتناسب ضغط الغاز عكسياً مع الحجم، ويتناسب الحجم طردياً مع كلفن؛ وتثبت الحرارة مؤقتاً أثناء الانصهار والغليان.",
            contentEn = "Compressing a sealed syringe halves volume and doubles wall collisions (P₁V₁ = P₂V₂). Heating a flexible balloon doubles Kelvin temperature and doubles balloon volume (V₁/T₁ = V₂/T₂).\n\nDuring phase transitions (0 °C ice→water or 100 °C water→steam), added thermal energy breaks intermolecular forces instead of raising kinetic temperature, producing flat plateaus.",
            contentAr = "تقليص حجم المحقن للنصف يضاعف التصادمات فيتضاعف الضغط (بويل). وتسخين البالون من 200 K إلى 400 K يضاعف حجمه (شارل). وأثناء الانصهار والغليان تذهب الطاقة لتفكيك القوى البينية فتثبت القراءة على المقياس.",
            keyEquation = "P₁V₁ = P₂V₂  |  V₁ / T₁ = V₂ / T₂  (T in K)",
            reviewEn = "Quick Review: Test Boyle's piston, Charles's balloon, and KMT chamber in Virtual Labs #17–19!",
            reviewAr = "مراجعة سريعة: جرب مكبس بويل وبالون شارل وغرفة حالات المادة في المختبر الافتراضي.",
            activityPromptEn = "Heating Curve Plateau Check",
            activityPromptAr = "تفسير ثبات الحرارة في منحنى التسخين",
            activityQuestionEn = "Why does thermometer temperature stay flat at 100 °C while water boils steadily on a heater?",
            activityQuestionAr = "لماذا تثبت قراءة الترمومتر عند 100°م أثناء استمرار غليان الماء على السخان؟",
            activityOptionsEn = "Heater stopped producing energy|Heat goes into breaking intermolecular H-bonds to vaporize liquid|Water loses all mass immediately|Atmospheric pressure disappears",
            activityOptionsAr = "توقف السخان عن العمل|تُستهلَك الطاقة في فك الروابط البينية لتحويل السائل لبخار|الماء يختفي فوراً|ينعدم الضغط الجوي",
            activityCorrectIndex = 1
        ),
        LessonEntity(
            id = "u5_l5", unitId = "unit_5", unitOrder = 5, lessonOrder = 5,
            titleEn = "Reversible Reactions & Le Chatelier's Principle",
            titleAr = "التفاعلات العكوسية ومبدأ لوشاتيليه في الاتزان",
            objectivesEn = "• Define dynamic chemical equilibrium where forward and reverse rates match.\n• Predict equilibrium shifts when temperature, pressure, or concentration changes.",
            objectivesAr = "• تعريف الاتزان الكيميائي الديناميكي بتساوي سرعتي التفاعل الأمامي والعكسي.\n• توقع إزاحة الاتزان عند تغير الحرارة أو الضغط أو التركيز.",
            vocabularyEn = "Reversible Reaction • Dynamic Equilibrium • Le Chatelier's Principle • Forward/Reverse Rate",
            vocabularyAr = "تفاعل عكوسي • اتزان ديناميكي • مبدأ لوشاتيليه • التفاعل الأمامي والعكسي",
            summaryEn = "At dynamic equilibrium, forward and reverse speeds are equal and concentrations stay constant; disturbing the system shifts equilibrium to oppose the change.",
            summaryAr = "عند الاتزان الديناميكي تتساوى سرعتا التفاعل الأمامي والعكسي وتثبت التراكيز، وإذا طرأ مؤثر خارجي يُزاح الاتزان لمعاكسته.",
            contentEn = "Reversible systems run in both directions simultaneously (⇌). When you heat endothermic N₂O₄(colorless) + Heat ⇌ 2NO₂(brown), equilibrium shifts right to absorb extra heat—deepening the brown color.\n\nAdding more reactant shifts equilibrium toward products; increasing gas pressure shifts toward the side with fewer gas moles.",
            contentAr = "في التفاعل العكوسي المستمر يسير التفاعل بالاتجاهين. عند تسخين التفاعل الماص N₂O₄(عديم اللون) + حرارة ⇌ 2NO₂(بني) ينزاح الاتزان يميناً لامتصاص الحرارة الإضافية فيزداد اللون البني.",
            keyEquation = "N₂O₄(g) + Heat ⇌ 2NO₂(g)  |  Rate_fwd = Rate_rev",
            reviewEn = "Quick Review: Test hot vs cold water shifts on N₂O₄ ⇌ 2NO₂ in Virtual Lab #20!",
            reviewAr = "مراجعة سريعة: راقب تغير لون أنبوب NO₂ بالحرارة والبرودة في المختبر الافتراضي رقم 20.",
            activityPromptEn = "Le Chatelier Stress Shift",
            activityPromptAr = "تطبيق مبدأ لوشاتيليه",
            activityQuestionEn = "In N₂(g) + 3H₂(g) ⇌ 2NH₃(g) + Heat (exothermic), how does adding extra N₂ affect ammonia NH₃?",
            activityQuestionAr = "في التفاعل N₂ + 3H₂ ⇌ 2NH₃ + حرارة، كيف يؤثر إضافة N₂ على كمية الأمونيا NH₃؟",
            activityOptionsEn = "Shifts right, increasing NH₃ produced|Shifts left, destroying all NH₃|Stops both forward and reverse reactions|Freezes Nitrogen gas",
            activityOptionsAr = "ينزاح نحو اليمين فتزداد كمية الأمونيا NH₃|ينزاح لليسار فتختفي الأمونيا|يتوقف التفاعل تماماً|يتجمد النيتروجين",
            activityCorrectIndex = 0
        )
    )

    val workedExamples: Map<String, WorkedExampleItem> = mapOf(
        "u1_l1" to WorkedExampleItem(
            lessonId = "u1_l1",
            problemEn = "Calculate protons, electrons, and neutrons in Uranium-235 (Z = 92) and Carbon-14 (Z = 6).",
            problemAr = "احسب عدد البروتونات والإلكترونات والنيوترونات في اليورانيوم-235 (Z=92) والكربون-14 (Z=6).",
            solutionEn = "1) U-235: Z = 92 → 92 protons, 92 e⁻. Neutrons N = A - Z = 235 - 92 = 143 neutrons.\n2) C-14: Z = 6 → 6 protons, 6 e⁻. Neutrons N = 14 - 6 = 8 neutrons.",
            solutionAr = "1) اليورانيوم-235: Z=92 إذن 92 بروتوناً و92 إلكتروناً، والنيوترونات = 235 − 92 = 143 نيوتروناً.\n2) الكربون-14: Z=6 إذن 6 بروتونات و6 إلكترونات، والنيوترونات = 14 − 6 = 8 نيوترونات."
        ),
        "u1_l2" to WorkedExampleItem(
            lessonId = "u1_l2",
            problemEn = "Write the electron configuration of Calcium (Z = 20) and state its valence electrons.",
            problemAr = "اكتب التوزيع الإلكتروني لذرة الكالسيوم (Z = 20) وحدد عدد إلكترونات التكافؤ.",
            solutionEn = "Fill 20 e⁻ in order: 1s² 2s² 2p⁶ 3s² 3p⁶ 4s². Highest shell n=4 holds 2 valence electrons (Group 2).",
            solutionAr = "التوزيع: 1s² 2s² 2p⁶ 3s² 3p⁶ 4s². أعلى مستوى رئيسي n=4 يحتوي إلكتروني تكافؤ (المجموعة 2)."
        ),
        "u1_l3" to WorkedExampleItem(
            lessonId = "u1_l3",
            problemEn = "Arrange Na, Al, P, and Cl in increasing order of electronegativity.",
            problemAr = "رتّب العناصر Na و Al و P و Cl تصاعدياً حسب السالبية الكهربائية.",
            solutionEn = "All sit in Period 3. Moving left → right raises effective nuclear charge, so EN increases: Na (0.9) < Al (1.6) < P (2.2) < Cl (3.2).",
            solutionAr = "تقع جميعها في الدورة الثالثة؛ وبزيادة العدد الذري يميناً تزداد السالبية: Na < Al < P < Cl."
        ),
        "u1_l4" to WorkedExampleItem(
            lessonId = "u1_l4",
            problemEn = "An electron drops from n=4 to n=2 emitting a green 486 nm photon. Does energy get absorbed or released?",
            problemAr = "انتقل إلكترون من المستوى n=4 إلى n=2 مطلقاً فوتوناً أخضر بطول 486 nm. هل التغير امتصاص أم انبعاث؟",
            solutionEn = "Dropping from higher to lower shell RELEASES quantized energy ΔE as an emission photon seen as a bright green spectral line.",
            solutionAr = "الهبوط من مستوى طاقة أعلى إلى أدنى يُطلق طاقة كمومية (انبعاث) على شكل خط طيفي أخضر."
        ),
        "u1_l5" to WorkedExampleItem(
            lessonId = "u1_l5",
            problemEn = "Predict the formula of the ionic compound formed between Magnesium (Group 2) and Nitrogen (Group 15).",
            problemAr = "توقع الصيغة الكيميائية للمركب الأيوني الناتج من المغنيسيوم (مجموعة 2) والنيتروجين (مجموعة 15).",
            solutionEn = "Mg forms Mg²⁺ (loses 2 e⁻); N forms N³⁻ (gains 3 e⁻). Cross-balancing charges gives 3 Mg²⁺ (+6) with 2 N³⁻ (-6) → Mg₃N₂.",
            solutionAr = "يكوّن المغنيسيوم Mg²⁺ ويكوّن النيتروجين N³⁻؛ لموازنة الشحنات نحتاج 3 أيونات Mg مع أيوني N فتكون الصيغة Mg₃N₂."
        ),
        "u2_l1" to WorkedExampleItem(
            lessonId = "u2_l1",
            problemEn = "Classify the bonding inside KBr, NH₃, and O₂.",
            problemAr = "صنف نوع الرابطة داخل كل من KBr و NH₃ و O₂.",
            solutionEn = "K (metal) + Br (nonmetal) → Ionic transfer (K⁺Br⁻).\nN + H (nonmetals) → Polar covalent.\nO + O (identical nonmetals) → Nonpolar covalent.",
            solutionAr = "KBr: فلز + لافلز ← رابطة أيونية.\nNH₃: لافلزات مختلفة ← تساهمية قطبية.\nO₂: ذرتان متماثلتان ← تساهمية غير قطبية."
        ),
        "u2_l2" to WorkedExampleItem(
            lessonId = "u2_l2",
            problemEn = "Determine VSEPR shape and angle for BF₃ (3 B–F bonds, 0 lone pairs on Boron).",
            problemAr = "حدد شكل VSEPR ومقدار الزاوية لجزيء BF₃ (3 روابط أحادية، 0 أزواج غير رابطة على البورون).",
            solutionEn = "3 electron regions with 0 lone pairs repel equally in a flat plane → Trigonal Planar, 120° bond angles.",
            solutionAr = "3 أزواج رابطة دون أزواج حرة تتنافر في مستوى واحد لتعطي شكل مثلث مستوٍ بزاوية 120°."
        ),
        "u2_l3" to WorkedExampleItem(
            lessonId = "u2_l3",
            problemEn = "Explain why Ethanol (C₂H₅OH, 78 °C) boils much higher than Dimethyl Ether (CH₃OCH₃, -24 °C) with the same formula.",
            problemAr = "لماذا يغلي الإيثانول C₂H₅OH عند 78°م بينما يغلي الإيثر عند -24°م رغم تطابق الصيغة؟",
            solutionEn = "Ethanol has an O–H group enabling strong intermolecular Hydrogen Bonds, whereas CH₃OCH₃ lacks O–H and has weaker dipole attractions.",
            solutionAr = "يمتلك الإيثانول مجموعة O–H القادرة على تكوين روابط هيدروجينية قوية بين الجزيئات على عكس الإيثر."
        ),
        "u2_l4" to WorkedExampleItem(
            lessonId = "u2_l4",
            problemEn = "Compute ΔEN for H–F (H = 2.2, F = 4.0) and classify polarity.",
            problemAr = "احسب فرق السالبية الكهربائية لرابطة H–F (علماً أن H=2.2 و F=4.0) وصنفها.",
            solutionEn = "ΔEN = |4.0 - 2.2| = 1.8. It is strongly polar covalent (very strong δ⁺H–Fδ⁻ dipole capable of hydrogen bonding).",
            solutionAr = "فرق السالبية = 4.0 − 2.2 = 1.8، وهي رابطة شديدة القطبية تجعل جزيء HF يكوّن روابط هيدروجينية قوية."
        ),
        "u2_l5" to WorkedExampleItem(
            lessonId = "u2_l5",
            problemEn = "A student drops 54 g of solid Aluminum into a graduated cylinder containing 30.0 mL water; level rises to 50.0 mL. Find density.",
            problemAr = "وضع طالب 54 جم من الألومنيوم في مخبار يحوي 30.0 مل ماء فارتفع إلى 50.0 مل. احسب الكثافة.",
            solutionEn = "V = 50.0 - 30.0 = 20.0 mL (cm³). Density d = m / V = 54 g / 20.0 cm³ = 2.70 g/cm³.",
            solutionAr = "الحجم المزاح V = 50.0 − 30.0 = 20.0 cm³. الكثافة d = 54 / 20.0 = 2.70 جم/سم³."
        ),
        "u3_l1" to WorkedExampleItem(
            lessonId = "u3_l1",
            problemEn = "Balance the combustion of Propane: __C₃H₈ + __O₂ → __CO₂ + __H₂O.",
            problemAr = "زن معادلة احتراق البروبان: __C₃H₈ + __O₂ → __CO₂ + __H₂O.",
            solutionEn = "Balance C (3 CO₂), then H (4 H₂O). Oxygen needed = (3×2) + 4 = 10 atoms → 5 O₂.\nBalanced: 1 C₃H₈ + 5 O₂ → 3 CO₂ + 4 H₂O.",
            solutionAr = "نوازن الكربون (3 CO₂) ثم الهيدروجين (4 H₂O)، فيلزم 10 ذرات أكسجين أي 5 O₂: 1 C₃H₈ + 5 O₂ → 3 CO₂ + 4 H₂O."
        ),
        "u3_l2" to WorkedExampleItem(
            lessonId = "u3_l2",
            problemEn = "Identify type & balance: __KClO₃(s) → __KCl(s) + __O₂(g).",
            problemAr = "حدد نوع التفاعل وزن المعادلة: __KClO₃ → __KCl + __O₂.",
            solutionEn = "One reactant splits into two products → Decomposition. Balanced: 2 KClO₃ → 2 KCl + 3 O₂.",
            solutionAr = "تتفكك مادة واحدة إلى مادتين (تفاعل تفكك). المعادلة الموزونة: 2 KClO₃ → 2 KCl + 3 O₂."
        ),
        "u3_l3" to WorkedExampleItem(
            lessonId = "u3_l3",
            problemEn = "Find moles and molecules in 88.0 g of CO₂ (M = 44.0 g/mol).",
            problemAr = "احسب عدد المولات وعدد الجزيئات في 88.0 جم من غاز CO₂ (M = 44.0 جم/مول).",
            solutionEn = "n = 88.0 / 44.0 = 2.00 mol. Particles = 2.00 × 6.022×10²³ = 1.204 × 10²⁴ CO₂ molecules.",
            solutionAr = "عدد المولات n = 88.0 / 44.0 = 2.00 مول. الجزيئات = 2.00 × 6.022×10²³ = 1.204×10²⁴ جزيء."
        ),
        "u3_l4" to WorkedExampleItem(
            lessonId = "u3_l4",
            problemEn = "Write molecular & net ionic equation for AgNO₃(aq) + NaCl(aq).",
            problemAr = "اكتب المعادلة الكيميائية والأيونية الصافية لتفاعل AgNO₃ + NaCl.",
            solutionEn = "Molecular: AgNO₃(aq) + NaCl(aq) → AgCl(s)↓ + NaNO₃(aq).\nNet Ionic: Ag⁺(aq) + Cl⁻(aq) → AgCl(s)↓ (Na⁺ and NO₃⁻ cancel as spectators).",
            solutionAr = "المعادلة: AgNO₃ + NaCl → AgCl↓ + NaNO₃.\nالصافية: Ag⁺(aq) + Cl⁻(aq) → AgCl(s)↓ بعد حذف Na⁺ وNO₃⁻."
        ),
        "u3_l5" to WorkedExampleItem(
            lessonId = "u3_l5",
            problemEn = "24.3 g Mg (1.0 mol) reacts with 54.8 g HCl (1.5 mol) in Mg + 2HCl → MgCl₂ + H₂. Find limiting reactant & theoretical H₂ moles.",
            problemAr = "تفاعل 1.0 مول Mg مع 1.5 مول HCl في Mg + 2HCl → MgCl₂ + H₂. حدد المتفاعل المحدد ومولات H₂.",
            solutionEn = "1.0 mol Mg needs 2.0 mol HCl, but only 1.5 mol HCl is available → HCl is LIMITING! Theoretical H₂ = 1.5 / 2 = 0.75 mol H₂.",
            solutionAr = "يحتاج مول المغنيسيوم إلى 2 مول HCl والمتوفر 1.5 فقط، إذن HCl هو المتفاعل المحدد وينتج 1.5 ÷ 2 = 0.75 مول H₂."
        ),
        "u4_l1" to WorkedExampleItem(
            lessonId = "u4_l1",
            problemEn = "A solution has [H⁺] = 1.0 × 10⁻⁴ M. Find pH and classify Acid vs Base.",
            problemAr = "محلول فيه تركيز [H⁺] = 1.0 × 10⁻⁴ M. احسب pH وصنّفه.",
            solutionEn = "pH = -log₁₀(10⁻⁴) = 4.0. Since pH < 7, the solution is ACIDIC (orange-red in universal indicator).",
            solutionAr = "pH = -log₁₀(10⁻⁴) = 4.0، وبما أن pH < 7 فالمحلول حمضي."
        ),
        "u4_l2" to WorkedExampleItem(
            lessonId = "u4_l2",
            problemEn = "How many moles of CO₂ form when 8.4 g NaHCO₃ (M = 84.0 g/mol) reacts completely with excess vinegar?",
            problemAr = "كم مولاً من CO₂ ينتج عن تفاعل 8.4 جم NaHCO₃ (M = 84.0) مع فائض من الخل؟",
            solutionEn = "n(NaHCO₃) = 8.4 / 84.0 = 0.10 mol. From 1:1 balanced ratio CH₃COOH + NaHCO₃ → CO₂, yield = 0.10 mol CO₂ (~2.4 L at 25°C).",
            solutionAr = "مولات البيكربونات = 8.4 / 84.0 = 0.10 مول، وبنسبة 1:1 ينتج 0.10 مول من غاز CO₂."
        ),
        "u4_l3" to WorkedExampleItem(
            lessonId = "u4_l3",
            problemEn = "Write the balanced neutralization equation between Sulfuric Acid (H₂SO₄) and Potassium Hydroxide (KOH).",
            problemAr = "اكتب معادلة التعادل الموزونة بين حمض الكبريتيك H₂SO₄ وهيدروكسيد البوتاسيوم KOH.",
            solutionEn = "H₂SO₄ supplies 2 H⁺ ions, needing 2 KOH: H₂SO₄(aq) + 2KOH(aq) → K₂SO₄(aq) + 2H₂O(l).",
            solutionAr = "يعطي H₂SO₄ أيوني هيدروجين لذا يتفاعل مع 2 KOH: H₂SO₄ + 2KOH → K₂SO₄ + 2H₂O."
        ),
        "u4_l4" to WorkedExampleItem(
            lessonId = "u4_l4",
            problemEn = "25.0 mL of 1.20 M Na₂CO₃ is diluted to 150.0 mL total. Calculate new molarity M₂.",
            problemAr = "خُفِّف 25.0 مل من Na₂CO₃ بتركيز 1.20 M إلى حجم 150.0 مل. احسب التركيز الجديد.",
            solutionEn = "M₂ = (M₁V₁) / V₂ = (1.20 × 25.0) / 150.0 = 30.0 / 150.0 = 0.20 M.",
            solutionAr = "M₂ = (1.20 × 25.0) / 150.0 = 0.20 M."
        ),
        "u4_l5" to WorkedExampleItem(
            lessonId = "u4_l5",
            problemEn = "In titrating 25.0 mL of unknown HCl, equivalence occurs after adding 30.0 mL of 0.50 M NaOH. Find [HCl].",
            problemAr = "في معايرة 25.0 مل من HCl مجهول التركيز، تم التعادل عند إضافة 30.0 مل من NaOH بتركيز 0.50 M. احسب تركيز الحمض.",
            solutionEn = "MₐVₐ = M_bV_b → Mₐ = (0.50 M × 30.0 mL) / 25.0 mL = 15.0 / 25.0 = 0.60 M HCl.",
            solutionAr = "Mₐ = (0.50 × 30.0) / 25.0 = 0.60 M."
        ),
        "u5_l1" to WorkedExampleItem(
            lessonId = "u5_l1",
            problemEn = "A gas tank holds 6.0 L at 1.5 atm. If expanded to 9.0 L at fixed temperature, find P₂.",
            problemAr = "خزان غاز حجمه 6.0 لتر عند ضغط 1.5 atm تمدد إلى 9.0 لتر بثبات الحرارة. احسب الضغط الجديد.",
            solutionEn = "Boyle's Law: P₂ = (P₁V₁) / V₂ = (1.5 × 6.0) / 9.0 = 9.0 / 9.0 = 1.0 atm.",
            solutionAr = "قانون بويل: P₂ = (1.5 × 6.0) / 9.0 = 1.0 atm."
        ),
        "u5_l2" to WorkedExampleItem(
            lessonId = "u5_l2",
            problemEn = "A 200 g water calorimeter warms from 22.0 °C to 32.0 °C (c = 4.18 J/g·°C). Calculate heat q absorbed by water.",
            problemAr = "ارتفعت حرارة 200 جم ماء في مسعر من 22.0°م إلى 32.0°م (c=4.18). احسب كمية الحرارة q.",
            solutionEn = "q = m·c·ΔT = 200 × 4.18 × (32.0 - 22.0) = 8,360 J = 8.36 kJ released by reaction (exothermic).",
            solutionAr = "q = 200 × 4.18 × 10 = 8,360 جول = 8.36 kJ."
        ),
        "u5_l3" to WorkedExampleItem(
            lessonId = "u5_l3",
            problemEn = "Uncatalyzed reaction has Ea = 95 kJ. Adding MnO₂ drops peak energy by 35 kJ while ΔH stays -45 kJ. Find catalyzed Ea.",
            problemAr = "طاقة التنشيط بدون حفاز 95 kJ. عند إضافة MnO₂ انخفضت القمة 35 kJ مع بقاء ΔH=-45 kJ. احسب Ea الجديدة.",
            solutionEn = "Catalyzed Ea = 95 - 35 = 60 kJ. ΔH remains -45 kJ unchanged because enthalpy depends only on reactants and products.",
            solutionAr = "طاقة التنشيط بالمحفز = 95 − 35 = 60 kJ، بينما تبقى ΔH ثابتة (-45 kJ)."
        ),
        "u5_l4" to WorkedExampleItem(
            lessonId = "u5_l4",
            problemEn = "3.0 L of nitrogen gas at 27 °C is heated at constant pressure to 327 °C. Find final volume V₂.",
            problemAr = "غاز حجمه 3.0 لتر عند 27°م سُخّن بثبات الضغط إلى 327°م. احسب الحجم الجديد.",
            solutionEn = "Convert to Kelvin FIRST! T₁ = 27 + 273 = 300 K; T₂ = 327 + 273 = 600 K. Charles: V₂ = 3.0 × (600 / 300) = 6.0 L.",
            solutionAr = "نحوّل لكلفن أولاً: T₁=300 K و T₂=600 K. حسب شارل: V₂ = 3.0 × (600/300) = 6.0 لتر."
        ),
        "u5_l5" to WorkedExampleItem(
            lessonId = "u5_l5",
            problemEn = "For N₂O₄(g, colorless) + Heat ⇌ 2NO₂(g, brown), predict color after squeezing piston (higher P) and cooling in ice.",
            problemAr = "للاتزان N₂O₄(عديم اللون) + حرارة ⇌ 2NO₂(بني)، توقع اللون عند زيادة الضغط ثم التبريد بالثلج.",
            solutionEn = "1) Higher P favors fewer gas moles (1 mol N₂O₄ vs 2 mol NO₂) → shifts LEFT (paler).\n2) Ice cooling removes heat → shifts LEFT to regenerate heat (even paler colorless).",
            solutionAr = "1) زيادة الضغط تزيح الاتزان لجانب المولات الأقل (يساراً: لون أفتح).\n2) التبريد يسحب الحرارة فيزيح الاتزان يساراً لتعويضها (يبهت اللون أكثر)."
        )
    )

    fun miniQuizForLesson(lessonId: String): List<LessonMiniQuizItem> = miniQuizzes[lessonId] ?: listOf(
        LessonMiniQuizItem(
            questionEn = "Which statement matches conservation of mass in chemistry?",
            questionAr = "أي عبارة تطبق قانون حفظ الكتلة في التفاعلات الكيميائية؟",
            optionsEn = listOf("Atoms are conserved on both sides", "Mass disappears in gases", "Protons become neutrons", "Coefficients are never needed"),
            optionsAr = listOf("تتساوى أعداد الذرات في الطرفين", "تختفي الكتلة عند تصاعد الغاز", "تتحول البروتونات لنيوترونات", "لا حاجة للمعاملات"),
            correctIndex = 0,
            explanationEn = "Every balanced chemical reaction preserves atom counts and total mass.",
            explanationAr = "تحفظ المعادلة الكيميائية الموزونة عدد ذرات كل عنصر ومجموع الكتلة."
        )
    )

    private val miniQuizzes: Map<String, List<LessonMiniQuizItem>> = mapOf(
        "u1_l1" to listOf(
            LessonMiniQuizItem(
                "An isotope of Magnesium has Z = 12 and Mass Number A = 26. How many neutrons?",
                "نظير المغنيسيوم عدده الذري 12 وكتلته 26، كم نيوتروناً في نواته؟",
                listOf("12", "14", "26", "38"), listOf("12", "14", "26", "38"), 1,
                "Neutrons N = A - Z = 26 - 12 = 14.", "N = 26 - 12 = 14 نيوتروناً."
            ),
            LessonMiniQuizItem(
                "Which subatomic particle resides outside the nucleus with charge -1?",
                "أي جسيم يدور خارج النواة بشحنة -1؟",
                listOf("Proton", "Neutron", "Electron", "Alpha particle"), listOf("بروتون", "نيوترون", "إلكترون", "ألفا"), 2,
                "Electrons occupy orbitals around the nucleus.", "الإلكترونات سالبة الشحنة وتدور خارج النواة."
            ),
            LessonMiniQuizItem(
                "Why do ¹²C and ¹⁴C react identically with Oxygen?",
                "لماذا يتفاعل الكربون-12 والكربون-14 بالطريقة نفسها مع الأكسجين؟",
                listOf("Same number of neutrons", "Same number of electrons and protons", "Identical nuclear mass", "Both are gases"),
                listOf("تساوي النيوترونات", "تساوي البروتونات والإلكترونات", "تطابق الكتلة الذرية", "كلاهما غاز"), 1,
                "Chemical bonding depends on valence electrons, which are identical for isotopes.",
                "التفاعل الكيميائي تحدده إلكترونات التكافؤ المتطابقة في النظائر."
            )
        ),
        "u1_l2" to listOf(
            LessonMiniQuizItem(
                "How many valence electrons does Aluminum (1s² 2s² 2p⁶ 3s² 3p¹) possess?",
                "كم إلكترون تكافؤ في الألومنيوم (1s² 2s² 2p⁶ 3s² 3p¹)؟",
                listOf("1", "2", "3", "13"), listOf("1", "2", "3", "13"), 2,
                "Outer shell n=3 contains 3s² + 3p¹ = 3 valence electrons.", "المستوى الثالث يحتوي 2+1 = 3 إلكترونات تكافؤ."
            ),
            LessonMiniQuizItem(
                "Maximum electron capacity of a p sublevel is:",
                "السعة القصوى للمستوى الفرعي p هي:",
                listOf("2", "6", "10", "14"), listOf("2", "6", "10", "14"), 1,
                "Each p sublevel has 3 orbitals holding 2 electrons each = 6.", "يمتلك المستوى الفرعي p ثلاثة أفلاك تتسع لـ 6 إلكترونات."
            ),
            LessonMiniQuizItem(
                "Which orbital fills immediately after 3p according to Aufbau?",
                "أي مستوى فرعي يمتلئ مباشرة بعد 3p حسب مبدأ أوفباو؟",
                listOf("3d", "4s", "4p", "2s"), listOf("3d", "4s", "4p", "2s"), 1,
                "4s sits slightly lower in energy than 3d.", "طاقة 4s أقل قليلاً من 3d فيمتلئ أولاً."
            )
        ),
        "u1_l3" to listOf(
            LessonMiniQuizItem(
                "Moving DOWN Group 1 (Li → Na → K), atomic radius:",
                "بالنزول في المجموعة الأولى (Li → Na → K)، فإن نصف القطر الذري:",
                listOf("Decreases", "Increases", "Stays zero", "Disappears"), listOf("يقل", "يزداد", "يساوي صفراً", "ينعدم"), 1,
                "Each step down adds a whole new electron energy shell.", "كل دورة تضيف مستوى طاقة خارجي جديداً."
            ),
            LessonMiniQuizItem(
                "Which element pulls bonding electrons most strongly?",
                "أي عنصر يمتلك أعلى قدرة على جذب إلكترونات الرابطة؟",
                listOf("Cesium (Cs)", "Carbon (C)", "Nitrogen (N)", "Fluorine (F)"), listOf("السيزيوم", "الكربون", "النيتروجين", "الفلور"), 3,
                "Fluorine has the highest electronegativity (4.0).", "الفلور أعلى العناصر سالبية كهربائية (4.0)."
            ),
            LessonMiniQuizItem(
                "Why do atoms shrink from Na to Cl across Period 3?",
                "لماذا ينكمش حجم الذرة من Na إلى Cl في الدورة الثالثة؟",
                listOf("Fewer protons", "Stronger nuclear charge pulling electrons in the same shell", "Extra shells added", "Electrons evaporate"),
                listOf("قلة البروتونات", "زيادة شحنة النواة وجذبها للغلاف نفسه", "إضافة أغلفة جديدة", "تبخر الإلكترونات"), 1,
                "Added protons pull the n=3 shell tighter toward the nucleus.", "زيادة البروتونات تجذب الغلاف الثالث بقوة أكبر."
            )
        ),
        "u4_l5" to listOf(
            LessonMiniQuizItem(
                "In HCl + NaOH titration, what is the Equivalence Point pH at 25°C?",
                "في معايرة حمض قوي HCl وقاعدة قوية NaOH، كم تساوي pH نقطة التكافؤ؟",
                listOf("2.50", "5.00", "7.00", "11.50"), listOf("2.50", "5.00", "7.00", "11.50"), 2,
                "Neutral NaCl and H₂O remain at exact stoichiometric equivalence, giving pH = 7.00.",
                "يتبقى ملح متعادل NaCl وماء عند التساوي المولي تماماً فتكون pH = 7.00."
            ),
            LessonMiniQuizItem(
                "Phenolphthalein visibly changes from colorless to pale pink across:",
                "يتحول لون الفينولفثالين من عديم اللون إلى الوردي الفاتح عند نطاق pH:",
                listOf("1.0 – 3.0", "3.1 – 4.4", "6.0 – 7.6", "8.2 – 10.0"), listOf("1.0 – 3.0", "3.1 – 4.4", "6.0 – 7.6", "8.2 – 10.0"), 3,
                "Its endpoint transition occurs slightly above 7 (pH 8.2–10.0) on the vertical jump.",
                "يتغير لونه بين 8.2 و10.0 على القفزة العمودية الحادة للمنحنى."
            ),
            LessonMiniQuizItem(
                "25.0 mL of HCl needs 20.0 mL of 0.50 M NaOH to neutralize. Calculate [HCl]:",
                "تعادل 25.0 مل من HCl مع 20.0 مل من 0.50 M NaOH. ما تركيز HCl؟",
                listOf("0.20 M", "0.40 M", "0.625 M", "1.00 M"), listOf("0.20 M", "0.40 M", "0.625 M", "1.00 M"), 1,
                "Mₐ = (0.50 × 20.0) / 25.0 = 0.40 M.", "Mₐ = (0.50 × 20.0) / 25.0 = 0.40 M."
            )
        )
    )

    val extraQuizQuestions: List<QuizQuestionEntity> = listOf(
        // Visual Diagram Analysis Questions (rendered with diagram widget in QuizScreen!)
        QuizQuestionEntity(
            id = "q_vis_vsepr_1", unitId = "unit_2", lessonId = "u2_l2",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2", visualAssetId = "vis_vsepr",
            questionEn = "Visual Analysis [Diagram]: Why does the bent Water molecule shown have a 104.5° angle instead of 180°?",
            questionAr = "تحليل بصري [مخطط]: لماذا يأخذ جزيء الماء زاوية 104.5° بدلاً من 180°؟",
            optionsEn = "Oxygen has 2 lone pairs pushing the O–H bonds down|Hydrogen atoms attract magnetically|Water is ionic|Oxygen has zero electrons",
            optionsAr = "وجود زوجين غير رابطين على الأكسجين يدفعان الروابط|تجاذب مغناطيسي بين الهيدروجين|الماء مركب أيوني|انعدام الإلكترونات",
            correctAnswer = "0",
            explanationEn = "Two lone electron pairs on Oxygen exert stronger repulsion than bonding pairs, compressing H–O–H to 104.5°.",
            explanationAr = "يتنافر الزوجان غير الرابطين بقوة أكبر فتتضيق الزاوية إلى 104.5°."
        ),
        QuizQuestionEntity(
            id = "q_vis_titration_1", unitId = "unit_4", lessonId = "u4_l5",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2", visualAssetId = "vis_titration",
            questionEn = "Titration Curve [Diagram]: Why does pH rise nearly vertically around 25.0 mL added NaOH?",
            questionAr = "منحنى المعايرة [مخطط]: لماذا تقفز قيمة pH عمودياً قرب 25.0 مل من NaOH؟",
            optionsEn = "Near equivalence, almost all H⁺ is neutralized so one extra drop flips excess OH⁻ sharply|The thermometer broke|Water evaporated completely|NaCl became a strong acid",
            optionsAr = "قرب التكافؤ ينفد معظم H⁺ فترفع قطرة واحدة pH بسرعة|تعطل الترمومتر|تبخر الماء تماماً|تحول الملح إلى حمض",
            correctAnswer = "0",
            explanationEn = "Near stoichiometric equivalence, tiny NaOH additions cause logarithmic pH jumps across pH 4 → 10.",
            explanationAr = "قرب نقطة التكافؤ تتسبب قطرة واحدة من القاعدة في قفزة حادة للرقم الهيدروجيني."
        ),
        QuizQuestionEntity(
            id = "q_vis_enthalpy_1", unitId = "unit_5", lessonId = "u5_l2",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2", visualAssetId = "vis_enthalpy",
            questionEn = "Energy Profile [Diagram]: What does the dashed green curve represent compared to the solid curve?",
            questionAr = "مخطط الطاقة [مخطط]: ماذا يمثل المنحنى الأخضر المتقطع مقارنة بالمنحنى الأساسي؟",
            optionsEn = "A catalyzed pathway with lower Activation Energy Ea|An endothermic explosion|Zero molecular collisions|Higher reactant enthalpy",
            optionsAr = "مساراً بوجود عامل حفاز يخفض طاقة التنشيط Ea|انفجاراً ماصاً للحرارة|توقف التصادمات|زيادة طاقة المتفاعلات",
            correctAnswer = "0",
            explanationEn = "Catalysts lower the Activation Energy barrier Ea without shifting reactant or product ΔH.",
            explanationAr = "يخفض العامل الحفاز قمة طاقة التنشيط Ea مع بقاء ΔH ثابتة."
        ),
        QuizQuestionEntity(
            id = "q_vis_heating_1", unitId = "unit_5", lessonId = "u5_l4",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2", visualAssetId = "vis_heating",
            questionEn = "Heating Curve [Diagram]: What occurs along the flat plateau at 100 °C?",
            questionAr = "منحنى التسخين [مخطط]: ماذا يحدث على الجزء الأفقي المستوي عند 100°م؟",
            optionsEn = "Liquid water vaporizes into steam while temperature stays constant|Ice is freezing|Gas pressure becomes zero|Water decomposes into H₂ gas",
            optionsAr = "يتحول الماء السائل إلى بخار بثبات درجة الحرارة|يتجمد الجليد|ينعدم الضغط|يتفكك الماء إلى هيدروجين",
            correctAnswer = "0",
            explanationEn = "Added heat breaks hydrogen bonds during vaporization instead of increasing temperature.",
            explanationAr = "تُستخدم الحرارة في كسر القوى البينية لتحويل السائل لبخار فتثبت الحرارة."
        ),
        QuizQuestionEntity(
            id = "q_vis_bohr_1", unitId = "unit_1", lessonId = "u1_l2",
            questionType = "MCQ", difficultyLevel = "EASY", dokLevel = "DOK1", visualAssetId = "vis_bohr",
            questionEn = "Bohr Diagram [Diagram]: Identify the element with 11 protons and 1 valence electron in shell n=3:",
            questionAr = "مخطط بور [مخطط]: حدد العنصر الذي يمتلك 11 بروتوناً وإلكترون تكافؤ واحداً في n=3:",
            optionsEn = "Lithium (Li)|Sodium (Na)|Magnesium (Mg)|Chlorine (Cl)",
            optionsAr = "الليثيوم (Li)|الصوديوم (Na)|المغنيسيوم (Mg)|الكلور (Cl)",
            correctAnswer = "1",
            explanationEn = "Z = 11 (2, 8, 1) corresponds to Alkali Metal Sodium (Na).",
            explanationAr = "العدد الذري 11 بتوزيع 2، 8، 1 هو عنصر الصوديوم (Na)."
        ),
        QuizQuestionEntity(
            id = "q_ext_u1_9", unitId = "unit_1", lessonId = "u1_l4",
            questionType = "MATCHING", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Match flame colors: [1] Na⁺  [2] Cu²⁺  [3] Li⁺",
            questionAr = "طابق ألوان اللهب: [1] Na⁺  [2] Cu²⁺  [3] Li⁺",
            optionsEn = "1-Golden Yellow, 2-Emerald Green, 3-Crimson Red|1-Green, 2-Red, 3-Blue|1-Violet, 2-White, 3-Orange|1-Red, 2-Yellow, 3-Green",
            optionsAr = "1-أصفر ذهبي، 2-أخضر زمردي، 3-أحمر قرمزي|1-أخضر، 2-أحمر، 3-أزرق|1-بنفسجي، 2-أبيض، 3-برتقالي|1-أحمر، 2-أصفر، 3-أخضر",
            correctAnswer = "0",
            explanationEn = "Sodium emits 589 nm yellow; Copper emits green; Lithium emits deep crimson red.",
            explanationAr = "الصوديوم أصفر ذهبي والنحاس أخضر زمردي والليثيوم أحمر قرمزي."
        ),
        QuizQuestionEntity(
            id = "q_ext_u1_10", unitId = "unit_1", lessonId = "u1_l5",
            questionType = "FILL_BLANK", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "Fill the blank: Elements in Group 18 (He, Ne, Ar) are called ______ gases because their outer shell is full.",
            questionAr = "أكمل الفراغ: تسمى عناصر المجموعة 18 بالغازات ______ لاكتمال غلافها الخارجي.",
            optionsEn = "", optionsAr = "", correctAnswer = "noble|Noble|النبيلة|نبيلة|الخاملة",
            explanationEn = "Group 18 elements are Noble Gases with stable filled valence shells.",
            explanationAr = "عناصر المجموعة 18 هي الغازات النبيلة المستقرة."
        ),
        QuizQuestionEntity(
            id = "q_ext_u2_9", unitId = "unit_2", lessonId = "u2_l4",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Given EN: K = 0.8, Cl = 3.2. Calculate ΔEN for KCl and classify the bond.",
            questionAr = "إذا كانت سالبية K = 0.8 و Cl = 3.2، احسب ΔEN وصنف رابطة KCl.",
            optionsEn = "2.4 → Ionic|2.4 → Nonpolar Covalent|0.4 → Metallic|4.0 → Hydrogen Bond",
            optionsAr = "2.4 ← رابطة أيونية|2.4 ← تساهمية غير قطبية|0.4 ← فلزية|4.0 ← هيدروجينية",
            correctAnswer = "0",
            explanationEn = "ΔEN = |3.2 - 0.8| = 2.4 (> 1.8), so K transfers an electron cleanly to Cl forming ionic K⁺Cl⁻.",
            explanationAr = "فرق السالبية 2.4 أكبر من 1.8 لذا فالرابطة أيونية."
        ),
        QuizQuestionEntity(
            id = "q_ext_u2_10", unitId = "unit_2", lessonId = "u2_l5",
            questionType = "ORDERING", difficultyLevel = "MEDIUM", dokLevel = "DOK2", visualAssetId = "vis_lattice",
            questionEn = "Order melting points from LOWEST to HIGHEST: (1) Paraffin Wax  (2) Sugar  (3) NaCl Crystal",
            questionAr = "رتّب درجات الانصهار من الأقل إلى الأعلى: (1) الشمع  (2) السكر  (3) ملح NaCl",
            optionsEn = "Wax < Sugar < NaCl|NaCl < Sugar < Wax|Sugar < Wax < NaCl|Wax < NaCl < Sugar",
            optionsAr = "الشمع < السكر < NaCl|NaCl < السكر < الشمع|السكر < الشمع < NaCl|الشمع < NaCl < السكر",
            correctAnswer = "0",
            explanationEn = "Nonpolar wax melts around 60 °C, H-bonded molecular sugar at 186 °C, and ionic NaCl at 801 °C.",
            explanationAr = "ينصهر الشمع أولاً (~60°م) ثم السكر (186°م) ثم الملح الأيوني (801°م)."
        ),
        QuizQuestionEntity(
            id = "q_ext_u3_9", unitId = "unit_3", lessonId = "u3_l1",
            questionType = "EQUATION_BALANCE", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Balance combustion: __CH₄ + __O₂ → __CO₂ + __H₂O",
            questionAr = "زن معادلة احتراق الميثان: __CH₄ + __O₂ → __CO₂ + __H₂O",
            optionsEn = "1, 2, 1, 2|1, 1, 1, 2|2, 3, 2, 4|1, 3, 2, 2",
            optionsAr = "1, 2, 1, 2|1, 1, 1, 2|2, 3, 2, 4|1, 3, 2, 2",
            correctAnswer = "0",
            explanationEn = "1 CH₄ + 2 O₂ → 1 CO₂ + 2 H₂O balances 1 C, 4 H, and 4 O atoms.",
            explanationAr = "1 CH₄ + 2 O₂ → 1 CO₂ + 2 H₂O توازن جميع الذرات."
        ),
        QuizQuestionEntity(
            id = "q_ext_u3_10", unitId = "unit_3", lessonId = "u3_l5",
            questionType = "MCQ", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "If theoretical yield is 20.0 g and actual lab yield is 17.0 g, find Percent Yield:",
            questionAr = "إذا كان المردود النظري 20.0 جم والمردود الفعلي 17.0 جم، ما النسبة المئوية للمردود؟",
            optionsEn = "75%|80%|85%|117%",
            optionsAr = "75%|80%|85%|117%",
            correctAnswer = "2",
            explanationEn = "(17.0 / 20.0) × 100% = 85%.",
            explanationAr = "(17.0 / 20.0) × 100% = 85%."
        ),
        QuizQuestionEntity(
            id = "q_ext_u3_11", unitId = "unit_3", lessonId = "u3_l4",
            questionType = "SHORT_ANSWER", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "In the reaction AgNO₃(aq) + NaCl(aq) → AgCl(s)↓ + NaNO₃(aq), write the chemical formula of the solid precipitate:",
            questionAr = "في التفاعل AgNO₃ + NaCl → AgCl↓ + NaNO₃، اكتب الصيغة الكيميائية للراسب الصلب:",
            optionsEn = "", optionsAr = "", correctAnswer = "AgCl|agcl",
            explanationEn = "Silver Chloride (AgCl) is insoluble and precipitates as a white solid.",
            explanationAr = "كلوريد الفضة AgCl راسب أبيض غير ذائب."
        ),
        QuizQuestionEntity(
            id = "q_ext_u4_9", unitId = "unit_4", lessonId = "u4_l5",
            questionType = "TRUE_FALSE", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "True or False: At the equivalence point of HCl + NaOH titration, Phenolphthalein is ALWAYS dark purple.",
            questionAr = "صح أم خطأ: عند نقطة التكافؤ الدقيقة لمعايرة HCl + NaOH يكون الفينولفثالين بنفسجياً داكناً دائماً.",
            optionsEn = "True|False", optionsAr = "صح|خطأ", correctAnswer = "1",
            explanationEn = "False — Equivalence is at pH 7.00 (still colorless), and Phenolphthalein turns pale pink around pH 8.2 (endpoint).",
            explanationAr = "خطأ — نقطة التكافؤ عند pH 7.00، ويظهر اللون الوردي الفاتح عند pH 8.2 ثم يغمق عند زيادة القاعدة."
        ),
        QuizQuestionEntity(
            id = "q_ext_u4_10", unitId = "unit_4", lessonId = "u4_l4",
            questionType = "STOICHIOMETRY", difficultyLevel = "MEDIUM", dokLevel = "DOK2",
            questionEn = "Calculate the Molarity of 0.60 mol Glucose dissolved in 300 mL (0.30 L) of water:",
            questionAr = "احسب المولارية عند إذابة 0.60 مول جلوكوز في 300 مل (0.30 لتر) محلول:",
            optionsEn = "0.18 M|0.50 M|2.0 M|3.0 M",
            optionsAr = "0.18 M|0.50 M|2.0 M|3.0 M",
            correctAnswer = "2",
            explanationEn = "M = n / V(L) = 0.60 / 0.30 = 2.0 M.",
            explanationAr = "M = 0.60 / 0.30 = 2.0 M."
        ),
        QuizQuestionEntity(
            id = "q_ext_u5_9", unitId = "unit_5", lessonId = "u5_l4",
            questionType = "FILL_BLANK", difficultyLevel = "EASY", dokLevel = "DOK1",
            questionEn = "Fill the blank: To convert degrees Celsius to Kelvin in Gas Laws, add ______.",
            questionAr = "أكمل الفراغ: لتحويل الدرجة المئوية إلى كلفن في قوانين الغازات نضيف العدد ______.",
            optionsEn = "", optionsAr = "", correctAnswer = "273|273.15",
            explanationEn = "T(K) = T(°C) + 273.",
            explanationAr = "T(K) = °C + 273."
        ),
        QuizQuestionEntity(
            id = "q_ext_u5_10", unitId = "unit_5", lessonId = "u5_l3",
            questionType = "MCQ", difficultyLevel = "HARD", dokLevel = "DOK3",
            questionEn = "DOK3: A student runs Mg + HCl using powdered Mg instead of a ribbon. How do rate AND total H₂ yield change if Mg mass is identical?",
            questionAr = "DOK3: أجرى طالب تفاعل Mg + HCl بمسحوق Mg بدلاً من شريط بالكتلة نفسها. ماذا يحدث للسرعة وحجم H₂ الكلي؟",
            optionsEn = "Faster rate, same total H₂ gas volume|Faster rate, double H₂ gas|Slower rate, half H₂ gas|No change in rate or volume",
            optionsAr = "تزداد السرعة ويبقى الحجم الكلي لغاز H₂ نفسه|تزداد السرعة ويتضاعف الغاز|تقل السرعة|لا يتغير شيء",
            correctAnswer = "0",
            explanationEn = "Surface area boosts collision rate, but identical limiting moles of Mg yield the exact same total H₂!",
            explanationAr = "مساحة السطح تسرّع التصادمات، بينما تبقى كمية الناتج الكلية ثابتة لتساوي عدد المولات."
        )
    )
}
