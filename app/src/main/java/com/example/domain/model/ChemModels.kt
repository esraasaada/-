package com.example.domain.model

import com.example.data.local.LabReportEntity
import com.example.data.local.LessonEntity
import com.example.data.local.LessonPlanEntity
import com.example.data.local.LocalChatMessageEntity
import com.example.data.local.QuizQuestionEntity
import com.example.data.local.StudentProfileEntity
import com.example.data.local.TeacherAssignmentEntity
import com.example.data.local.TeacherClassEntity
import com.example.data.local.UnitEntity
import com.example.data.local.VirtualLabProgressEntity

object TeacherAttribution {
    const val NAME_EN = "Prepared by: Mrs. Israa Abu Saada"
    const val NAME_AR = "إعداد المعلمة: إسراء أبو سعادة"
    const val DISPLAY_EN = "Mrs. Israa Abu Saada"
    const val DISPLAY_AR = "المعلمة إسراء أبو سعادة"
    const val HEADER_EN = "Chemistry Universe | Grade 10 Interactive Platform"
    const val HEADER_AR = "عالم الكيمياء | منصة الكيمياء التفاعلية للصف العاشر"
}

enum class StudentRank(
    val minXp: Int,
    val titleEn: String,
    val titleAr: String,
    val levelNumber: Int
) {
    EXPLORER(0, "Chemistry Explorer", "مستكشف الكيمياء", 1),
    LAB_STUDENT(200, "Lab Student", "طالب المختبر", 2),
    JUNIOR_RESEARCHER(500, "Junior Researcher", "باحث كيميائي", 3),
    REACTION_EXPERT(900, "Reaction Expert", "خبير التفاعلات", 4),
    CHEMISTRY_SCIENTIST(1400, "Chemistry Scientist", "عالم الكيمياء", 5),
    CHEMISTRY_GENIUS(2000, "Chemistry Genius", "عبقري الكيمياء", 6);

    companion object {
        fun forXp(xp: Int): StudentRank {
            return entries.lastOrNull { xp >= it.minXp } ?: EXPLORER
        }

        fun nextRank(current: StudentRank): StudentRank? {
            val idx = entries.indexOf(current)
            return if (idx in 0 until entries.lastIndex) entries[idx + 1] else null
        }

        fun progressInRank(xp: Int): Float {
            val current = forXp(xp)
            val next = nextRank(current) ?: return 1f
            val span = (next.minXp - current.minXp).coerceAtLeast(1)
            return ((xp - current.minXp).toFloat() / span).coerceIn(0f, 1f)
        }
    }
}

data class PeriodicElement(
    val atomicNumber: Int,
    val symbol: String,
    val nameEn: String,
    val nameAr: String,
    val atomicMass: Double,
    val group: Int,
    val period: Int,
    val categoryEn: String,
    val categoryAr: String,
    val electronegativity: Double?,
    val config: String,
    val stateAt25C: String,
    val valence: Int,
    val usesEn: String,
    val usesAr: String
)

