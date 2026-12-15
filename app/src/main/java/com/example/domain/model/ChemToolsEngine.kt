package com.example.domain.model

import kotlin.math.log10
import kotlin.math.pow

data class ElementMassContribution(
    val symbol: String,
    val count: Int,
    val atomicMass: Double,
    val totalMass: Double
)

data class MolarMassResult(
    val formula: String,
    val totalMolarMass: Double,
    val contributions: List<ElementMassContribution>,
    val errorEn: String? = null,
    val errorAr: String? = null
) {
    val isValid: Boolean get() = errorEn == null && totalMolarMass > 0.0
}

data class PhCalculationResult(
    val pH: Double,
    val pOH: Double,
    val hPlusM: Double,
    val ohMinusM: Double,
    val categoryEn: String,
    val categoryAr: String
)

data class StoichiometryConversionResult(
    val molarMass: Double,
    val moles: Double,
    val massGrams: Double,
    val particlesCount: Double,
    val gasVolumeStpLiters: Double
)

object ChemToolsEngine {
    private val atomicWeights = PeriodicCatalog.elements.associate { it.symbol to it.atomicMass } + mapOf(
        "F" to 18.998,
        "S" to 32.06,
        "P" to 30.974,
        "K" to 39.098,
        "Hg" to 200.59,
        "Sn" to 118.71,
        "Sr" to 87.62,
        "Al" to 26.982
    )

    fun normalizeSubscripts(raw: String): String {
        val sb = StringBuilder(raw.length)
        for (c in raw) {
            when (c) {
                '₀' -> sb.append('0')
                '₁' -> sb.append('1')
                '₂' -> sb.append('2')
                '₃' -> sb.append('3')
                '₄' -> sb.append('4')
                '₅' -> sb.append('5')
                '₆' -> sb.append('6')
                '₇' -> sb.append('7')
                '₈' -> sb.append('8')
                '₉' -> sb.append('9')
                else -> sb.append(c)
            }
        }
        return sb.toString()
    }

    /**
     * Parses formulas including parentheses and hydrates, e.g.:
     * H2O, H2SO4, Ca(OH)2, (NH4)2SO4, MgCl2·6H2O, CuSO4.5H2O
     */
    fun calculateMolarMass(rawFormula: String): MolarMassResult {
        val cleaned = normalizeSubscripts(rawFormula).trim().replace(" ", "")
        if (cleaned.isEmpty()) {
            return MolarMassResult(
                rawFormula, 0.0, emptyList(),
                "Enter a chemical formula such as H2SO4 or Ca(OH)2.",
                "أدخل صيغة كيميائية مثل H2SO4 أو Ca(OH)2."
            )
        }

        val hydrateParts = cleaned.split('·', '.', '*')
        val totalCounts = linkedMapOf<String, Int>()

        for (part in hydrateParts) {
            if (part.isEmpty()) continue
            var idx = 0
            var multiplier = 0
            while (idx < part.length && part[idx].isDigit()) {
                multiplier = multiplier * 10 + (part[idx] - '0')
                idx++
            }
            val effectiveMult = if (multiplier > 0) multiplier else 1
            val subFormula = part.substring(idx)
            val parsed = parseSegment(subFormula)
            if (parsed == null) {
                return MolarMassResult(
                    rawFormula, 0.0, emptyList(),
                    "Unrecognized symbol or syntax in \"$rawFormula\". Check element capitalization (e.g. NaCl, Ca(OH)2).",
                    "رمز عنصر غير معروف أو صيغة غير صالحة في \"$rawFormula\". تأكد من الحروف الكبيرة مثل NaCl و Ca(OH)2."
                )
            }
            parsed.forEach { (sym, count) ->
                totalCounts[sym] = (totalCounts[sym] ?: 0) + (count * effectiveMult)
            }
        }

        if (totalCounts.isEmpty()) {
            return MolarMassResult(
                rawFormula, 0.0, emptyList(),
                "Could not parse elements from \"$rawFormula\".",
                "تعذر قراءة العناصر من الصيغة \"$rawFormula\"."
            )
        }

        val contributions = totalCounts.map { (sym, cnt) ->
            val mass = atomicWeights[sym] ?: 0.0
            ElementMassContribution(sym, cnt, mass, mass * cnt)
        }
        val total = contributions.sumOf { it.totalMass }
        return MolarMassResult(cleaned, total, contributions)
    }

