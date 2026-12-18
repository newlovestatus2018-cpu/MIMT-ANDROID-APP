MIMT FACULTY PORTAL — ANDROID APP PROJECT

App name: MIMT Faculty Portal
Package/applicationId: in.mimt.facultyportal
Portal URL: https://newlovestatus2018-cpu.github.io/MIMT-FACULTY-PORTAL2026-27/

इस Android app में आपकी मौजूदा Faculty Portal वेबसाइट WebView के माध्यम से खुलेगी।
Login, Admin/Faculty dashboard और Supabase डेटा वेबसाइट से ही उपयोग होंगे; ऐप कोई नया डेटाबेस नहीं बनाता।

ब्रांडिंग:
- MIMT का उपलब्ध स्वीकृत institute logo launcher icon में।
- ऐप खुलते समय उसी logo की splash screen।
- किसी राजनीतिक व्यक्ति की फोटो शामिल नहीं।

APK बनाने का तरीका (GitHub Actions):
1. इस ZIP को extract करें।
2. GitHub पर अपने Android app source repository में इस project के सभी files upload/push करें (project की root files सहित)।
3. GitHub repository में Actions खोलें।
4. “Build MIMT Faculty Portal APK” workflow चुनकर Run workflow दबाएँ।
5. सफल build के बाद workflow run के Artifacts से MIMT-Faculty-Portal-APK डाउनलोड करें।
6. Public release download के लिए v1.2 जैसे tag push करें; workflow APK को Release में जोड़ देगा।

Build settings: JDK 17, Gradle 8.9, Android Gradle Plugin 8.7.3, Kotlin 2.0.21.
Local build command (Gradle 8.9 installed होने पर): gradle --no-daemon assembleDebug

महत्वपूर्ण: यह Android source project ZIP है, पहले से बना हुआ APK नहीं। इस environment में Gradle/Android SDK उपलब्ध नहीं था, इसलिए APK compile या device-test नहीं किया गया है।
