package com.example.data.ai

import com.example.data.local.LessonEntity
import com.example.data.local.QuizAttemptEntity
import com.example.domain.model.ChemCurriculum5E
import com.example.domain.model.ChemToolsEngine
import java.util.Locale

enum class TutorActionMode {
    NORMAL,
    SIMPLIFY,
    REEXPLAIN,
    EXTRA_EXAMPLE
}

data class AiTeacherReply(
    val titleEn: String,
    val titleAr: String,
    val bodyEn: String,
    val bodyAr: String,
    val formulaHint: String = "",
    val suggestedActionRoute: String? = null,
    val isCloudAi: Boolean = false,
    val sourceLabelEn: String = "Offline Chemistry Engine",
    val sourceLabelAr: String = "محرك الكيمياء المحلي (بدون نت)"
)

data class PracticePrompt(
    val questionEn: String,
    val questionAr: String,
    val hint1En: String,
    val hint1Ar: String,
    val hint2En: String,
    val hint2Ar: String,
    val hint3En: String,
    val hint3Ar: String,
    val answerEn: String,
    val answerAr: String
)

/**
 * Deterministic offline Chemistry AI Teacher engine (Honest offline tutor & diagnostic engine).
 * Runs 100% on-device with zero internet dependency since cloud Gemini provisioning was declined.
 */
object ChemAiTeacherEngine {
    private val formulaRegex = Regex("""\b([A-Z][a-z]?\d*|\([A-Za-z0-9]+\)\d*){2,}\b""")

