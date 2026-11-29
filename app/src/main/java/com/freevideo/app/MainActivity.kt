package com.freevideo.app

import android.os.Bundle
import android.graphics.Color
import android.net.Uri
import android.view.Gravity
import android.view.ViewGroup
import android.widget.*
import androidx.activity.ComponentActivity
import androidx.activity.result.contract.ActivityResultContracts

class MainActivity : ComponentActivity() {
    private lateinit var preview: ImageView
    private lateinit var prompt: EditText
    private lateinit var status: TextView
    private var imageUri: Uri? = null

    private val pickImage = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        if (uri != null) {
            imageUri = uri
            preview.setImageURI(uri)
            status.text = "تم اختيار الصورة. اكتب وصف الحركة المطلوبة."
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(24), dp(20), dp(24))
            setBackgroundColor(Color.rgb(247, 248, 252))
        }
        page.addView(TextView(this).apply {
            text = "Free Video"; textSize = 30f; gravity = Gravity.CENTER
            setTextColor(Color.rgb(38, 55, 92))
        }, params())
        page.addView(TextView(this).apply {
            text = "حوّل فكرتك إلى فيديو"; textSize = 17f; gravity = Gravity.CENTER
            setPadding(0, dp(8), 0, dp(18))
        }, params())
        page.addView(Button(this).apply {
            text = "اختيار صورة من المعرض"
            setOnClickListener { pickImage.launch("image/*") }
        }, params())
        preview = ImageView(this).apply {
            contentDescription = "معاينة الصورة المختارة"
            scaleType = ImageView.ScaleType.CENTER_CROP
            setBackgroundColor(Color.rgb(225, 229, 238))
        }
        page.addView(preview, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, dp(200)
        ).apply { topMargin = dp(12); bottomMargin = dp(14) })
        prompt = EditText(this).apply {
            hint = "اكتب وصف الفيديو والحركة المطلوبة..."
            minLines = 3; gravity = Gravity.TOP; textSize = 16f
            setPadding(dp(12), dp(12), dp(12), dp(12))
            setBackgroundColor(Color.WHITE)
        }
        page.addView(prompt, params())
        page.addView(Button(this).apply {
            text = "إنشاء الفيديو"
            setOnClickListener {
                status.text = when {
                    imageUri == null -> "اختر صورة أولاً."
                    prompt.text.toString().trim().isEmpty() -> "اكتب وصف الفيديو أولاً."
                    else -> "تم تجهيز الصورة والوصف. التوليد الفعلي يحتاج ربط مزوّد فيديو عبر خادم آمن ومفتاح API."
                }
            }
        }, LinearLayout.LayoutParams(-1, -2).apply { topMargin = dp(14) })
        status = TextView(this).apply {
            text = "ابدأ باختيار صورة من معرض الهاتف."
            textSize = 14f; setTextColor(Color.rgb(60, 70, 90))
            setPadding(0, dp(14), 0, dp(8))
        }
        page.addView(status, params())
        page.addView(TextView(this).apply {
            text = "نسخة أولية قابلة للتثبيت: اختيار الصورة ومعاينتها وإدخال الوصف جاهزة. التوليد الحقيقي يحتاج خدمة خارجية؛ لا توجد خدمة مجانية بلا حدود مضمونة."
            textSize = 12f; setTextColor(Color.DKGRAY); setPadding(0, dp(10), 0, 0)
        }, params())
        setContentView(ScrollView(this).apply { addView(page) })
    }

    private fun params() = LinearLayout.LayoutParams(-1, -2)
    private fun dp(v: Int) = (v * resources.displayMetrics.density).toInt()
}
