# MORJAR DFRoot 4.8 — Diagnostic Edition

نسخة تشخيصية فقط. لا تنفذ Root، ولا تستغل ثغرات، ولا تفتح Bootloader، ولا تعدّل ملفات النظام.

## فتح المشروع
1. فك ضغط الملف.
2. افتح مجلد `MORJAR_DFRoot_4_8` في Android Studio.
3. انتظر Gradle Sync.
4. ابنِ التطبيق من Build > Build APK(s).

## ملاحظات
- يتطلب Android SDK 35 وJDK 17 المتوافق مع Android Gradle Plugin.
- التطبيق يقرأ معلومات عامة باستخدام `getprop` و`uname`.
- لا يتضمن أي شيفرة من DFRoot الأصلي أو آلية تصعيد صلاحيات.