    fun answerQuestion(
        query: String,
        simplifiedMode: Boolean,
        lessons: List<LessonEntity>,
        attempts: List<QuizAttemptEntity>,
        activeLesson: LessonEntity? = null,
        mode: TutorActionMode = TutorActionMode.NORMAL
    ): AiTeacherReply {
        if (activeLesson != null && mode != TutorActionMode.NORMAL) {
            return buildLessonPedagogicalReply(activeLesson, mode)
        }
        val trimmed = query.trim()
        val lower = trimmed.lowercase(Locale.US)

        // 1. Check if user asked for molar mass or typed a chemical formula explicitly
        val formulaMatch = formulaRegex.find(ChemToolsEngine.normalizeSubscripts(trimmed))
        if (formulaMatch != null && (lower.contains("mass") || lower.contains("mol") ||
                lower.contains("كتل") || lower.contains("مول") || lower.contains("calculate") ||
                lower.contains("احسب") || trimmed.length <= 16)
        ) {
            val formula = formulaMatch.value
            val mm = ChemToolsEngine.calculateMolarMass(formula)
            if (mm.isValid) {
                val breakdownEn = mm.contributions.joinToString(" + ") {
                    "${it.count}×${it.symbol}(${String.format(Locale.US, "%.2f", it.atomicMass)})"
                }
                val formatted = String.format(Locale.US, "%.2f", mm.totalMolarMass)
                return AiTeacherReply(
                    titleEn = "Molar Mass Step-by-Step: $formula",
                    titleAr = "حساب الكتلة المولية خطوة بخطوة: $formula",
                    bodyEn = if (simplifiedMode) {
                        "$formula has Molar Mass = $formatted g/mol.\nSteps: $breakdownEn."
                    } else {
                        "To calculate Molar Mass of $formula, multiply each element's atomic mass by its subscript:\n• $breakdownEn = $formatted g/mol.\nRemember: n = m / M lets you convert any gram mass into moles!"
                    },
                    bodyAr = if (simplifiedMode) {
                        "الكتلة المولية للصيغة $formula تساوي $formatted جم/مول.\nالحساب: $breakdownEn"
                    } else {
                        "لحساب الكتلة المولية للصيغة $formula نضرب عدد ذرات كل عنصر في كتلته الذرية ثم نجمع:\n• $breakdownEn = $formatted جم/مول.\nتذكّر: n = m / M لتحويل الكتلة إلى مولات."
                    },
                    formulaHint = "M($formula) = $formatted g/mol",
                    suggestedActionRoute = "tools"
                )
            }
        }

        // 2. Mistake diagnosis or study plan request
        if (lower.contains("mistake") || lower.contains("weak") || lower.contains("plan") ||
            lower.contains("diagnos") || lower.contains("أخطا") || lower.contains("مستو") || lower.contains("خطة")
        ) {
            return buildDiagnosticReply(attempts, lessons, simplifiedMode)
        }

        // 3. Topic matchers across Grade 10 units
        return when {
            lower.contains("titrat") || lower.contains("burette") || lower.contains("معاير") || lower.contains("سحاح") ->
                AiTeacherReply(
                    titleEn = "Acid-Base Titration Tutor",
                    titleAr = "دليل المعايرة الحجمية",
                    bodyEn = if (simplifiedMode) {
                        "Drip NaOH slowly from the burette into acid + indicator. Stop at the FIRST persistent pale pink color. Use MaVa = MbVb."
                    } else {
                        "In a volumetric titration, standard base (known M_b) drips from the burette into a measured flask of unknown acid (V_a) with 2 drops of phenolphthalein. Near the equivalence point, add 0.5 mL drops slowly so one drop creates a steady pale pink endpoint! For 1:1 monoprotic reactions: M_a × V_a = M_b × V_b."
                    },
                    bodyAr = if (simplifiedMode) {
                        "أضف القاعدة قطرة بقطرة من السحاحة إلى الحمض مع الفينولفثالين، وتوقف عند ثبات أول لون وردي فاتح. طبّق M_aV_a = M_bV_b."
                    } else {
                        "في المعايرة نضيف القاعدة معلومة التركيز من السحاحة إلى حجم محدد من الحمض مع الفينولفثالين. اقترب بقطرات 0.5 مل قرب نقطة التكافؤ وتوقف فور ثبات اللون الوردي الفاتح! استخدم: M_a × V_a = M_b × V_b."
                    },
                    formulaHint = "MₐVₐ = M_bV_b",
                    suggestedActionRoute = "lab"
                )

            lower.contains("vinegar") || lower.contains("soda") || lower.contains("endotherm") ||
                lower.contains("exotherm") || lower.contains("خل") || lower.contains("بيكربون") || lower.contains("ماص") ->
                AiTeacherReply(
                    titleEn = "Vinegar, Baking Soda & Enthalpy",
                    titleAr = "تفاعل الخل والبيكربونات والطاقة الحرارية",
                    bodyEn = if (simplifiedMode) {
                        "Vinegar + baking soda makes CO₂ bubbles (balloon inflates) and gets colder (endothermic, ΔH > 0)."
                    } else {
                        "CH₃COOH + NaHCO₃ → CH₃COONa + H₂O + CO₂↑. Breaking solid bicarbonate and forming expanding CO₂ gas absorbs more heat than bond formation releases, so flask temperature drops ~2–4 °C (Endothermic, ΔH > 0). In contrast, Mg + HCl warms the flask (Exothermic, ΔH < 0)."
                    },
                    bodyAr = if (simplifiedMode) {
                        "الخل + البيكربونات ينتج غاز CO₂ (ينفخ البالون) وتنخفض الحرارة (ماص للحرارة ΔH > 0)."
                    } else {
                        "CH₃COOH + NaHCO₃ → CH₃COONa + H₂O + CO₂↑. يمتص التفاعل حرارة من المحلول فتنخفض قراءة الحرارة ~2–4 °م (تفاعل ماص ΔH > 0)، على عكس تفاعل المغنيسيوم مع الحمض الطارد للحرارة (ΔH < 0)."
                    },
                    formulaHint = "CH₃COOH + NaHCO₃ → CH₃COONa + H₂O + CO₂↑",
                    suggestedActionRoute = "lab"
                )

            lower.contains("ph") || lower.contains("acid") || lower.contains("base") ||
                lower.contains("حمض") || lower.contains("قاعد") || lower.contains("رقم هيدروجين") ->
                AiTeacherReply(
                    titleEn = "Acids, Bases & Logarithmic pH",
                    titleAr = "الأحماض والقواعد ومقياس pH",
                    bodyEn = if (simplifiedMode) {
                        "pH < 7 = Acid • pH 7 = Neutral • pH > 7 = Base. Every 1 pH step is 10× concentration!"
                    } else {
                        "The pH scale runs 0–14 via pH = -log₁₀[H⁺]. Acids (< 7) donate H⁺ and turn litmus red; bases (> 7) accept H⁺ and turn litmus blue. Remember each 1-unit change shifts acidity by 10×, so pH 2 is 100× stronger than pH 4."
                    },
                    bodyAr = if (simplifiedMode) {
                        "pH < 7 حمض • pH = 7 متعادل • pH > 7 قاعدة. كل وحدة تغير التركيز 10 أضعاف."
                    } else {
                        "يمتد المقياس من 0 إلى 14 عبر العلاقة pH = -log₁₀[H⁺]. كل وحدة pH تعني تغير التركيز بعشر أضعاف؛ فمحلول pH=2 أقوى بـ 100 مرة من pH=4."
                    },
                    formulaHint = "pH + pOH = 14",
                    suggestedActionRoute = "tools"
                )

            lower.contains("atom") || lower.contains("isotope") || lower.contains("proton") || lower.contains("electron") ||
                lower.contains("ذرة") || lower.contains("نظير") || lower.contains("توزيع") || lower.contains("تكافؤ") ->
                AiTeacherReply(
                    titleEn = "Atomic Structure & Electron Shells",
                    titleAr = "البنية الذرية والنظائر والتوزيع الإلكتروني",
                    bodyEn = if (simplifiedMode) {
                        "Protons = Atomic Number Z (element ID). Neutrons = A - Z. Outer shell electrons = Valence."
                    } else {
                        "Atomic number Z counts protons and defines the element. Isotopes share Z and valence electrons (identical reactions) but differ in neutrons (N = A - Z). Fill shells cleanly via 1s² 2s² 2p⁶ 3s² 3p⁶."
                    },
                    bodyAr = if (simplifiedMode) {
                        "البروتونات = العدد الذري Z، والنيوترونات = A - Z، وإلكترونات الغلاف الأخير = التكافؤ."
                    } else {
                        "يحدد العدد الذري Z هوية العنصر. النظائر تتفق في Z وتختلف في النيوترونات (N = A - Z). نوزع الإلكترونات تصاعدياً 1s 2s 2p 3s 3p لتحديد إلكترونات التكافؤ."
                    },
                    formulaHint = "A = Z + n⁰",
                    suggestedActionRoute = "learn"
                )

            lower.contains("vsepr") || lower.contains("bond") || lower.contains("ionic") || lower.contains("covalent") ||
                lower.contains("رابط") || lower.contains("أيوني") || lower.contains("تساهم") || lower.contains("هيدروجيني") ->
                AiTeacherReply(
                    titleEn = "Chemical Bonds & VSEPR 3D Shapes",
                    titleAr = "الروابط الكيميائية والأشكال الجزيئية",
                    bodyEn = if (simplifiedMode) {
                        "Metal + Nonmetal = Ionic (conducts in water/melt). Nonmetal + Nonmetal = Covalent (shares e⁻). Lone pairs bend H₂O to 104.5°."
                    } else {
                        "Ionic compounds transfer electrons to build high-melting crystal lattices. Covalent molecules share pairs; VSEPR predicts Linear CO₂ (180°), Bent H₂O (104.5° due to 2 lone pairs), and Tetrahedral CH₄ (109.5°). H bonded to N/O/F enables strong Hydrogen Bonding!"
                    },
                    bodyAr = if (simplifiedMode) {
                        "فلز + لافلز = أيونية. لافلز + لافلز = تساهمية. الأزواج الحرة تحني الماء إلى 104.5°."
                    } else {
                        "الرابطة الأيونية تنتج من انتقال الإلكترونات وتوصل مصهورة ومحلولة، والتساهمية من المشاركة. تتنافر أزواج الإلكترونات وفق VSEPR فتأخذ CO₂ شكلاً خطياً والماء منحنياً، وترفع الروابط الهيدروجينية غليان الماء."
                    },
                    formulaHint = "Na⁺Cl⁻ | H₂O (104.5°) | CH₄ (109.5°)",
                    suggestedActionRoute = "games"
                )

            lower.contains("rate") || lower.contains("catalyst") || lower.contains("gas") || lower.contains("kmt") ||
                lower.contains("سرع") || lower.contains("حفاز") || lower.contains("تصادم") || lower.contains("غاز") ->
                AiTeacherReply(
                    titleEn = "Gas Laws & Reaction Kinetics",
                    titleAr = "قوانين الغازات وسرعة التفاعل",
                    bodyEn = if (simplifiedMode) {
                        "K = °C + 273. Speed up reactions with: Higher Temp, Higher Concentration, Powdered Solid, or a Catalyst (lowers Ea)."
                    } else {
                        "By Collision Theory, reacting molecules need sufficient energy (≥ Ea) and proper orientation. Heating increases collision frequency & energy; powdering raises surface area; higher molarity adds crowding; a catalyst lowers activation energy Ea without being consumed."
                    },
                    bodyAr = if (simplifiedMode) {
                        "كلفن = °م + 273. تزداد السرعة برفع الحرارة والتركيز والطحن وإضافة عامل حفاز (يخفض Ea)."
                    } else {
                        "تسرّع الحرارة والتركيز ومساحة السطح التفاعل بزيادة التصادمات الفعالة، بينما يخفض العامل الحفاز طاقة التنشيط Ea دون أن يُستهلك."
                    },
                    formulaHint = "P₁V₁ = P₂V₂  |  Catalyst → Ea ↓",
                    suggestedActionRoute = "lab"
                )

            else -> {
                val matchedLesson = lessons.firstOrNull {
                    it.titleEn.contains(trimmed, ignoreCase = true) ||
                        it.titleAr.contains(trimmed, ignoreCase = true) ||
                        it.vocabularyEn.contains(trimmed, ignoreCase = true) ||
                        it.vocabularyAr.contains(trimmed, ignoreCase = true)
                }
                if (matchedLesson != null) {
                    val bundle = ChemCurriculum5E.bundleFor(matchedLesson.id, matchedLesson.titleEn, matchedLesson.titleAr)
                    AiTeacherReply(
                        titleEn = matchedLesson.titleEn,
                        titleAr = matchedLesson.titleAr,
                        bodyEn = "${matchedLesson.summaryEn}\n\nMisconception Fix: ${bundle.misconceptionEn}",
                        bodyAr = "${matchedLesson.summaryAr}\n\nتنبيه علمي: ${bundle.misconceptionAr}",
                        formulaHint = matchedLesson.keyEquation,
                        suggestedActionRoute = "learn"
                    )
                } else if (activeLesson != null && (lower.contains("this lesson") || lower.contains("current") ||
                        lower.contains("هذا الدرس") || lower.contains("اشرح"))) {
                    buildLessonPedagogicalReply(activeLesson, if (simplifiedMode) TutorActionMode.SIMPLIFY else TutorActionMode.REEXPLAIN)
                } else {
                    AiTeacherReply(
                        titleEn = "Mrs. Israa Abu Saada's Offline Chemistry AI Coach",
                        titleAr = "المعلم الذكي للكيمياء (وضع العمل المحلي)",
                        bodyEn = "Ask me any Grade 10 Chemistry question! Try typing a formula like \"H2SO4\" or \"Ca(OH)2\" for molar mass, or ask about: Isotopes, Periodic Trends, Ionic vs Covalent, VSEPR, Balancing Equations, Titration, pH, Endothermic reactions, or Catalysts.",
                        bodyAr = "اسألني أي سؤال في كيمياء الصف العاشر! يمكنك كتابة صيغة مثل \"Ca(OH)2\" لحساب كتلتها المولية، أو السؤال عن: النظائر، التدرج الدوري، الروابط، VSEPR، وزن المعادلات، المعايرة، pH، التفاعلات الماصة، أو سرعة التفاعل.",
                        formulaHint = "CH₃COOH + NaHCO₃ → CH₃COONa + H₂O + CO₂↑",
                        suggestedActionRoute = null
                    )
                }
            }
        }
    }

