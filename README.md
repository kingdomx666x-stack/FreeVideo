# Free Video — Android starter

مشروع Android منظم وجاهز للبناء عبر GitHub Actions.

## الموجود في هذه النسخة
- اختيار صورة من معرض الهاتف ومعاينتها.
- إدخال وصف نصي للمشهد.
- سير عمل GitHub Actions لبناء APK ورفعه كـ Artifact.

## ما لم يُنفذ بعد
زر إنشاء الفيديو لا يولّد فيديو حقيقياً بعد. يحتاج ذلك إلى مزوّد توليد فيديو يتيح API وخادم وسيط يحفظ مفتاح API بأمان. لا تضع مفتاح API داخل التطبيق أو مستودع GitHub. لا توجد خدمة مجانية بلا حدود مضمونة.

## خطوات البناء من الهاتف
1. ارفع **محتويات هذا المجلد** إلى جذر مستودع GitHub، وليس ZIP فقط أو المجلد الخارجي.
2. يجب أن ترى في جذر Code الملفات `settings.gradle.kts` و`build.gradle.kts` ومجلد `app` ومجلد `.github`.
3. افتح Actions ثم Build Free Video APK ثم Run workflow.
4. بعد نجاح البناء، افتح التشغيل وانزل إلى Artifacts.
5. نزّل FreeVideo-debug-apk واستخرج app-debug.apk وثبّته على Android.

## بيئة البناء
JDK 17، Gradle 8.9، Android Gradle Plugin 8.7.3، Kotlin 2.0.21، compileSdk 35.
