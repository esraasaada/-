package com.example.domain.model

import com.example.data.local.VirtualLabProgressEntity

data class LabMaterialOption(
    val id: String,
    val nameEn: String,
    val nameAr: String,
    val isEssential: Boolean
)

data class LabStepOption(
    val id: String,
    val orderPriority: Int,
    val labelEn: String,
    val labelAr: String
)

data class LabInvestigationSpec(
    val labId: String,
    val titleEn: String,
    val titleAr: String,
    val questionEn: String,
    val questionAr: String,
    val materials: List<LabMaterialOption>,
    val stepOptions: List<LabStepOption>,
    val independentOptionsEn: List<String>,
    val independentOptionsAr: List<String>,
    val dependentOptionsEn: List<String>,
    val dependentOptionsAr: List<String>,
    val controlledOptionsEn: List<String>,
    val controlledOptionsAr: List<String>,
    val expectedIndependentIndex: Int,
    val expectedDependentIndex: Int,
    val expectedControlledIndex: Int
)

data class InvestigationFeedback(
    val readinessScore: Int, // 0..100
    val strengths: List<String>,
    val improvements: List<String>
)

object InvestigationCatalog {
    fun specFor(labId: String): LabInvestigationSpec =
        if (labId == "vinegar_baking_soda") vinegarSpec else indicatorsSpec

    private val vinegarSpec = LabInvestigationSpec(
        labId = "vinegar_baking_soda",
        titleEn = "Vinegar & Baking Soda Endothermic Reaction",
        titleAr = "تفاعل الخل وبيكربونات الصوديوم الماص للحرارة",
        questionEn = "How does changing the mass of baking soda (NaHCO₃) added to a fixed volume of vinegar affect CO₂ gas volume, pH, and solution temperature?",
        questionAr = "كيف يؤثر تغيير كتلة بيكربونات الصوديوم (NaHCO₃) المضافة إلى حجم ثابت من الخل على حجم غاز CO₂ والرقم الهيدروجيني pH ودرجة الحرارة؟",
        materials = listOf(
            LabMaterialOption("goggles", "Safety Goggles & Lab Coat", "نظارات السلامة والمعطف المخبري", true),
            LabMaterialOption("flask", "250 mL Erlenmeyer Flask", "دورق مخروطي 250 مل", true),
            LabMaterialOption("balloon", "Gas Collection Balloon", "بالون لجمع الغاز", true),
            LabMaterialOption("balance", "Digital Balance", "ميزان رقمي", true),
            LabMaterialOption("thermometer", "Digital Thermometer", "مقياس حرارة رقمي", true),
            LabMaterialOption("ph_probe", "pH Meter / Probe", "مقياس الرقم الهيدروجيني pH", true),
            LabMaterialOption("vinegar", "White Vinegar (5% CH₃COOH)", "خل أبيض (CH₃COOH 5%)", true),
            LabMaterialOption("soda", "Baking Soda (NaHCO₃)", "بيكربونات الصوديوم (NaHCO₃)", true),
            LabMaterialOption("bunsen", "Bunsen Burner (Not Needed)", "موقد بنسن (غير مطلوب)", false)
        ),
        stepOptions = listOf(
            LabStepOption("safety", 1, "Confirm safety goggles and inspect glassware", "التأكد من نظارات السلامة وفحص الدورق"),
            LabStepOption("measure_reagents", 2, "Measure vinegar volume and weigh baking soda", "قياس حجم الخل ووزن بيكربونات الصوديوم"),
            LabStepOption("baseline_reading", 3, "Record initial temperature and initial pH", "تسجيل درجة الحرارة الابتدائية وقيمة pH الأولية"),
            LabStepOption("mix_attach", 4, "Combine reactants in flask and seal neck with balloon", "إضافة المواد للدورق وتثبيت البالون على الفوهة"),
            LabStepOption("observe_record", 5, "Observe gas bubbles/balloon and record final pH & temp", "مراقبة الفقاعات والبالون وتسجيل الحرارة وpH النهائية")
        ),
        independentOptionsEn = listOf(
            "Mass of baking soda (NaHCO₃) / reagent amount added",
            "Material of the laboratory table",
            "Color of the balloon"
        ),
        independentOptionsAr = listOf(
            "كتلة بيكربونات الصوديوم (NaHCO₃) / كمية المتفاعلات المضافة",
            "نوع مادة طاولة المختبر",
            "لون البالون"
        ),
        dependentOptionsEn = listOf(
            "CO₂ gas produced, final pH, and temperature change",
            "Volume of vinegar originally measured",
            "Initial room air pressure"
        ),
        dependentOptionsAr = listOf(
            "حجم غاز CO₂ الناتج، وقيمة pH النهائية، وتغير درجة الحرارة",
            "حجم الخل المقاس في البداية",
            "الضغط الجوي في الغرفة"
        ),
        controlledOptionsEn = listOf(
            "Vinegar concentration (5%), initial temp (22°C), and flask setup",
            "Mass of baking soda varied between trials",
            "Amount of CO₂ gas collected"
        ),
        controlledOptionsAr = listOf(
            "تركيز الخل (5%) والحرارة الابتدائية (22°م) وحجم الدورق",
            "كتلة بيكربونات الصوديوم المتغيرة بين المحاولات",
            "كمية غاز CO₂ الناتجة"
        ),
        expectedIndependentIndex = 0,
        expectedDependentIndex = 0,
        expectedControlledIndex = 0
    )