    fun buildLessonPedagogicalReply(lesson: LessonEntity, mode: TutorActionMode): AiTeacherReply {
        val bundle = ChemCurriculum5E.bundleFor(lesson.id, lesson.titleEn, lesson.titleAr)
        return when (mode) {
            TutorActionMode.SIMPLIFY -> AiTeacherReply(
                titleEn = "Simplified Summary: ${lesson.titleEn}",
                titleAr = "تبسيط الدرس: ${lesson.titleAr}",
                bodyEn = "• Core Idea: ${lesson.summaryEn}\n• Key Vocabulary: ${lesson.vocabularyEn}\n• Quick Check Tip: ${lesson.reviewEn.ifBlank { lesson.objectivesEn }}",
                bodyAr = "• الفكرة الأساسية: ${lesson.summaryAr}\n• أهم المفردات: ${lesson.vocabularyAr}\n• نقطة سريعة: ${lesson.reviewAr.ifBlank { lesson.objectivesAr }}",
                formulaHint = lesson.keyEquation,
                suggestedActionRoute = "learn"
            )
            TutorActionMode.REEXPLAIN -> AiTeacherReply(
                titleEn = "Another Perspective: ${lesson.titleEn}",
                titleAr = "شرح بطريقة مختلفة: ${lesson.titleAr}",
                bodyEn = "Think of it this way:\n${bundle.exploreEn}\n\nAvoid this common trap: ${bundle.misconceptionEn}\n\nReal-world UAE link: ${bundle.uaeConnectionEn}",
                bodyAr = "فكّر فيها بهذه الطريقة:\n${bundle.exploreAr}\n\nتجنّب هذا الخطأ الشائع: ${bundle.misconceptionAr}\n\nربط من واقع الإمارات: ${bundle.uaeConnectionAr}",
                formulaHint = lesson.keyEquation,
                suggestedActionRoute = "lab"
            )
            TutorActionMode.EXTRA_EXAMPLE -> {
                val (exEn, exAr) = workedExampleForUnit(lesson.unitOrder)
                AiTeacherReply(
                    titleEn = "Worked Example (${lesson.titleEn})",
                    titleAr = "مثال محلول إضافي (${lesson.titleAr})",
                    bodyEn = exEn,
                    bodyAr = exAr,
                    formulaHint = lesson.keyEquation,
                    suggestedActionRoute = "quiz"
                )
            }
            TutorActionMode.NORMAL -> AiTeacherReply(
                titleEn = lesson.titleEn,
                titleAr = lesson.titleAr,
                bodyEn = "${lesson.summaryEn}\n\nObjectives: ${lesson.objectivesEn}",
                bodyAr = "${lesson.summaryAr}\n\nالأهداف: ${lesson.objectivesAr}",
                formulaHint = lesson.keyEquation,
                suggestedActionRoute = "learn"
            )
        }
    }