    private fun parseSegment(formula: String): Map<String, Int>? {
        val stack = ArrayDeque<MutableMap<String, Int>>()
        stack.addLast(linkedMapOf())
        var i = 0
        while (i < formula.length) {
            when (val ch = formula[i]) {
                '(' -> {
                    stack.addLast(linkedMapOf())
                    i++
                }
                ')' -> {
                    if (stack.size < 2) return null
                    val top = stack.removeLast()
                    i++
                    var count = 0
                    while (i < formula.length && formula[i].isDigit()) {
                        count = count * 10 + (formula[i] - '0')
                        i++
                    }
                    val mult = if (count > 0) count else 1
                    val parent = stack.last()
                    top.forEach { (sym, c) ->
                        parent[sym] = (parent[sym] ?: 0) + (c * mult)
                    }
                }
                in 'A'..'Z' -> {
                    val start = i
                    i++
                    if (i < formula.length && formula[i] in 'a'..'z') {
                        i++
                    }
                    val sym = formula.substring(start, i)
                    if (sym !in atomicWeights) return null
                    var count = 0
                    while (i < formula.length && formula[i].isDigit()) {
                        count = count * 10 + (formula[i] - '0')
                        i++
                    }
                    val mult = if (count > 0) count else 1
                    val cur = stack.last()
                    cur[sym] = (cur[sym] ?: 0) + mult
                }
                else -> return null
            }
        }
        return if (stack.size == 1) stack.last() else null
    }

    fun calculateDilutionVolumeOrMolarity(m1: Double, v1Ml: Double, v2Ml: Double): Double? {
        if (m1 <= 0 || v1Ml <= 0 || v2Ml <= 0) return null
        return (m1 * v1Ml) / v2Ml
    }

    fun calculateMolarity(moles: Double, volumeMl: Double): Double? {
        if (moles < 0 || volumeMl <= 0) return null
        return moles / (volumeMl / 1000.0)
    }

    fun calculatePhFromConcentration(hPlusM: Double): PhCalculationResult {
        val safeH = hPlusM.coerceIn(1e-14, 1.0)
        val pH = (-log10(safeH)).coerceIn(0.0, 14.0)
        val pOH = (14.0 - pH).coerceIn(0.0, 14.0)
        val ohM = 10.0.pow(-pOH)
        return classifyPh(pH, pOH, safeH, ohM)
    }

    fun calculateFromPh(phInput: Double): PhCalculationResult {
        val pH = phInput.coerceIn(0.0, 14.0)
        val pOH = (14.0 - pH).coerceIn(0.0, 14.0)
        val hM = 10.0.pow(-pH)
        val ohM = 10.0.pow(-pOH)
        return classifyPh(pH, pOH, hM, ohM)
    }

    private fun classifyPh(pH: Double, pOH: Double, hM: Double, ohM: Double): PhCalculationResult {
        val (en, ar) = when {
            pH < 6.8 -> "Acidic Solution (pH < 7)" to "محلول حمضي (pH < 7)"
            pH <= 7.2 -> "Neutral Solution (pH ≈ 7)" to "محلول متعادل (pH ≈ 7)"
            else -> "Basic / Alkaline Solution (pH > 7)" to "محلول قاعدي (pH > 7)"
        }
        return PhCalculationResult(pH, pOH, hM, ohM, en, ar)
    }

    fun convertStoichiometryFromMass(formula: String, massGrams: Double): StoichiometryConversionResult? {
        val mm = calculateMolarMass(formula)
        if (!mm.isValid || massGrams < 0) return null
        val moles = massGrams / mm.totalMolarMass
        return StoichiometryConversionResult(
            molarMass = mm.totalMolarMass,
            moles = moles,
            massGrams = massGrams,
            particlesCount = moles * 6.022e23,
            gasVolumeStpLiters = moles * 22.4
        )
    }

    fun convertStoichiometryFromMoles(formula: String, moles: Double): StoichiometryConversionResult? {
        val mm = calculateMolarMass(formula)
        if (!mm.isValid || moles < 0) return null
        return StoichiometryConversionResult(
            molarMass = mm.totalMolarMass,
            moles = moles,
            massGrams = moles * mm.totalMolarMass,
            particlesCount = moles * 6.022e23,
            gasVolumeStpLiters = moles * 22.4
        )
    }
}