    private val indicatorsSpec = LabInvestigationSpec(
        labId = "indicators_dissolving",
        titleEn = "Acid–Base Indicators & Ionic Salt Dissolving",
        titleAr = "كواشف الأحماض والقواعد وذوبان الملح الأيوني",
        questionEn = "How do natural indicator colors respond to acidic vs. basic solutions, and how does solid NaCl change when added to water?",
        questionAr = "كيف يتغير لون الكاشف الطبيعي بين المحاليل الحمضية والقاعدية، وكيف تتفكك بلورات ملح NaCl عند إضافتها إلى الماء؟",
        materials = listOf(
            LabMaterialOption("goggles", "Safety Goggles & Gloves", "نظارات السلامة والقفازات", true),
            LabMaterialOption("beakers", "Clear Beakers & Test Tubes", "كؤوس زجاجية وأنابيب اختبار", true),
            LabMaterialOption("dropper", "Graduated Dropper Pipette", "قطارة مدرجة", true),
            LabMaterialOption("indicator", "Red Cabbage / Universal Indicator", "كاشف الملفوف الأحمر / الكاشف العام", true),
            LabMaterialOption("ph_probe", "pH Probe & Stirring Rod", "مقياس pH وساق تحريك", true),
            LabMaterialOption("solutions", "Vinegar, Pure Water, Baking Soda & NaCl", "خل، ماء نقي، بيكربونات وملح NaCl", true),
            LabMaterialOption("thermometer", "Digital Thermometer", "مقياس حرارة رقمي", true),
            LabMaterialOption("magnet", "Bar Magnet (Not Needed)", "مغناطيس (غير مطلوب)", false)
        ),
        stepOptions = listOf(
            LabStepOption("safety", 1, "Wear goggles and check clean beakers", "ارتداء النظارات وفحص نظافة الكؤوس"),
            LabStepOption("prepare_samples", 2, "Pour water/indicator or place NaCl crystals in beaker", "سكب الماء والكاشف أو وضع بلورات NaCl في الكأس"),
            LabStepOption("baseline_reading", 3, "Record initial neutral pH and initial crystal state", "تسجيل قيمة pH الأولية وحالة البلورات قبل الخلط"),
            LabStepOption("add_test_reagent", 4, "Add acid/base drops with dropper or stir NaCl in water", "تقطير الحمض/القاعدة بالقطارة أو تحريك الملح في الماء"),
            LabStepOption("observe_record", 5, "Record observed color shift, ion dispersion, and final pH", "تسجيل تغير اللون وانتشار الأيونات وقيمة pH النهائية")
        ),
        independentOptionsEn = listOf(
            "Type of test solution added (acid, neutral, base, or NaCl)",
            "Brand of glass test tube",
            "Time of day"
        ),
        independentOptionsAr = listOf(
            "نوع المادة أو المحلول المضاف (حمض، متعادل، قاعدة، أو NaCl)",
            "الشركة المصنعة للأنبوب الزجاجي",
            "الوقت من اليوم"
        ),
        dependentOptionsEn = listOf(
            "Indicator color shift, measured pH, and crystal dissolving state",
            "Volume of water kept constant in every beaker",
            "Number of test tubes in the wooden rack"
        ),
        dependentOptionsAr = listOf(
            "تغير لون الكاشف، قيمة pH المقاسة، وحالة ذوبان البلورات",
            "حجم الماء الثابت في كل كأس",
            "عدد أنابيب الاختبار في الحامل"
        ),
        controlledOptionsEn = listOf(
            "Water volume (100 mL), indicator concentration, and room temperature",
            "Color observed after adding drops",
            "Solution acidity level (pH)"
        ),
        controlledOptionsAr = listOf(
            "حجم الماء (100 مل) وتركيز الكاشف ودرجة حرارة الغرفة",
            "اللون الظاهر بعد التقطير",
            "درجة الحموضة pH للمحلول"
        ),
        expectedIndependentIndex = 0,
        expectedDependentIndex = 0,
        expectedControlledIndex = 0
    )

