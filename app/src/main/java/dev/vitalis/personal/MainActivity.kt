package dev.vitalis.personal

import android.content.Intent
import android.os.Bundle
import android.os.Build
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.health.connect.client.HealthConnectClient
import androidx.health.connect.client.PermissionController
import androidx.health.connect.client.permission.HealthPermission
import androidx.health.connect.client.records.*
import androidx.health.connect.client.records.Record
import androidx.health.connect.client.request.ReadRecordsRequest
import androidx.health.connect.client.time.TimeRangeFilter
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.*
import java.time.*
import java.time.format.DateTimeFormatter
import kotlin.reflect.KClass

private val teal = Color(0xff00695c)
private val navy = Color(0xff102e43)
private val paper = Color(0xffeff5f4)
private val clock = DateTimeFormatter.ofPattern("dd/MM HH:mm").withZone(ZoneId.systemDefault())
private val types = linkedMapOf(
    "Pressão arterial" to BloodPressureRecord::class,
    "Sono" to SleepSessionRecord::class,
    "Frequência cardíaca" to HeartRateRecord::class,
    "Passos" to StepsRecord::class
)
private data class Panel(val detail: String, val granted: Boolean = false)
private fun stamp(r: Record): Instant = when (r) {
    is BloodPressureRecord -> r.time
    is SleepSessionRecord -> r.endTime
    is HeartRateRecord -> r.endTime
    is StepsRecord -> r.endTime
    else -> error("Tipo desconhecido")
}

private suspend fun <T : Record> readSource(client: HealthConnectClient, type: KClass<T>, now: Instant): String {
    val stats = Counts()
    var token: String? = null
    do {
        currentCoroutineContext().ensureActive()
        val page = client.readRecords(ReadRecordsRequest(
            recordType = type,
            timeRangeFilter = TimeRangeFilter.between(now.minus(Duration.ofDays(7)), now),
            pageToken = token
        ))
        for (record in page.records) {
            stats.add(record.metadata.dataOrigin.packageName, stamp(record))
        }
        token = page.pageToken
    } while (token != null)
    if (stats.byApp.isEmpty()) return "Autorizado · sem registros neste período"
    return stats.byApp.entries.joinToString("\n\n") { (app, row) ->
        val label = if (app == "com.sec.android.app.shealth") "Samsung Health" else app
        "$label\n${row.count} registro(s) · último em ${clock.format(row.latest)}"
    }
}

class MainActivity : ComponentActivity() {
    private var panels by mutableStateOf<Map<String, Panel>>(emptyMap())
    private var captureAllowed by mutableStateOf(false)
    private var captureTimer: Job? = null

    private fun protectScreen() {
        window.addFlags(WindowManager.LayoutParams.FLAG_SECURE)
        captureAllowed = false
    }

    private fun toggleScreenshots() {
        captureTimer?.cancel()
        if (captureAllowed) {
            protectScreen()
            return
        }
        window.clearFlags(WindowManager.LayoutParams.FLAG_SECURE)
        captureAllowed = true
        captureTimer = lifecycleScope.launch {
            delay(60_000L)
            protectScreen()
        }
    }

