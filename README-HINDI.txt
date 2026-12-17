MIMT Faculty Portal Android WebView App

यह ऐप लाइव वेबसाइट खोलता है:
https://newlovestatus2018-cpu.github.io/MIMT-FACULTY-PORTAL2026-27/

वेबसाइट पर HTML/डिजाइन/फीचर अपडेट प्रकाशित करने पर ऐप अगली बार ऑनलाइन खुलने/रीफ्रेश होने पर वही अपडेट दिखाएगा। वेबसाइट बदलने से APK की अंदरूनी native सुविधाएँ अपने-आप अपडेट नहीं होतीं।

APK बनाने का आसान तरीका (GitHub Actions):
1. इस ZIP को Extract करें।
2. Android project की सभी फाइलें अपने GitHub portal repository में अलग repository (उदाहरण: MIMT-ANDROID-APP) में upload करें।
3. GitHub में Actions tab खोलें और 'Build MIMT APK' workflow चलाएँ।
4. पूरा होने पर workflow के Artifacts में MIMT-Faculty-Portal-APK.zip मिलेगा। उसे डाउनलोड और Extract करें; अंदर app-debug.apk होगा।
5. फोन में APK install करने के लिए Android में उस फाइल/ब्राउज़र को 'Install unknown apps' अनुमति देनी पड़ सकती है।

नोट: यह debug APK है, अभी Play Store release/signing के लिए तैयार नहीं। इसे सभी फोन पर बाँटने से पहले release signing सेटअप करें।