    fun evaluatePlanQuality(
        labId: String,
        progress: VirtualLabProgressEntity,
        isArabic: Boolean
    ): InvestigationFeedback {
        val spec = specFor(labId)
        val strengths = mutableListOf<String>()
        val improvements = mutableListOf<String>()
        var score = 0

        // 1. Objective in own words
        if (progress.studentObjective.trim().length >= 12) {
            score += 20
            strengths += if (isArabic) "صغتَ هدف التجربة بأسلوبك بوضوح." else "You stated the investigation objective clearly in your own words."
        } else {
            improvements += if (isArabic) "اكتب هدف التجربة بجملة واضحة توضح ما تريد اختباره." else "Write a clear objective sentence explaining what relationship you want to test."
        }

        // 2. Prediction + Reasoning
        val hasPredText = progress.studentPrediction.trim().length >= 8 || progress.predictionChoice >= 0
        val hasReason = progress.predictionReasoning.trim().length >= 10
        if (hasPredText && hasReason) {
            score += 20
            strengths += if (isArabic) "تضمّن توقعك تفسيراً علمياً للسبب المتوقع." else "Your prediction includes scientific reasoning explaining why you expect that outcome."
        } else if (hasPredText) {
            score += 10
            improvements += if (isArabic) "أضف سبباً علمياً لتوقعك (مثلاً: بسبب تصاعد غاز أو تغير أيونات H⁺)." else "Add scientific reasoning explaining WHY you expect that result."
        } else {
            improvements += if (isArabic) "أدخل توقعك العلمي وسبب توقعك قبل بدء الخطة." else "Enter your prediction and scientific reasoning before planning steps."
        }

        // 3. Materials Selection
        val chosenMats = progress.selectedMaterials.split("|").filter { it.isNotBlank() }.toSet()
        val essentialIds = spec.materials.filter { it.isEssential }.map { it.id }
        val nonEssentialIds = spec.materials.filter { !it.isEssential }.map { it.id }
        val missingEssential = essentialIds.filterNot { it in chosenMats }
        val pickedUnneeded = nonEssentialIds.filter { it in chosenMats }

        if (missingEssential.isEmpty() && pickedUnneeded.isEmpty()) {
            score += 20
            strengths += if (isArabic) "اخترتَ جميع الأدوات والمواد الصحيحة بدقة دون معدات زائدة." else "You selected every essential tool and reagent cleanly without unnecessary equipment."
        } else {
            if (chosenMats.isNotEmpty()) score += 10
            if (missingEssential.isNotEmpty()) {
                val sampleMissing = spec.materials.first { it.id == missingEssential.first() }
                val label = if (isArabic) sampleMissing.nameAr else sampleMissing.nameEn
                improvements += if (isArabic) "تأكد من إضافة الأدوات الأساسية مثل: $label." else "Check essential equipment you still need, such as: $label."
            }
            if (pickedUnneeded.isNotEmpty()) {
                improvements += if (isArabic) "أزِل الأدوات غير اللازمة لهذه التجربة الآمنة." else "Remove unnecessary equipment that is not used in this room-temperature investigation."
            }
        }

        // 4. Variables (Independent, Dependent, Controlled)
        val expectedInd = if (isArabic) spec.independentOptionsAr[spec.expectedIndependentIndex] else spec.independentOptionsEn[spec.expectedIndependentIndex]
        val expectedDep = if (isArabic) spec.dependentOptionsAr[spec.expectedDependentIndex] else spec.dependentOptionsEn[spec.expectedDependentIndex]
        val expectedCtrl = if (isArabic) spec.controlledOptionsAr[spec.expectedControlledIndex] else spec.controlledOptionsEn[spec.expectedControlledIndex]

        val varMatches = listOf(
            progress.independentVar == spec.independentOptionsEn[spec.expectedIndependentIndex] ||
                progress.independentVar == spec.independentOptionsAr[spec.expectedIndependentIndex],
            progress.dependentVar == spec.dependentOptionsEn[spec.expectedDependentIndex] ||
                progress.dependentVar == spec.dependentOptionsAr[spec.expectedDependentIndex],
            progress.controlledVar == spec.controlledOptionsEn[spec.expectedControlledIndex] ||
                progress.controlledVar == spec.controlledOptionsAr[spec.expectedControlledIndex]
        ).count { it }

        if (varMatches == 3) {
            score += 20
            strengths += if (isArabic) "حددتَ المتغير المستقل والتابع والثابت بدقة علمية." else "You accurately distinguished the independent, dependent, and controlled variables."
        } else {
            score += varMatches * 5
            improvements += if (isArabic) {
                "راجع المتغيرات: المستقل هو ما تغيره ($expectedInd)، والتابع هو ما تقيسه ($expectedDep)، والثابت ما تحافظ عليه ($expectedCtrl)."
            } else {
                "Review variables: Independent = what you change ($expectedInd); Dependent = what you measure ($expectedDep); Controlled = what stays constant."
            }
        }

        // 5. Planned Steps Order
        val chosenSteps = progress.selectedStepsOrder.split("|").filter { it.isNotBlank() }
        val stepPriorities = chosenSteps.mapNotNull { id -> spec.stepOptions.find { it.id == id }?.orderPriority }
        val inOrder = stepPriorities.size >= 4 && stepPriorities.zipWithNext().all { (a, b) -> a < b }
        if (inOrder && "safety" in chosenSteps && "observe_record" in chosenSteps) {
            score += 20
            strengths += if (isArabic) "رتّبتَ خطوات العمل بتسلسل منطقي وآمن من السلامة إلى تسجيل البيانات." else "Your planned procedure follows a safe, logical sequence from setup to data recording."
        } else {
            if (chosenSteps.size >= 2) score += 8
            improvements += if (isArabic) "رتّب الخطوات بحيث تبدأ بالسلامة والقياس الأولي قبل الخلط ثم تسجيل الملاحظات." else "Order your steps so safety checks and baseline readings come before mixing and final measurements."
        }

        return InvestigationFeedback(
            readinessScore = score.coerceIn(0, 100),
            strengths = strengths,
            improvements = improvements
        )
    }

