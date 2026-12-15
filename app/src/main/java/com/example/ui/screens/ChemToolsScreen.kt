package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.domain.model.ChemToolsEngine
import com.example.domain.model.PeriodicCatalog
import com.example.domain.model.PeriodicElement
import com.example.ui.theme.ChemAmber
import com.example.ui.theme.ChemEmerald
import com.example.ui.theme.JetBrainsMonoFamily
import java.util.Locale

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ChemToolsScreen(isArabic: Boolean) {
    var activeTab by remember { mutableIntStateOf(0) }
    val tabs = listOf(
        if (isArabic) "الجدول الدوري" else "Periodic Table",
        if (isArabic) "الكتلة المولية" else "Molar Mass",
        if (isArabic) "التخفيف و pH" else "Molarity & pH",
        if (isArabic) "محول الحسابات" else "Stoichiometry"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(
            text = if (isArabic) "أدوات وحاسبات الكيمياء التفاعلية" else "Interactive Chemistry Tools & Calculators",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )

        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            tabs.forEachIndexed { idx, label ->
                FilterChip(
                    selected = activeTab == idx,
                    onClick = { activeTab = idx },
                    label = { Text(label) },
                    leadingIcon = {
                        Icon(
                            when (idx) {
                                0 -> Icons.Default.GridView
                                1 -> Icons.Default.Calculate
                                2 -> Icons.Default.WaterDrop
                                else -> Icons.Default.Science
                            },
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                    },
                    modifier = Modifier.testTag("tools_tab_$idx")
                )
            }
        }

        when (activeTab) {
            0 -> PeriodicTableToolTab(isArabic)
            1 -> MolarMassCalculatorTab(isArabic)
            2 -> MolarityAndPhCalculatorTab(isArabic)
            else -> StoichiometryConverterTab(isArabic)
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun PeriodicTableToolTab(isArabic: Boolean) {
    var search by remember { mutableStateOf("") }
    var selectedElement by remember { mutableStateOf<PeriodicElement>(PeriodicCatalog.elements[5]) } // Carbon default

    OutlinedTextField(
        value = search,
        onValueChange = { search = it },
        label = { Text(if (isArabic) "ابحث بالرمز أو الاسم أو العدد الذري" else "Filter by symbol, name, or atomic number") },
        modifier = Modifier.fillMaxWidth()
    )

    val filtered = remember(search) {
        val q = search.trim()
        if (q.isEmpty()) PeriodicCatalog.elements
        else PeriodicCatalog.elements.filter {
            it.symbol.contains(q, true) || it.nameEn.contains(q, true) ||
                it.nameAr.contains(q, true) || it.atomicNumber.toString() == q
        }
    }

    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "${selectedElement.atomicNumber}  ${selectedElement.symbol} — ${if (isArabic) selectedElement.nameAr else selectedElement.nameEn}",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                Surface(color = MaterialTheme.colorScheme.primary, shape = MaterialTheme.shapes.small) {
                    Text(
                        String.format(Locale.US, "%.2f u", selectedElement.atomicMass),
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onPrimary,
                        fontFamily = JetBrainsMonoFamily,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }
            Text(
                "${if (isArabic) selectedElement.categoryAr else selectedElement.categoryEn}  •  Group ${selectedElement.group}, Period ${selectedElement.period}  •  Valence: ${selectedElement.valence} e⁻",
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                "Config: ${selectedElement.config}  •  EN: ${selectedElement.electronegativity ?: "—"}  •  25°C: ${selectedElement.stateAt25C}",
                style = MaterialTheme.typography.labelLarge,
                fontFamily = JetBrainsMonoFamily,
                color = MaterialTheme.colorScheme.secondary
            )
            Text(
                text = if (isArabic) "الاستخدامات: ${selectedElement.usesAr}" else "Real-life uses: ${selectedElement.usesEn}",
                style = MaterialTheme.typography.bodySmall
            )
        }
    }

    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        filtered.forEach { el ->
            val selected = el.atomicNumber == selectedElement.atomicNumber
            val tint = when {
                el.categoryEn.contains("Noble") -> Color(0xFF7C3AED)
                el.categoryEn.contains("Alkali") -> Color(0xFFDC2626)
                el.categoryEn.contains("Halogen") -> Color(0xFFD97706)
                el.categoryEn.contains("Nonmetal") -> Color(0xFF059669)
                else -> Color(0xFF0284C7)
            }
            Box(
                modifier = Modifier
                    .size(width = 72.dp, height = 68.dp)
                    .clip(MaterialTheme.shapes.small)
                    .background(if (selected) tint.copy(alpha = 0.25f) else MaterialTheme.colorScheme.surface)
                    .border(if (selected) 2.dp else 1.dp, tint.copy(alpha = 0.7f), MaterialTheme.shapes.small)
                    .clickable { selectedElement = el }
                    .padding(6.dp)
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                    Text("${el.atomicNumber}", style = MaterialTheme.typography.labelSmall, fontFamily = JetBrainsMonoFamily)
                    Text(el.symbol, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = tint)
                    Text(String.format(Locale.US, "%.1f", el.atomicMass), style = MaterialTheme.typography.labelSmall)
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun MolarMassCalculatorTab(isArabic: Boolean) {
    var formula by remember { mutableStateOf("Ca(OH)2") }
    val presets = listOf("H2O", "CO2", "NaHCO3", "H2SO4", "Ca(OH)2", "(NH4)2SO4", "CuSO4·5H2O")
    val result = remember(formula) { ChemToolsEngine.calculateMolarMass(formula) }

    OutlinedTextField(
        value = formula,
        onValueChange = { formula = it },
        label = { Text(if (isArabic) "أدخل الصيغة الكيميائية (يدعم الأقواس والأملاح المائية)" else "Enter Formula (supports parentheses & hydrates)") },
        modifier = Modifier.fillMaxWidth().testTag("molar_mass_input")
    )

    FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        presets.forEach { sample ->
            FilterChip(
                selected = formula == sample,
                onClick = { formula = sample },
                label = { Text(sample, fontFamily = JetBrainsMonoFamily) }
            )
        }
    }

    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            if (result.isValid) {
                Text(
                    text = String.format(Locale.US, "M(%s) = %.3f g/mol", result.formula, result.totalMolarMass),
                    style = MaterialTheme.typography.headlineSmall,
                    fontFamily = JetBrainsMonoFamily,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                HorizontalDivider()
                result.contributions.forEach { c ->
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("${c.symbol} × ${c.count}", fontFamily = JetBrainsMonoFamily, fontWeight = FontWeight.Bold)
                        Text("${String.format(Locale.US, "%.3f", c.atomicMass)} × ${c.count} = ${String.format(Locale.US, "%.3f", c.totalMass)} g", fontFamily = JetBrainsMonoFamily)
                    }
                }
            } else {
                Text(
                    text = if (isArabic) result.errorAr ?: "" else result.errorEn ?: "",
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}

@Composable
private fun MolarityAndPhCalculatorTab(isArabic: Boolean) {
    var m1Str by remember { mutableStateOf("2.0") }
    var v1Str by remember { mutableStateOf("25.0") }
    var v2Str by remember { mutableStateOf("100.0") }
    var phStr by remember { mutableStateOf("3.0") }

    val m2 = ChemToolsEngine.calculateDilutionVolumeOrMolarity(
        m1Str.toDoubleOrNull() ?: 0.0,
        v1Str.toDoubleOrNull() ?: 0.0,
        v2Str.toDoubleOrNull() ?: 0.0
    )
    val phResult = ChemToolsEngine.calculateFromPh(phStr.toDoubleOrNull() ?: 7.0)

    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(if (isArabic) "حاسبة التخفيف M₁V₁ = M₂V₂" else "Dilution Calculator: M₁V₁ = M₂V₂", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(value = m1Str, onValueChange = { m1Str = it }, label = { Text("M₁ (M)") }, modifier = Modifier.weight(1f))
                OutlinedTextField(value = v1Str, onValueChange = { v1Str = it }, label = { Text("V₁ (mL)") }, modifier = Modifier.weight(1f))
                OutlinedTextField(value = v2Str, onValueChange = { v2Str = it }, label = { Text("V₂ (mL)") }, modifier = Modifier.weight(1f))
            }
            Text(
                text = if (m2 != null) String.format(Locale.US, "Final M₂ = %.4f mol/L", m2) else if (isArabic) "أدخل قيماً موجبة" else "Enter positive numbers",
                style = MaterialTheme.typography.titleMedium,
                fontFamily = JetBrainsMonoFamily,
                fontWeight = FontWeight.Bold,
                color = ChemEmerald
            )
        }
    }

    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(if (isArabic) "حاسبة pH و pOH و [H⁺]" else "pH / pOH & [H⁺] Analyzer", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            OutlinedTextField(
                value = phStr,
                onValueChange = { phStr = it },
                label = { Text("pH (0.0 – 14.0)") },
                modifier = Modifier.fillMaxWidth()
            )
            Text(if (isArabic) phResult.categoryAr else phResult.categoryEn, fontWeight = FontWeight.Bold, color = ChemAmber)
            Text("pOH = ${String.format(Locale.US, "%.2f", phResult.pOH)}", fontFamily = JetBrainsMonoFamily)
            Text("[H⁺] = ${String.format(Locale.US, "%.2e", phResult.hPlusM)} M", fontFamily = JetBrainsMonoFamily)
            Text("[OH⁻] = ${String.format(Locale.US, "%.2e", phResult.ohMinusM)} M", fontFamily = JetBrainsMonoFamily)
        }
    }
}

@Composable
private fun StoichiometryConverterTab(isArabic: Boolean) {
    var formula by remember { mutableStateOf("NaHCO3") }
    var massStr by remember { mutableStateOf("42.0") }
    val conv = ChemToolsEngine.convertStoichiometryFromMass(formula, massStr.toDoubleOrNull() ?: -1.0)

    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(
                if (isArabic) "محول الكتلة ↔ المولات ↔ الجسيمات ↔ حجم الغاز STP"
                else "Mass ↔ Moles ↔ Particles ↔ Gas STP Converter",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(value = formula, onValueChange = { formula = it }, label = { Text("Formula") }, modifier = Modifier.weight(1f))
                OutlinedTextField(value = massStr, onValueChange = { massStr = it }, label = { Text("Mass (g)") }, modifier = Modifier.weight(1f))
            }
            if (conv != null) {
                Surface(color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f), shape = MaterialTheme.shapes.small) {
                    Column(modifier = Modifier.fillMaxWidth().padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("Molar Mass (M): ${String.format(Locale.US, "%.2f", conv.molarMass)} g/mol", fontFamily = JetBrainsMonoFamily)
                        Text("Moles (n = m/M): ${String.format(Locale.US, "%.4f", conv.moles)} mol", fontFamily = JetBrainsMonoFamily, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                        Text("Particles (N): ${String.format(Locale.US, "%.3e", conv.particlesCount)}", fontFamily = JetBrainsMonoFamily)
                        Text("Gas Volume @ STP (22.4 L/mol): ${String.format(Locale.US, "%.2f", conv.gasVolumeStpLiters)} L", fontFamily = JetBrainsMonoFamily)
                    }
                }
            } else {
                Text(if (isArabic) "تحقق من الصيغة والكتلة الموجبة" else "Check formula & positive mass", color = MaterialTheme.colorScheme.error)
            }
        }
    }
}