    private var status by mutableStateOf("Verificando fontes…")
    private var work: Job? = null
    private val ask = registerForActivityResult(PermissionController.createRequestPermissionResultContract()) {
        refresh()
    }
    override fun onCreate(state: Bundle?) {
        super.onCreate(state)
        enableEdgeToEdge()
        window.addFlags(WindowManager.LayoutParams.FLAG_SECURE)
        setContent {
            MaterialTheme(colorScheme = lightColorScheme(primary = teal, background = paper)) {
                Surface(color = paper, modifier = Modifier.fillMaxSize()) {
                    Column(Modifier.safeDrawingPadding().verticalScroll(rememberScrollState()).padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text("VITALIS    /    0.2.0-A", color = teal, fontWeight = FontWeight.Bold)
                        Text("Minhas fontes", style = MaterialTheme.typography.headlineLarge, color = navy)
                        Text("${Build.MODEL} · Android ${Build.VERSION.RELEASE}", color = navy)
                        Card(colors = CardDefaults.cardColors(containerColor = navy, contentColor = Color.White)) {
                            Column(Modifier.fillMaxWidth().padding(18.dp)) {
                                Text("Últimos 7 dias", style = MaterialTheme.typography.titleLarge)
                                Text(status, modifier = Modifier.padding(vertical = 8.dp))
                                FilledTonalButton(onClick = { refresh() }) { Text("Atualizar") }
                            }
                        }
                        OutlinedButton(onClick = { toggleScreenshots() }) {
                            Text(if (captureAllowed) "Bloquear capturas agora" else "Permitir print por 60 segundos")
                        }
                        if (captureAllowed) {
                            Text("Captura e transmissão de tela liberadas até sair ou completar 60 segundos. Confira os dados antes de compartilhar.", color = Color(0xff8c4100))
                        }
                        Text("Contamos registros por aplicativo. Um registro pode incluir vários passos ou batimentos. A origem não identifica necessariamente o relógio.", color = navy)
                        for ((name, type) in types) {
                            val panel = panels[name]
                            Card(colors = CardDefaults.cardColors(containerColor = Color.White, contentColor = navy)) {
                                Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Text(name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                    Text(panel?.detail ?: "Aguardando leitura")
                                    if (panel != null && !panel.granted) {
                                        Button(onClick = {
                                            try { ask.launch(setOf(HealthPermission.getReadPermission(type))) }
                                            catch (_: Exception) { status = "Abra as permissões no Health Connect." }
                                        }) { Text("Permitir leitura de " + name.lowercase()) }
                                    }
                                }
                            }
                        }
                        OutlinedButton(onClick = {
                            try { startActivity(Intent(HealthConnectClient.ACTION_HEALTH_CONNECT_SETTINGS)) }
                            catch (_: Exception) { status = "Procure Health Connect nas configurações do Android." }
                        }) { Text("Gerenciar permissões") }
                        TextButton(onClick = { startActivity(Intent(this@MainActivity, PrivacyActivity::class.java)) }) {
                            Text("Como seus dados são usados")
                        }
                    }
                }
            }
        }
    }
    override fun onResume() { super.onResume(); refresh() }
    override fun onPause() {
        captureTimer?.cancel()
        protectScreen()
        work?.cancel()
        panels = emptyMap()
        super.onPause()
    }
    private fun refresh() {
        work?.cancel()
        panels = emptyMap()
        status = "Verificando Health Connect…"
        work = lifecycleScope.launch {
            try {
                if (HealthConnectClient.getSdkStatus(this@MainActivity) != HealthConnectClient.SDK_AVAILABLE) {
                    status = "Health Connect indisponível. Confira as atualizações do Android."
                    return@launch
                }
                val client = HealthConnectClient.getOrCreate(this@MainActivity)
                val allowed = client.permissionController.getGrantedPermissions()
                val now = Instant.now()
                for ((name, type) in types) {
                    ensureActive()
                    val item = if (HealthPermission.getReadPermission(type) !in allowed) Panel("Sem permissão")
                    else try {
                        Panel(withContext(Dispatchers.IO) { readSource(client, type, now) }, true)
                    } catch (e: CancellationException) { throw e }
                    catch (_: SecurityException) { Panel("Acesso revogado") }
                    catch (_: Exception) { Panel("Falha na leitura. Tente atualizar.", true) }
                    ensureActive()
                    panels = panels + (name to item)
                }
                status = "Consulta em " + clock.format(now) + " · Health Connect"
            } catch (e: CancellationException) { throw e }
            catch (_: Exception) { status = "Falha ao acessar o Health Connect. Verifique as permissões." }
        }
    }
}

class PrivacyActivity : ComponentActivity() {
    override fun onCreate(state: Bundle?) {
        super.onCreate(state)
        setContent {
            MaterialTheme {
                Column(Modifier.safeDrawingPadding().verticalScroll(rememberScrollState()).padding(24.dp)) {
                    Text("Privacidade", style = MaterialTheme.typography.headlineMedium)
                    Text("O VITALIS lê apenas as categorias autorizadas de pressão, sono, frequência cardíaca e passos dos últimos sete dias para mostrar origem, quantidade e horário. Nesta versão, os resultados ficam em memória durante a consulta. Não há envio, gravação no Health Connect ou compartilhamento. Revogue o acesso nas configurações do Health Connect. O painel não realiza diagnósticos.", Modifier.padding(vertical = 20.dp))
                    Button(onClick = { finish() }) { Text("Voltar") }
                }
            }
        }
    }
}