    fun evaluateEvidenceQuality(
        progress: VirtualLabProgressEntity,
        isArabic: Boolean
    ): InvestigationFeedback {
        val strengths = mutableListOf<String>()
        val improvements = mutableListOf<String>()
        var score = 0

        if (progress.reactionRunCount > 0 && progress.lastMeasuredPh.isNotBlank()) {
            score += 25
            strengths += if (isArabic) "أجريتَ المحاكاة فعلياً وراقبتَ التغيرات المباشرة." else "You executed the simulation and observed real displayed changes."
        } else {
            improvements += if (isArabic) "شغّل المحاكاة في مرحلة التنفيذ لمشاهدة القياسات الفعلية." else "Run the simulation in the Conduct stage first so measurements come from real observations."
        }

        if (progress.recordedMeasurements.isNotBlank() || progress.observationNotes.trim().length >= 12) {
            score += 25
            strengths += if (isArabic) "سجلتَ أدلة وقياسات من التجربة." else "You recorded specific observations and measurements during the run."
        } else {
            improvements += if (isArabic) "سجّل قراءة أو ملاحظة واحدة على الأقل أثناء تشغيل التجربة." else "Capture at least one measurement snapshot or detailed observation during the run."
        }

        if (progress.predictionComparison.isNotBlank() && progress.evidenceExplanation.trim().length >= 12) {
            score += 25
            strengths += if (isArabic) "قارنتَ النتائج بتوقعك ودعمت تفسيرك بالدليل." else "You compared your outcomes against your prediction and cited experimental evidence."
        } else {
            improvements += if (isArabic) "قارن ما حدث بتوقعك السابق واستشهد بأرقام pH أو الحرارة أو اللون في التفسير." else "Compare the observed result with your initial prediction and cite specific temperature, pH, color, or gas evidence."
        }

        if (progress.studentConclusion.trim().length >= 12 && progress.errorOrImprovement.trim().length >= 8) {
            score += 25
            strengths += if (isArabic) "كتبتَ استنتاجاً علمياً وحددتَ مصدر خطأ أو تحسيناً ممكناً." else "You wrote a scientific conclusion and identified a realistic improvement or error source."
        } else {
            improvements += if (isArabic) "أكمل الاستنتاج واذكر مصدر خطأ محتمل أو طريقة لتحسين الدقة." else "Complete your conclusion and note one possible source of experimental error or improvement."
        }

        return InvestigationFeedback(
            readinessScore = score.coerceIn(0, 100),
            strengths = strengths,
            improvements = improvements
        )
    }

    fun normalizeChemAnswer(raw: String): String {
        val sb = StringBuilder(raw.length)
        for (ch in raw.trim().lowercase()) {
            when (ch) {
                '₀', '⁰' -> sb.append('0')
                '₁', '¹' -> sb.append('1')
                '₂', '²' -> sb.append('2')
                '₃', '³' -> sb.append('3')
                '₄', '⁴' -> sb.append('4')
                '₅', '⁵' -> sb.append('5')
                '₆', '⁶' -> sb.append('6')
                '₇', '⁷' -> sb.append('7')
                '₈', '⁸' -> sb.append('8')
                '₉', '⁹' -> sb.append('9')
                '⁺', '⁻' -> Unit
                else -> if (!ch.isWhitespace()) sb.append(ch)
            }
        }
        return sb.toString()
    }
}