object PeriodicCatalog {
    val elements: List<PeriodicElement> = listOf(
        PeriodicElement(1, "H", "Hydrogen", "الهيدروجين", 1.008, 1, 1, "Nonmetal", "لافلز", 2.20, "1s¹", "Gas", 1, "Clean hydrogen fuel & water H₂O", "الوقود النظيف وتركيب الماء"),
        PeriodicElement(2, "He", "Helium", "الهيليوم", 4.003, 18, 1, "Noble Gas", "غاز نبيل", null, "1s²", "Gas", 2, "Weather balloons & MRI cooling", "مناطيد الطقس وتبريد الرنين"),
        PeriodicElement(3, "Li", "Lithium", "الليثيوم", 6.941, 1, 2, "Alkali Metal", "فلز قلوي", 0.98, "[He] 2s¹", "Solid", 1, "Rechargeable EV batteries", "بطاريات المركبات الكهربائية"),
        PeriodicElement(4, "Be", "Beryllium", "البيريليوم", 9.012, 2, 2, "Alkaline Earth", "فلز قلوي ترابي", 1.57, "[He] 2s²", "Solid", 2, "Aerospace alloys & X-ray windows", "سبائك الفضاء"),
        PeriodicElement(5, "B", "Boron", "البورون", 10.81, 13, 2, "Metalloid", "شبه فلز", 2.04, "[He] 2s² 2p¹", "Solid", 3, "Heat-resistant Pyrex lab glass", "زجاج المختبرات المقاوم للحرارة"),
        PeriodicElement(6, "C", "Carbon", "الكربون", 12.011, 14, 2, "Nonmetal", "لافلز", 2.55, "[He] 2s² 2p²", "Solid", 4, "Organic life, diamond, graphene", "الحياة العضوية والألماس والجرافين"),
        PeriodicElement(7, "N", "Nitrogen", "النيتروجين", 14.007, 15, 2, "Nonmetal", "لافلز", 3.04, "[He] 2s² 2p³", "Gas", 5, "78% of air, fertilizers & DNA", "78% من الهواء والأسمدة"),
        PeriodicElement(8, "O", "Oxygen", "الأكسجين", 15.999, 16, 2, "Nonmetal", "لافلز", 3.44, "[He] 2s² 2p⁴", "Gas", 6, "Respiration, combustion, ozone", "التنفس والاحتراق والأوزون"),
        PeriodicElement(9, "F", "Fluorine", "الفلور", 18.998, 17, 2, "Halogen", "هالوجين", 3.98, "[He] 2s² 2p⁵", "Gas", 7, "Toothpaste protection & polymers", "حماية الأسنان والبوليمرات"),
        PeriodicElement(10, "Ne", "Neon", "النيون", 20.180, 18, 2, "Noble Gas", "غاز نبيل", null, "[He] 2s² 2p⁶", "Gas", 8, "Glowing orange-red light tubes", "مصابيح الإضاءة واللافتات"),
        PeriodicElement(11, "Na", "Sodium", "الصوديوم", 22.990, 1, 3, "Alkali Metal", "فلز قلوي", 0.93, "[Ne] 3s¹", "Solid", 1, "Table salt NaCl & baking soda", "ملح الطعام وبيكربونات الصوديوم"),
        PeriodicElement(12, "Mg", "Magnesium", "المغنيسيوم", 24.305, 2, 3, "Alkaline Earth", "فلز قلوي ترابي", 1.31, "[Ne] 3s²", "Solid", 2, "Chlorophyll & lightweight alloys", "الكلوروفيل والسبائك الخفيفة"),
        PeriodicElement(13, "Al", "Aluminum", "الألمنيوم", 26.982, 13, 3, "Post-Transition", "فلز", 1.61, "[Ne] 3s² 3p¹", "Solid", 3, "Aircraft frames & foil (UAE EGA)", "الطائرات ورقائق التغليف"),
        PeriodicElement(14, "Si", "Silicon", "السيليكون", 28.085, 14, 3, "Metalloid", "شبه فلز", 1.90, "[Ne] 3s² 3p²", "Solid", 4, "Solar cells & computer chips", "الخلايا الشمسية والرقائق"),
        PeriodicElement(15, "P", "Phosphorus", "الفوسفور", 30.974, 15, 3, "Nonmetal", "لافلز", 2.19, "[Ne] 3s² 3p³", "Solid", 5, "ATP energy & DNA backbone", "جزيء الطاقة ATP والأسمدة"),
        PeriodicElement(16, "S", "Sulfur", "الكبريت", 32.06, 16, 3, "Nonmetal", "لافلز", 2.58, "[Ne] 3s² 3p⁴", "Solid", 6, "Sulfuric acid H₂SO₄ & rubber", "حمض الكبريتيك والمطاط"),
        PeriodicElement(17, "Cl", "Chlorine", "الكلور", 35.45, 17, 3, "Halogen", "هالوجين", 3.16, "[Ne] 3s² 3p⁵", "Gas", 7, "Water purification & PVC", "تعقيم المياه وملح الطعام"),
        PeriodicElement(18, "Ar", "Argon", "الأرغون", 39.948, 18, 3, "Noble Gas", "غاز نبيل", null, "[Ne] 3s² 3p⁶", "Gas", 8, "Inert welding & window glazing", "اللحام والنوافذ العازلة"),
        PeriodicElement(19, "K", "Potassium", "البوتاسيوم", 39.098, 1, 4, "Alkali Metal", "فلز قلوي", 0.82, "[Ar] 4s¹", "Solid", 1, "Nerve signals & plant growth", "الإشارات العصبية والأسمدة"),
        PeriodicElement(20, "Ca", "Calcium", "الكالسيوم", 40.078, 2, 4, "Alkaline Earth", "فلز قلوي ترابي", 1.00, "[Ar] 4s²", "Solid", 2, "Bones, limestone CaCO₃ & cement", "العظام والحجر الجيري والإسمنت"),
        PeriodicElement(22, "Ti", "Titanium", "التيتانيوم", 47.867, 4, 4, "Transition Metal", "فلز انتقالي", 1.54, "[Ar] 3d² 4s²", "Solid", 2, "Medical implants & spacecraft", "المفاصل الطبية وهياكل الطيران"),
        PeriodicElement(24, "Cr", "Chromium", "الكروم", 51.996, 6, 4, "Transition Metal", "فلز انتقالي", 1.66, "[Ar] 3d⁵ 4s¹", "Solid", 2, "Stainless steel & vivid pigments", "الفولاذ المقاوم للصدأ والأصباغ"),
        PeriodicElement(25, "Mn", "Manganese", "المنغنيز", 54.938, 7, 4, "Transition Metal", "فلز انتقالي", 1.55, "[Ar] 3d⁵ 4s²", "Solid", 2, "Catalyst MnO₂ & steel strength", "المحفز MnO₂ وصناعة الصلب"),
        PeriodicElement(26, "Fe", "Iron", "الحديد", 55.845, 8, 4, "Transition Metal", "فلز انتقالي", 1.83, "[Ar] 3d⁶ 4s²", "Solid", 2, "Hemoglobin oxygen carry & steel", "الهيموغلوبين والصلب الإنشائي"),
        PeriodicElement(27, "Co", "Cobalt", "الكوبالت", 58.933, 9, 4, "Transition Metal", "فلز انتقالي", 1.88, "[Ar] 3d⁷ 4s²", "Solid", 2, "Blue ceramics & battery cathodes", "الخزف الأزرق والبطاريات"),
        PeriodicElement(28, "Ni", "Nickel", "النيكل", 58.693, 10, 4, "Transition Metal", "فلز انتقالي", 1.91, "[Ar] 3d⁸ 4s²", "Solid", 2, "Hydrogenation catalyst & coins", "حفاز الهدرجة والعملات"),
        PeriodicElement(29, "Cu", "Copper", "النحاس", 63.546, 11, 4, "Transition Metal", "فلز انتقالي", 1.90, "[Ar] 3d¹⁰ 4s¹", "Solid", 1, "Electrical wiring & blue salts", "الأسلاك الكهربائية وأملاحه الزرقاء"),
        PeriodicElement(30, "Zn", "Zinc", "الزنك", 65.38, 12, 4, "Transition Metal", "فلز انتقالي", 1.65, "[Ar] 3d¹⁰ 4s²", "Solid", 2, "Galvanized steel & batteries", "جلفنة الحديد والبطاريات"),
        PeriodicElement(35, "Br", "Bromine", "البروم", 79.904, 17, 4, "Halogen", "هالوجين", 2.96, "[Ar] 3d¹⁰ 4s² 4p⁵", "Liquid", 7, "Only liquid nonmetal, flame retardants", "اللافلز السائل الوحيد"),
        PeriodicElement(36, "Kr", "Krypton", "الكريبتون", 83.798, 18, 4, "Noble Gas", "غاز نبيل", 3.00, "[Ar] 3d¹⁰ 4s² 4p⁶", "Gas", 8, "High-speed photography flashes", "مصابيح التصوير الفائق"),
        PeriodicElement(47, "Ag", "Silver", "الفضة", 107.868, 11, 5, "Transition Metal", "فلز انتقالي", 1.93, "[Kr] 4d¹⁰ 5s¹", "Solid", 1, "Highest conductivity & AgNO₃ test", "أعلى توصيل كهربائي وكشف الكلوريد"),
        PeriodicElement(53, "I", "Iodine", "اليود", 126.904, 17, 5, "Halogen", "هالوجين", 2.66, "[Kr] 4d¹⁰ 5s² 5p⁵", "Solid", 7, "Starch test & thyroid hormone", "الكشف عن النشا والغدة الدرقية"),
        PeriodicElement(56, "Ba", "Barium", "الباريوم", 137.327, 2, 6, "Alkaline Earth", "فلز قلوي ترابي", 0.89, "[Xe] 6s²", "Solid", 2, "Medical BaSO₄ imaging & green flame", "الأشعة الطبية واللهب الأخضر"),
        PeriodicElement(79, "Au", "Gold", "الذهب", 196.967, 11, 6, "Transition Metal", "فلز انتقالي", 2.54, "[Xe] 4f¹⁴ 5d¹⁰ 6s¹", "Solid", 1, "Inert jewelry & microelectronics", "المجوهرات والدوائر الدقيقة"),
        PeriodicElement(82, "Pb", "Lead", "الرصاص", 207.2, 14, 6, "Post-Transition", "فلز", 2.33, "[Xe] 4f¹⁴ 5d¹⁰ 6s² 6p²", "Solid", 4, "Radiation shielding & PbI₂ test", "الوقاية الإشعاعية وراسب PbI₂")
    )