    private fun workedExampleForUnit(unitOrder: Int): Pair<String, String> = when (unitOrder) {
        1 -> "Example: Chlorine-35 has Z = 17 and A = 35.\n1) Protons = Z = 17.\n2) Neutrons = A - Z = 35 - 17 = 18.\n3) Electron config = [Ne] 3s² 3p⁵ (7 valence electrons → Group 17 Halogen)." to
            "مثال محلول: ذرة الكلور-35 (Z = 17, A = 35):\n1) البروتونات = 17.\n2) النيوترونات = 35 - 17 = 18.\n3) التوزيع الإلكتروني = 2, 8, 7 (7 إلكترونات تكافؤ ← مجموعة 17 هالوجينات)."
        2 -> "Example: Compare CO₂ vs H₂O geometry.\n• CO₂ has 2 bond pairs and 0 lone pairs on C → Linear (180°, nonpolar).\n• H₂O has 2 bond pairs and 2 lone pairs on O → Bent (104.5°, polar + H-bonds)." to
            "مثال محلول: قارن شكل CO₂ مع H₂O:\n• CO₂: زوجا ربط وصفر أزواج حرة حول الكربون ← خطي 180° (غير قطبي).\n• H₂O: زوجا ربط وزوجان حران حول الأكسجين ← منحنٍ 104.5° (قطبي ويرتبط هيدروجينياً)."
        3 -> "Example: How many moles of H₂O form from 4.0 g H₂ + excess O₂ in 2H₂ + O₂ → 2H₂O?\n1) n(H₂) = 4.0 / 2.02 ≈ 1.98 mol.\n2) Mole ratio 2:2 = 1:1 → n(H₂O) ≈ 1.98 mol (≈ 35.7 g)." to
            "مثال محلول: ما عدد مولات الماء الناتجة من تفاعل 4.0 جم H₂ في 2H₂ + O₂ → 2H₂O؟\n1) n(H₂) = 4.0 / 2.02 ≈ 1.98 مول.\n2) النسبة المولية 2:2 أي 1:1 ← ينتج ≈ 1.98 مول ماء (≈ 35.7 جم)."
        4 -> "Example: 25.0 mL of unknown HCl reaches pale-pink endpoint after 20.0 mL of 0.50 M NaOH.\n• MₐVₐ = M_bV_b → Mₐ = (0.50 × 20.0) / 25.0 = 0.40 M HCl." to
            "مثال محلول: تعادل 25.0 مل من HCl مجهول التركيز مع 20.0 مل من 0.50 M NaOH:\n• MₐVₐ = M_bV_b ← Mₐ = (0.50 × 20.0) / 25.0 = 0.40 M."
        else -> "Example: A gas occupies 4.0 L at 1.5 atm. At constant T, what volume at 3.0 atm?\n• P₁V₁ = P₂V₂ → V₂ = (1.5 × 4.0) / 3.0 = 2.0 L (pressure doubled → volume halved)." to
            "مثال محلول: غاز حجمه 4.0 لتر عند ضغط 1.5 atm. ما حجمه عند 3.0 atm بثبات الحرارة؟\n• P₁V₁ = P₂V₂ ← V₂ = (1.5 × 4.0) / 3.0 = 2.0 لتر (تضاعف الضغط فنصف الحجم)."
    }

