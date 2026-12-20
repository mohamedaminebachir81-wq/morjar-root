package com.morjar.dfrootdiagnostic

import android.app.Activity
import android.os.Build
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

class MainActivity : Activity() {
    private lateinit var report: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.rgb(18, 18, 18)
        window.navigationBarColor = Color.BLACK

        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(28, 36, 28, 28)
            setBackgroundColor(Color.rgb(18, 18, 18))
        }

        fun text(value: String, size: Float, color: Int, bold: Boolean = false): TextView =
            TextView(this).apply {
                this.text = value
                textSize = size
                setTextColor(color)
                if (bold) setTypeface(null, android.graphics.Typeface.BOLD)
                setPadding(0, 8, 0, 8)
            }

        page.addView(text("MORJAR", 27f, Color.WHITE, true))
        page.addView(text("DFRoot 4.8", 30f, Color.rgb(255, 55, 55), true))
        page.addView(text("أداة تشخيص توافق Android — لا تنفّذ Root ولا تعدّل النظام", 14f, Color.LTGRAY))

        val scan = Button(this).apply {
            text = "بدء فحص الجهاز"
            setTextColor(Color.WHITE)
            setBackgroundColor(Color.rgb(190, 25, 35))
            setOnClickListener { runDiagnostics() }
        }
        page.addView(scan)

        report = text("اضغط «بدء فحص الجهاز» لعرض تقرير التوافق.", 14f, Color.WHITE)
        page.addView(report)

        val scroll = ScrollView(this).apply { addView(page) }
        setContentView(scroll)
    }

    private fun prop(name: String): String {
        return try {
            val process = Runtime.getRuntime().exec(arrayOf("/system/bin/getprop", name))
            process.inputStream.bufferedReader().use { it.readText().trim() }
        } catch (_: Exception) { "غير متاح" }
    }

    private fun runDiagnostics() {
        val kernel = try {
            Runtime.getRuntime().exec(arrayOf("/system/bin/uname", "-r"))
                .inputStream.bufferedReader().use { it.readText().trim() }
        } catch (_: Exception) { "غير متاح" }

        val abi = Build.SUPPORTED_ABIS.joinToString()
        val patch = prop("ro.build.version.security_patch")
        val fingerprint = prop("ro.build.fingerprint")
        val sdk = Build.VERSION.SDK_INT

        val result = buildString {
            appendLine("تقرير MORJAR DFRoot 4.8")
            appendLine("-------------------------")
            appendLine("الشركة/الجهاز: ${Build.MANUFACTURER} ${Build.MODEL}")
            appendLine("Android: ${Build.VERSION.RELEASE} (API $sdk)")
            appendLine("ABI: $abi")
            appendLine("Kernel: $kernel")
            appendLine("Security patch: $patch")
            appendLine("Build fingerprint: $fingerprint")
            appendLine()
            appendLine("تحليل أولي:")
            appendLine(if (abi.contains("arm64")) "✓ بيئة ARM64 مكتشفة" else "⚠ لم يتم تأكيد ARM64")
            appendLine(if (sdk >= 34) "✓ Android 14 أو أحدث" else "⚠ إصدار Android أقدم من 14")
            appendLine("! هذا التقرير لا يثبت قابلية Root أو دعم DFRoot.")
            appendLine("! لم يتم فتح Bootloader أو تعديل ملفات النظام.")
        }
        report.text = result
    }
}