    val bySymbol: Map<String, PeriodicElement> = elements.associateBy { it.symbol }
}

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
 * Intentionally unimplemented offline because Firebase provisioning was declined by the user.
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
            titleEn = "Unit 1: Atomic Structure & Periodic Trends",
            titleAr = "الوحدة 1: البنية الذرية والتدرج الدوري",
            subtitleEn = "Protons, orbitals, valence electrons & periodic properties",
            subtitleAr = "البروتونات، المدارات، إلكترونات التكافؤ وخواص الجدول الدوري",
            summaryEn = "Unit Summary: Atoms are identified by atomic number Z (protons). Valence electrons in the outer shell govern chemical reactivity, while nuclear charge and shielding determine radius and electronegativity trends.",
            summaryAr = "ملخص الوحدة: تتحدد هوية الذرة بالعدد الذري Z (البروتونات). تتحكم إلكترونات التكافؤ في النشاط الكيميائي، بينما يحدد جذب النواة والحجب تدرج نصف القطر والسالبية الكهربائية.",
            formulaBadge = "Z = p⁺"
        ),
        UnitEntity(
            id = "unit_2",
            orderIndex = 2,
            titleEn = "Unit 2: Chemical Bonding, Geometry & Forces",
            titleAr = "الوحدة 2: الروابط الكيميائية والأشكال والقوى الجزيئية",
            subtitleEn = "Ionic lattices, covalent Lewis/VSEPR & intermolecular forces",
            subtitleAr = "الرابطة الأيونية، التساهمية، VSEPR، والروابط الفلزية والبينية",
            summaryEn = "Unit Summary: Metals transfer electrons to nonmetals forming ionic lattices, whereas nonmetals share electron pairs in covalent molecules whose 3D geometry and intermolecular forces govern physical properties.",
            summaryAr = "ملخص الوحدة: تمنح الفلزات إلكترونات للافلزات لتكوين شبكات أيونية، وتشارك اللافلزات أزواج الإلكترونات في أشكال VSEPR وقوى تجاذب بينية تحدد درجة الغليان.",
            formulaBadge = "Na⁺Cl⁻"
        ),
        UnitEntity(
            id = "unit_3",
            orderIndex = 3,
            titleEn = "Unit 3: Reactions & Stoichiometry",
            titleAr = "الوحدة 3: التفاعلات والحسابات الكيميائية",
            subtitleEn = "Balanced equations, 5 reaction types, moles & limiting reactants",
            subtitleAr = "وزن المعادلات، أنواع التفاعلات الخمسة، المول والمتفاعل المحدد",
            summaryEn = "Unit Summary: Conservation of mass requires balanced equations. Identifying the 5 reaction types predicts products, while molar mass (n = m/M) links grams to limiting-reactant yields.",
            summaryAr = "ملخص الوحدة: حفظ الكتلة يتطلب وزن المعادلات، وتصنيف التفاعلات يساعد في توقع النواتج، ويربط المول (n = m/M) الكتل بالنواتج والمتفاعل المحدد.",
            formulaBadge = "n = m/M"
        ),
        UnitEntity(
            id = "unit_4",
            orderIndex = 4,
            titleEn = "Unit 4: Acids, Bases, Solutions & Titration",
            titleAr = "الوحدة 4: الأحماض والقواعد والمحاليل والمعايرة",
            subtitleEn = "pH scale, indicators, neutralization, dilution & titration",
            subtitleAr = "مقياس pH، الكواشف، التعادل، التخفيف والمعايرة الحجمية",
            summaryEn = "Unit Summary: Acids (pH < 7) donate H⁺ and bases (pH > 7) accept H⁺. Dilution preserves solute moles (M₁V₁ = M₂V₂), while acid-base titration measures exact unknown concentration.",
            summaryAr = "ملخص الوحدة: الأحماض (pH < 7) تمنح H⁺ والقواعد (pH > 7) تستقبله. يحفظ التخفيف عدد المولات (M₁V₁ = M₂V₂)، وتحدد المعايرة التركيز المجهول بدقة.",
            formulaBadge = "M₁V₁=M₂V₂"
        ),
        UnitEntity(
            id = "unit_5",
            orderIndex = 5,
            titleEn = "Unit 5: Gases, Energy & Reaction Rates",
            titleAr = "الوحدة 5: حالات المادة والطاقة وسرعة التفاعل",
            subtitleEn = "Kinetic molecular theory, ΔH diagrams & collision catalysts",
            subtitleAr = "الحركة الجزيئية، التفاعلات الطاردة والماصة، ونظرية التصادم",
            summaryEn = "Unit Summary: Particle kinetic energy rises with Kelvin temperature. Reactions either release (ΔH < 0) or absorb (ΔH > 0) energy over activation barrier Ea, which catalysts lower.",
            summaryAr = "ملخص الوحدة: ترتفع الطاقة الحركية للجسيمات طردياً مع حرارة كلفن، وتطلق التفاعلات أو تمتص حرارة عبر حاجز طاقة التنشيط الذي يخفضه الحفاز.",
            formulaBadge = "ΔH & Ea"
        )
    )

    val initialLessons: List<LessonEntity> = ChemSeedDataCatalog.lessons
    val initialLessonPlans: List<LessonPlanEntity> = ChemSeedDataCatalog.lessonPlans
    val initialQuizQuestions: List<QuizQuestionEntity> = ChemSeedDataCatalog.quizQuestions
    val initialLabReport: LabReportEntity = ChemSeedDataCatalog.labReport
    val initialVirtualLabs: List<VirtualLabProgressEntity> = ChemSeedDataCatalog.virtualLabs
    val initialStudents: List<StudentProfileEntity> = ChemSeedDataCatalog.students
    val initialClasses: List<TeacherClassEntity> = ChemSeedDataCatalog.classes
    val initialAssignments: List<TeacherAssignmentEntity> = ChemSeedDataCatalog.assignments
    val initialChatMessages: List<LocalChatMessageEntity> = ChemSeedDataCatalog.chatMessages
}