    fun buildDiagnosticReply(
        attempts: List<QuizAttemptEntity>,
        lessons: List<LessonEntity>,
        simplifiedMode: Boolean
    ): AiTeacherReply {
        if (attempts.isEmpty()) {
            return AiTeacherReply(
                titleEn = "Study Starter Plan",
                titleAr = "خطة الانطلاق الموصى بها",
                bodyEn = "You haven't taken a timed quiz yet! Start with Unit 1 Lesson 1, complete 1 interactive lab, then take a 5-question Diagnostic Quiz so I can diagnose your strengths.",
                bodyAr = "لم تُجرِ اختباراً بعد! ابدأ بالدرس الأول من الوحدة الأولى ثم المختبر التفاعلي، وبعدها اختبر نفسك بـ 5 أسئلة لأحلل مستواك بدقة.",
                suggestedActionRoute = "quiz"
            )
        }
        val weakestAttempt = attempts.minByOrNull {
            if (it.totalQuestions == 0) 100 else (it.score * 100) / it.totalQuestions
        } ?: attempts.last()
        val pct = if (weakestAttempt.totalQuestions == 0) 0 else (weakestAttempt.score * 100) / weakestAttempt.totalQuestions
        val suggestedLesson = lessons.firstOrNull { it.unitId == weakestAttempt.unitId } ?: lessons.firstOrNull()

        return AiTeacherReply(
            titleEn = "Smart Quiz & Study Diagnosis",
            titleAr = "تشخيص الأداء وخطة التحسين الذكية",
            bodyEn = if (simplifiedMode) {
                "Focus Area: ${weakestAttempt.unitTitleEn} (Score $pct%). Review \"${suggestedLesson?.titleEn ?: "Core Lesson"}\" and try Easy Mode in Game City."
            } else {
                "Based on your local quiz history, your lowest score was $pct% in ${weakestAttempt.unitTitleEn}.\n• Recommended Action 1: Re-read \"${suggestedLesson?.titleEn ?: "Unit Lesson"}\" with Simplified Highlights.\n• Recommended Action 2: Practice equations & concepts in Game City and re-test 5 DOK2 questions."
            },
            bodyAr = if (simplifiedMode) {
                "نقطة التركيز: ${weakestAttempt.unitTitleAr} ($pct%). راجع درس \"${suggestedLesson?.titleAr ?: "الدرس"}\" وجرب الألعاب التفاعلية."
            } else {
                "بناءً على سجل اختباراتك، كانت أقل نتيجة ($pct%) في ${weakestAttempt.unitTitleAr}.\n• الخطوة 1: راجع درس \"${suggestedLesson?.titleAr ?: "الوحدة"}\" واستمع للشرح الصوتي.\n• الخطوة 2: تدرب في مدينة الألعاب ثم أعد اختباراً قصيراً لتعزيز إتقانك."
            },
            suggestedActionRoute = "learn"
        )
    }

    val samplePrompts: List<PracticePrompt> = listOf(
        PracticePrompt(
            questionEn = "Find the mass (g) of 0.50 mol of NaHCO₃ (M = 84.0 g/mol).",
            questionAr = "احسب كتلة 0.50 مول من بيكربونات الصوديوم NaHCO₃ (الكتلة المولية 84 جم/مول).",
            hint1En = "Hint 1: Identify the formula connecting mass (m), moles (n), and molar mass (M).",
            hint1Ar = "تلميح 1: تذكّر العلاقة التي تربط الكتلة بالمولات والكتلة المولية.",
            hint2En = "Hint 2: Rearrange n = m / M to solve for m = n × M.",
            hint2Ar = "تلميح 2: أعد ترتيب n = m / M لتصبح m = n × M.",
            hint3En = "Hint 3: Multiply 0.50 mol × 84.0 g/mol.",
            hint3Ar = "تلميح 3: اضرب 0.50 مول × 84.0 جم/مول.",
            answerEn = "m = 0.50 × 84.0 = 42.0 grams",
            answerAr = "الكتلة = 0.50 × 84.0 = 42.0 جرام"
        ),
        PracticePrompt(
            questionEn = "If 30 mL of 2.0 M HCl is diluted to 120 mL, what is the final molarity M₂?",
            questionAr = "خُفِّف 30 مل من حمض HCl تركيزه 2.0 M إلى حجم 120 مل. ما التركيز الجديد؟",
            hint1En = "Hint 1: Solute moles do not change when adding pure water.",
            hint1Ar = "تلميح 1: عدد مولات المذاب يبقى ثابتاً عند إضافة الماء.",
            hint2En = "Hint 2: Apply dilution law M₁V₁ = M₂V₂.",
            hint2Ar = "تلميح 2: طبّق معادلة التخفيف M₁V₁ = M₂V₂.",
            hint3En = "Hint 3: M₂ = (2.0 × 30) / 120.",
            hint3Ar = "تلميح 3: M₂ = (2.0 × 30) / 120.",
            answerEn = "M₂ = 60 / 120 = 0.50 M",
            answerAr = "التركيز الجديد M₂ = 0.50 M"
        ),
        PracticePrompt(
            questionEn = "Why does adding MnO₂ catalyst speed up 2H₂O₂ → 2H₂O + O₂ without warming the flask externally?",
            questionAr = "لماذا يسرّع الحفاز MnO₂ تفكك فوق أكسيد الهيدروجين دون تسخين خارجي؟",
            hint1En = "Hint 1: Think about the energy hill reactants must climb before products form.",
            hint1Ar = "تلميح 1: فكّر في حاجز الطاقة اللازم لبدء التفاعل.",
            hint2En = "Hint 2: Catalysts offer an alternate pathway with lower Activation Energy (Ea).",
            hint2Ar = "تلميح 2: يوفر العامل الحفاز مساراً بديلاً ذا طاقة تنشيط (Ea) أقل.",
            hint3En = "Hint 3: With lower Ea, far more room-temperature collisions have enough energy to react.",
            hint3Ar = "تلميح 3: عند انخفاض Ea تزداد نسبة التصادمات الفعالة عند درجة حرارة الغرفة.",
            answerEn = "MnO₂ lowers activation energy Ea, boosting effective collisions per second without being consumed.",
            answerAr = "يخفض MnO₂ طاقة التنشيط Ea فتزداد التصادمات الفعالة دون أن يُستهلك."
        )
    )
}
